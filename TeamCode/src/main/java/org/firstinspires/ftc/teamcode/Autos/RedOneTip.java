package org.firstinspires.ftc.teamcode.Autos;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Math.Interpolation;
import org.firstinspires.ftc.teamcode.Robot.Robot;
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




    @Override
    public void init(){
        List<LynxModule> allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }


        powerControl = new Interpolation("RED");
        follower = Constants.create(hardwareMap);
        p = PoseFactory.degrees();
        Pose tempStart = p.of(84.7,126.8,270); //needs correct temporary starting point
        follower.setPose(tempStart);
        follower.update();
        TARGET_VELOCITY_FLYWHEEL = powerControl.getTargetVelocity(follower.pose().x(), follower.pose().y(),follower.pose().heading());//interpolation for flywheel
        robot = new Robot(hardwareMap, "RED", follower.pose().x(), follower.pose().y(), follower.pose().heading());
    }
    @Override
    public void start(){
        //
    }
}
