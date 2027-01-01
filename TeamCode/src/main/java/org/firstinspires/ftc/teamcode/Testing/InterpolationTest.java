package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Utils.Constants;

@TeleOp(name="InterpolationTest", group="Testing")
public class InterpolationTest extends LinearOpMode
{
    private static final double MIDDLE_OFFSET = 3.6;
    private static final double RPM_STEP = 25;
    private static final double COUNTER_STEP = 100;

    private double[] distances = {7.6, 15, 25, 30, 35};
    private double[] startingRpms = {3200, 3200, 2405, 2335, 2350};
    private Robot robot;

    @Override
    public void runOpMode()
    {
        double startingCounterRpm = Constants.counterRpm;
        robot = new Robot(hardwareMap, "RED", 56, 8, 90);

        for (int i = 0; i < distances.length; i++)
        {
            robot.interpolation.add(distances[i] + MIDDLE_OFFSET, startingRpms[i]);
        }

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
            double codeDistance = robot.interpolation.getDistToHive(x, y, heading);
            double distance = codeDistance - MIDDLE_OFFSET;
            double spot = getClosestSpot(distance) + MIDDLE_OFFSET;

            if (gamepad1.dpadUpWasPressed())
            {
                robot.interpolation.add(spot, robot.interpolation.get(spot) + RPM_STEP);
            }
            if (gamepad1.dpadDownWasPressed())
            {
                robot.interpolation.add(spot, robot.interpolation.get(spot) - RPM_STEP);
            }

            if (gamepad1.dpadRightWasPressed())
            {
                Constants.counterRpm = Math.min(5000, Constants.counterRpm + COUNTER_STEP);
            }
            if (gamepad1.dpadLeftWasPressed())
            {
                Constants.counterRpm = Math.max(0, Constants.counterRpm - COUNTER_STEP);
            }

            double targetRpm = robot.interpolation.get(codeDistance);
            double actualRpm = targetRpm - robot.flywheel.getERROR(targetRpm);

            telemetry.addData("Distance", "%.1f", distance);
            telemetry.addData("Target rpm", "%.0f", targetRpm);
            telemetry.addData("Actual rpm", "%.0f", actualRpm);
            telemetry.addData("Counter target rpm", "%.0f", Constants.counterRpm);
            telemetry.addData("Counter actual rpm", "%.0f", robot.counterrollers.getRpm());
            telemetry.addData("Flywheel ready", robot.flywheel.ready());
            telemetry.addData("Turret settled", robot.turret.settled());
            telemetry.addData("Position", "%.1f, %.1f", x, y);
            for (double savedSpot : distances)
            {
                telemetry.addData("Saved rpm at " + savedSpot, "%.0f", robot.interpolation.get(savedSpot + MIDDLE_OFFSET));
            }
            telemetry.update();
        }

        Constants.counterRpm = startingCounterRpm;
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