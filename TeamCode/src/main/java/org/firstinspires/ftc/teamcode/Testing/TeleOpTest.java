package org.firstinspires.ftc.teamcode.Testing;

import com.pedropathing.drivetrain.DrivePowers;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

@TeleOp(name="TeleOpTest", group="Teleop")
public class TeleOpTest extends LinearOpMode {
    Drivetrain drivetrain;
    Turret turret;
    Intake intake;
    Stopper stopper;
    Flywheel flywheel;
    DcMotorEx counterRollers;
    double flywheelTarget = 2400;
    double counterTarget = 4000;
    @Override
    public void runOpMode(){

        drivetrain = new Drivetrain(hardwareMap, 8, 8, 90);
        drivetrain.updateFollower();
        turret = new Turret(hardwareMap, "BLUE");
        intake = new Intake(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
        stopper = new Stopper(hardwareMap);
        waitForStart();

        while(opModeIsActive()){
            //pedropathing built in field centric driving by creating a DrivePowers object
            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    drivetrain.follower.pose().heading() + Math.toRadians(180) //(comment this out if on red side)
            );

            turret.track(drivetrain.getX(), drivetrain.getY(), drivetrain.getHeading(), 0, 0);

            if(gamepad1.right_bumper || gamepad1.right_trigger_pressed)
                intake.in();
            else if (gamepad1.left_bumper)
                intake.out();
            else
                intake.stop();

            if(gamepad1.right_trigger_pressed)
                stopper.open();
            else
                stopper.close();

            flywheel.spin(flywheelTarget);
            counterRollers.setPower(Constants.ckS + Constants.ckV * counterTarget + Constants.ckP * (counterTarget - counterRollers.getVelocity() * 60 / 28));


            telemetry.addData("x", drivetrain.getX());
            telemetry.addData("y", drivetrain.getY());
            telemetry.addData("hdg", drivetrain.getHeading());

            telemetry.addData("target hdg", turret.getTargetHeading(drivetrain.getX(), drivetrain.getY(), 0, 0));

            telemetry.update();




            //built in pedropathing command to fight position changes if no gamepad input
            ManualDrive.driveOrHold(drivetrain.follower, powers);
            drivetrain.updateFollower();
        }
    }
}
