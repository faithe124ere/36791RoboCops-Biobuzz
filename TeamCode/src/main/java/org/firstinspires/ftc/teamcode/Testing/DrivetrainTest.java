package org.firstinspires.ftc.teamcode.Testing;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Disabled
public class DrivetrainTest extends LinearOpMode {
    Drivetrain drivetrain;
    @Override
    public void runOpMode(){

        drivetrain = new Drivetrain(hardwareMap, 8, 8, 90);
        drivetrain.updateFollower();
        waitForStart();

        while(opModeIsActive()){
            //pedropathing built in field centric driving by creating a DrivePowers object
            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    drivetrain.follower.pose().heading() + Math.toRadians(180) //(comment this out if on red side)
            );

            telemetry.addData("x", drivetrain.getX());
            telemetry.addData("y", drivetrain.getY());
            telemetry.addData("hdg", drivetrain.getHeading());
            telemetry.update();


            //built in pedropathing command to fight position changes if no gamepad input
            ManualDrive.driveOrHold(drivetrain.follower, powers);
            drivetrain.updateFollower();
        }
    }
}
