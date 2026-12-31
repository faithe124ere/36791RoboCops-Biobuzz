package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;

@TeleOp(name="InterpolationTest", group="Testing")
public class InterpolationTest extends LinearOpMode
{
    private double[] distances = {35, 41, 47, 53, 59, 65, 77};
    private double rpmChange = 0;
    private Robot robot;

    @Override
    public void runOpMode()
    {
        robot = new Robot(hardwareMap, "RED", 56, 8, 90);

        for (LynxModule hub : hardwareMap.getAll(LynxModule.class))
        {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

        waitForStart();

        while (opModeIsActive())
        {
            if (gamepad1.dpadUpWasPressed())
            {
                changeTable(25);
            }
            if (gamepad1.dpadDownWasPressed())
            {
                changeTable(-25);
            }

            robot.teleOpController(gamepad1);

            double x = robot.drivetrain.getX();
            double y = robot.drivetrain.getY();
            double heading = Math.toRadians(robot.drivetrain.getHeading());
            double distance = robot.interpolation.getDistToHive(x, y, heading);
            double targetRpm = robot.interpolation.get(distance);
            double actualRpm = targetRpm - robot.flywheel.getERROR(targetRpm);

            telemetry.addData("Distance", "%.1f", distance);
            telemetry.addData("Target rpm", "%.0f", targetRpm);
            telemetry.addData("Actual rpm", "%.0f", actualRpm);
            telemetry.addData("Rpm change", "%.0f", rpmChange);
            telemetry.addData("Flywheel ready", robot.flywheel.ready());
            telemetry.addData("Turret settled", robot.turret.settled());
            telemetry.addData("Position", "%.1f, %.1f", x, y);
            telemetry.update();
        }
    }

    private void changeTable(double amount)
    {
        for (double distance : distances)
        {
            double oldRpm = robot.interpolation.get(distance);
            robot.interpolation.add(distance, oldRpm + amount);
        }
        rpmChange = rpmChange + amount;
    }
}