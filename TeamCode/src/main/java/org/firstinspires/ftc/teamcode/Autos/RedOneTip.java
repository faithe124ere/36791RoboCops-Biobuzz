package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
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
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Math.Interpolation;
import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.List;

@Autonomous(name="Red One Tip Auto", group="Auto")
public class RedOneTip extends OpMode {
    AutoPaths autoPaths;
    Follower follower;
    PoseFactory p;
    AutoCommands autoCommands;
    Robot robot;
    Pose currentPose;
    double TARGET_VELOCITY_FLYWHEEL;
    Interpolation powerControl;


    private Command AutoRoutine()
    {
        return sequential(
                race(waitUntil(() -> robot.flywheel.ready() && robot.turret.settled()), waitMs(2000)),
                autoCommands.shoot(),
                waitMs(1500),
                instant(() -> robot.stopper.close()),
                instant(() -> robot.intake.stop()),
                follow(follower, autoPaths.redParkFromScore())
        );
    }

    @Override
    public void init(){
        Scheduler.reset();
        powerControl = new Interpolation("RED");
        robot = new Robot(hardwareMap, "RED", 56.4,8.5,90);
        follower = robot.drivetrain.follower;
        p = PoseFactory.degrees();
        follower.update();
        TARGET_VELOCITY_FLYWHEEL = powerControl.getTargetVelocity(follower.pose().x(), follower.pose().y(), Math.toRadians(follower.pose().heading()));
        autoPaths = new AutoPaths(follower, p);
        autoCommands = new AutoCommands(robot, follower);
        RobotMidMatchInfo.alliance = "RED";
    }
    @Override
    public void start(){
        schedule(AutoRoutine());

    }
    @Override
    public void loop(){
        RobotMidMatchInfo.autoWasCompleted = false;
        robot.turret.track(follower.pose().x(), follower.pose().y(), Math.toDegrees(follower.pose().heading()), follower.velocity().vx, follower.velocity().vy);
        robot.flywheel.spin(TARGET_VELOCITY_FLYWHEEL);
        robot.counterrollers.run(robot.flywheel.voltageScale());

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        currentPose = new Pose(follower.pose().x(),follower.pose().y(),follower.pose().heading());
        RobotMidMatchInfo.currentPose = currentPose;

        Scheduler.execute();
        follower.update();
        telemetry.update();
        RobotMidMatchInfo.autoWasCompleted =  true;
    }
}
