package org.firstinspires.ftc.teamcode.Robot;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Math.Interpolation;
import org.firstinspires.ftc.teamcode.Subsystems.Counterrollers;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Utils.Constants;

public class Robot {
    public Drivetrain drivetrain;
    public Intake intake;
    public Flywheel flywheel;
    public Stopper stopper;
    public Turret turret;
    public Counterrollers counterrollers;
    public Interpolation interpolation;
    private double fieldCentricOffset;

    public Robot(HardwareMap hardwareMap, String ALLIANCE, double xInit, double yInit, double hdgInit) {
        drivetrain = new Drivetrain(hardwareMap, xInit, yInit, hdgInit);
        intake = new Intake(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        stopper = new Stopper(hardwareMap);
        turret = new Turret(hardwareMap, ALLIANCE);
        counterrollers = new Counterrollers(hardwareMap);
        interpolation = new Interpolation(ALLIANCE);

        if(ALLIANCE.equals("BLUE"))
            fieldCentricOffset = Math.toRadians(180);
        else
            fieldCentricOffset = 0;
    }

    public void teleOpController(Gamepad gamepad1) {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                drivetrain.follower.pose().heading() + fieldCentricOffset
        );

        ManualDrive.driveOrHold(drivetrain.follower, powers);
        drivetrain.updateFollower();

        turret.track(drivetrain.getX(), drivetrain.getY(), drivetrain.getHeading());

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

        flywheel.spin(interpolation.getTargetVelocity(drivetrain.getX(), drivetrain.getY()));
        counterrollers.spin(Constants.counterTarget);
    }
}
