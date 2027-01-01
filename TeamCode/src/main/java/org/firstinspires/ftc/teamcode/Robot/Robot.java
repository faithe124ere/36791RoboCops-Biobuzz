package org.firstinspires.ftc.teamcode.Robot;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.math.Velocity;

import org.firstinspires.ftc.teamcode.Math.Interpolation;
import org.firstinspires.ftc.teamcode.Subsystems.Counterrollers;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Utils.Constants;

public class Robot
{
    public Drivetrain drivetrain;
    public Intake intake;
    public Flywheel flywheel;
    public Stopper stopper;
    public Turret turret;
    public Counterrollers counterrollers;
    public Interpolation interpolation;
    private double fieldCentricOffset;
    private boolean fieldCentric = false;
    private boolean shooting = false;
    private boolean feeding = false;
    private long phaseStartNs;

    public Robot(HardwareMap hardwareMap, String ALLIANCE, double xInit, double yInit, double hdgInit)
    {
        drivetrain = new Drivetrain(hardwareMap, xInit, yInit, hdgInit);
        intake = new Intake(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        stopper = new Stopper(hardwareMap);
        turret = new Turret(hardwareMap, ALLIANCE);
        counterrollers = new Counterrollers(hardwareMap);
        interpolation = new Interpolation(ALLIANCE);

        if (ALLIANCE.equals("BLUE"))
            fieldCentricOffset = Math.toRadians(180);
        else
            fieldCentricOffset = 0;
    }

    public void teleOpController(Gamepad gamepad1)
    {
        DrivePowers powers = new DrivePowers(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        if (gamepad1.yWasPressed())
        {
            fieldCentric = !fieldCentric;
            gamepad1.rumble(200);
        }

        if (fieldCentric)
            powers = ManualDrive.fieldCentric(powers, drivetrain.follower.pose().heading() + fieldCentricOffset);

        ManualDrive.driveOrHold(drivetrain.follower, powers);
        drivetrain.updateFollower();

        Velocity fieldVelocity = drivetrain.follower.velocity();

        turret.track(drivetrain.getX(), drivetrain.getY(), drivetrain.getHeading(), fieldVelocity.vx, fieldVelocity.vy);

        if (gamepad1.right_trigger_pressed)
            shoot();
        else if (gamepad1.right_bumper)
            intake.in();
        else if (gamepad1.left_bumper)
            intake.out();
        else
            intake.stop();

        if (!gamepad1.right_trigger_pressed)
        {
            shooting = false;
            stopper.close();
        }

        flywheel.spin(interpolation.getTargetVelocity(drivetrain.getX(), drivetrain.getY(), drivetrain.follower.pose().heading()));
        counterrollers.run(flywheel.voltageScale());
    }

    private void shoot()
    {
        long now = System.nanoTime();
        if (!shooting)
        {
            shooting = true;
            feeding = false;
            phaseStartNs = now;
        }
        double elapsed = (now - phaseStartNs) * 1e-9;

        if (!feeding)
        {
            boolean aimed = flywheel.ready() && turret.settled();
            if (!aimed && elapsed < Constants.READY_MAX_WAIT_SECONDS)
            {
                intake.stop();
                stopper.close();
                return;
            }
            feeding = true;
            phaseStartNs = now;
            elapsed = 0;
        }

        intake.in();
        if (elapsed >= Constants.INTAKE_LEAD_SECONDS)
            stopper.open();
        else
            stopper.close();
    }
}