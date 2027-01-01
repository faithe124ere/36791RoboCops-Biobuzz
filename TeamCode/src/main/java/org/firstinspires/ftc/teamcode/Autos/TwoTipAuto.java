package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

public abstract class TwoTipAuto extends OpMode
{
    private final String ALLIANCE;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private Robot robot;
    private Follower follower;
    private AutoCommands autoCommands;
    private String status = "waiting";

    public TwoTipAuto(String ALLIANCE)
    {
        this.ALLIANCE = ALLIANCE;
    }

    @Override
    public void init()
    {
        for (LynxModule hub : hardwareMap.getAll(LynxModule.class))
        {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

        Scheduler.reset();
        Pose start = getPose(56, 8, 90);
        robot = new Robot(hardwareMap, ALLIANCE, start.x(), start.y(), Math.toDegrees(start.heading()));
        robot.stopper.close();
        follower = robot.drivetrain.follower;
        autoCommands = new AutoCommands(robot, follower);
        RobotMidMatchInfo.alliance = ALLIANCE;
    }

    @Override
    public void init_loop()
    {
        follower.update();
        showTelemetry();
    }

    @Override
    public void start()
    {
        Scheduler.schedule(getRoutine());
    }

    @Override
    public void loop()
    {
        follower.update();

        double x = follower.pose().x();
        double y = follower.pose().y();
        double heading = follower.pose().heading();

        robot.turret.track(x, y, Math.toDegrees(heading), follower.velocity().vx, follower.velocity().vy);
        robot.flywheel.spin(robot.interpolation.getTargetVelocity(x, y, heading));
        robot.counterrollers.run(robot.flywheel.voltageScale());

        Scheduler.execute();

        RobotMidMatchInfo.currentPose = follower.pose();
        RobotMidMatchInfo.autoWasCompleted = true;
        showTelemetry();
    }

    @Override
    public void stop()
    {
        Scheduler.reset();
    }

    private Command getRoutine()
    {
        Pose start = getPose(56, 8, 90);
        Pose turnControl = getPose(48, 21, 0);
        Pose gardenEntry = getPose(36, 10, 180);
        Pose garden = getPose(10.5, 8, 180);
        Pose farControl1 = getPose(42, 20, 0);
        Pose farControl2 = getPose(12, 124, 0);
        Pose farShot = getPose(56, 128.3, 270);
        Pose parkControl = getPose(24, 120, 0);
        Pose park = getPose(13, 108, 270);

        Path toGardenEntry = curve(start, turnControl, gardenEntry).linear(start, gardenEntry);
        Path toGarden = line(gardenEntry, garden).linear(gardenEntry, garden);
        Path toFarShot = curve(garden, farControl1, farControl2, farShot).linear(garden, farShot);
        Path toPark = curve(farShot, parkControl, park).linear(farShot, park);

        return sequential(
                setStatus("shooting preloads"),
                shootFour(),

                setStatus("driving to the garden"),
                autoCommands.intake(),
                drive(toGardenEntry, 2.5),
                drive(toGarden, 2),
                setStatus("collecting"),
                waitMs(1000),

                setStatus("driving to the other side"),
                drive(toFarShot, 6),
                instant(() -> robot.intake.stop()),
                waitMs(500),

                setStatus("shooting garden pollen"),
                shootFour(),

                setStatus("parking"),
                drive(toPark, 3.5),
                setStatus("done")
        );
    }

    private Command shootFour()
    {
        return sequential(
                race(waitUntil(() -> robot.flywheel.ready() && robot.turret.settled()), waitMs(2000)),
                autoCommands.shoot(),
                waitMs(2000),
                instant(() -> robot.stopper.close()),
                instant(() -> robot.intake.stop())
        );
    }

    private Command drive(Path path, double maxSeconds)
    {
        return race(follow(follower, path), waitMs(maxSeconds * 1000));
    }

    private Command setStatus(String text)
    {
        return instant(() -> status = text);
    }

    private Pose getPose(double x, double y, double heading)
    {
        if (ALLIANCE.equals("BLUE"))
        {
            return poseFactory.of(144 - x, 144 - y, heading + 180);
        }
        return poseFactory.of(x, y, heading);
    }

    private void showTelemetry()
    {
        telemetry.addData("Status", status);
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.update();
    }
}
