package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

@TeleOp(name="ShooterTest", group="TeleOp")
public class ShooterTest extends LinearOpMode {
    Flywheel flywheel;
    DcMotorEx counterRollers;
    double TARGET_VELOCITY = 2400;
    double kP = 0.005;
    double counterRollerPower = 0;
    double counterRollerkS = 0.0653;
    double counterRollerkV = 0.00015;
    double counterRollerkP = 0.0005;
    double target_velocity_counters = 4000;//3600 goal
    Intake intake;
    @Override
    public void runOpMode() {
        flywheel = new Flywheel(hardwareMap);
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
        intake = new Intake(hardwareMap);
        waitForStart();

        while(opModeIsActive()) {
            if(gamepad1.dpad_up) {
                TARGET_VELOCITY += 50;
                sleep(100);
            }
            else if (gamepad1.dpad_down) {
                TARGET_VELOCITY -= 50;
                sleep(100);
            }

            if(gamepad1.left_trigger_pressed) {
                kP += 0.00001;
                sleep(100);
            }
            else if (gamepad1.left_bumper) {
                kP -= 0.00001;
                sleep(100);
            }

            if(gamepad1.dpad_right) {
                target_velocity_counters += 50;
                sleep(100);
            }
            else if(gamepad1.dpad_left) {
                target_velocity_counters -= 50;
                sleep(100);
            }

            if(gamepad1.right_bumper)
                intake.in();
            //else if (gamepad1.left_bumper)
            //    intake.out();
            else
                intake.stop();

            flywheel.spin(TARGET_VELOCITY, kP);
            counterRollers.setPower(counterRollerkS + counterRollerkV * target_velocity_counters);// + counterRollerkP * (target_velocity_counters - counterRollers.getVelocity() * 60 / 28));

            telemetry.addData("Flywhee" +
                    "l TARGET_VELOCITY: ", TARGET_VELOCITY);
            telemetry.addData("Counter target velocity: ", target_velocity_counters);
            telemetry.addData("Flywheel Velocity: ", (flywheel.flywheel.getVelocity()*60)/28);
            telemetry.addData("CounterRoller Velocity: ", (counterRollers.getVelocity()*60)/28);
            telemetry.addData("kP: ", String.format("%.5f", kP));
            telemetry.addData("Error: ", (flywheel.getERROR(TARGET_VELOCITY)*60)/28);
            telemetry.update();
        }

    }
}
