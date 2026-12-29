package org.firstinspires.ftc.teamcode.Testing;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Disabled
public class TurretTrackingTest extends LinearOpMode {
    Turret turret;

    Follower follower;
    @Override
    public void runOpMode(){
        turret = new Turret(hardwareMap, "BLUE");
        follower = Constants.create(hardwareMap);
        PoseFactory p = PoseFactory.degrees();
        Pose startPose = p.of(8,8,90);
        follower.setPose(startPose);
        follower.update();
        waitForStart();

        while(opModeIsActive()){
            turret.track(follower.pose().x(), follower.pose().y(), follower.pose().heading()*(180/Math.PI), 0, 0);

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("hdg", follower.pose().heading() * (180/Math.PI));
            telemetry.addData("target hdg", turret.getTargetHeading(follower.pose().x(),follower.pose().y(), 0, 0));
            telemetry.update();
            follower.update();
        }
    }
}
