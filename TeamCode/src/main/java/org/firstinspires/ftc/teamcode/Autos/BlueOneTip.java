package org.firstinspires.ftc.teamcode.Autos;
import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoPaths;
import org.firstinspires.ftc.teamcode.Autos.AutoCommands;
import org.firstinspires.ftc.teamcode.Math.Interpolation;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

import java.util.List;

@Autonomous(name="Blue Auto", group = "Auto")
public class BlueOneTip extends OpMode {
    AutoPaths autoPaths;
    Follower follower;
    PoseFactory p;
    AutoCommands autoCommands;
    Robot robot;
    Pose currentPose;
    double TARGET_VELOCITY_FLYWHEEL;
    Interpolation powerControl;


    private Command AutoRoutine(){
        return sequential(
                autoCommands.shoot(),
                waitMs(400),
                instant(() -> robot.stopper.close()),
                instant(() -> robot.intake.stop()),
                follow(follower, autoPaths.blueParkFromScore())
        );
    }

    @Override
    public void init(){



        List<LynxModule> allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

        Scheduler.reset();
        powerControl = new Interpolation("BLUE");
        follower = Constants.create(hardwareMap);
        p = PoseFactory.degrees();
        Pose tempStart = p.of(84.7,126.8,270);
        follower.setPose(tempStart);
        follower.update();
        TARGET_VELOCITY_FLYWHEEL = powerControl.getTargetVelocity(follower.pose().x(), follower.pose().y());//interpolation for flywheel
        robot = new Robot(hardwareMap, "BLUE", follower.pose().x(), follower.pose().y(), follower.pose().heading());
        autoCommands = new AutoCommands(robot,follower);
        autoPaths = new AutoPaths(follower, p);

    }
    @Override
    public void start(){
        robot.flywheel.spin(TARGET_VELOCITY_FLYWHEEL); //change if needed
        robot.counterrollers.spin(4000); //old tuned value
        schedule(AutoRoutine());
    }
    @Override
    public void loop(){

        follower.update();
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        currentPose = new Pose(follower.pose().x(),follower.pose().y(),follower.pose().heading());
        RobotMidMatchInfo.currentPose = currentPose;
        RobotMidMatchInfo.autoWasCompleted =  true;
        telemetry.update();
        Scheduler.execute();

    }

}
