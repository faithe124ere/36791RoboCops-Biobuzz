package org.firstinspires.ftc.teamcode.Testing;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name="Turret Tracking Test", group="Teleop")
public class TurretTrackingTest extends LinearOpMode {
    Turret turret;

    Follower follower;
    @Override
    public void runOpMode(){
        turret = new Turret(hardwareMap, "BLUE");
        follower = Constants.create(hardwareMap);
        PoseFactory p = PoseFactory.degrees();
        Pose startPose = p.of(0,0,90);
        follower.setPose(startPose);
        follower.update();
        waitForStart();

        while(opModeIsActive()){
            turret.track(follower.pose().x() * -1, follower.pose().y() * -1, follower.pose().heading()*(180/Math.PI));

            telemetry.addData("x", follower.pose().x() * -1);
            telemetry.addData("y", follower.pose().y() * -1);
            telemetry.addData("hdg", follower.pose().heading() * (180/Math.PI));
            telemetry.addData("target hdg", turret.getTargetHeading(follower.pose().x()*-1,follower.pose().y()*-1));
            telemetry.update();
            follower.update();
        }
    }
}
