package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;

@TeleOp(name="InterpolationTest", group="Testing")
public class InterpolationTest extends LinearOpMode
{
    private double[] distances = {7.6, 15, 25, 30, 35};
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
            robot.teleOpController(gamepad1);

            double x = robot.drivetrain.getX();
            double y = robot.drivetrain.getY();
            double heading = Math.toRadians(robot.drivetrain.getHeading());
            double distance = robot.interpolation.getDistToHive(x, y, heading);
            double spot = getClosestSpot(distance);

            if (gamepad1.dpadUpWasPressed())
            {
                robot.interpolation.add(spot, robot.interpolation.get(spot) + 25);
            }
            if (gamepad1.dpadDownWasPressed())
            {
                robot.interpolation.add(spot, robot.interpolation.get(spot) - 25);
            }

            double targetRpm = robot.interpolation.get(distance);
            double actualRpm = targetRpm - robot.flywheel.getERROR(targetRpm);

            telemetry.addData("Distance", "%.1f", distance);
            telemetry.addData("Target rpm", "%.0f", targetRpm);
            telemetry.addData("Actual rpm", "%.0f", actualRpm);
            telemetry.addData("Flywheel ready", robot.flywheel.ready());
            telemetry.addData("Turret settled", robot.turret.settled());
            telemetry.addData("Position", "%.1f, %.1f", x, y);
            for (double savedSpot : distances)
            {
                telemetry.addData("Saved rpm at " + savedSpot, "%.0f", robot.interpolation.get(savedSpot));
            }
            telemetry.update();
        }
    }

    private double getClosestSpot(double distance)
    {
        double closest = distances[0];
        for (double spot : distances)
        {
            if (Math.abs(spot - distance) < Math.abs(closest - distance))
            {
                closest = spot;
            }
        }
        return closest;
    }
}