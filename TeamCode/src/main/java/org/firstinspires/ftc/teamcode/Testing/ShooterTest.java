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
    double flywheelPower = 0.5;
    double counterRollerPower = 0.5;
    Intake intake;
    @Override
    public void runOpMode() {
        flywheel = new Flywheel(hardwareMap);
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
        intake = new Intake(hardwareMap);
        waitForStart();

        while(opModeIsActive()) {
            if(gamepad1.dpad_up) {
                flywheelPower += 0.01;
                sleep(200);
            }
            else if (gamepad1.dpad_down) {
                flywheelPower -= 0.01;
                sleep(200);
            }

            if(gamepad1.dpad_right) {
                counterRollerPower += 0.01;
                sleep(200);
            }
            else if(gamepad1.dpad_left) {
                counterRollerPower -= 0.01;
                sleep(200);
            }

            if(gamepad1.right_bumper)
                intake.in();
            else if (gamepad1.left_bumper)
                intake.out();
            else
                intake.stop();

            flywheel.spin(flywheelPower);
            counterRollers.setPower(counterRollerPower);

            telemetry.addData("Flywheel Power: ", flywheelPower);
            telemetry.addData("Counterroller Power: ", counterRollerPower);
            telemetry.addData("Flywheel Velocity: ", (flywheel.flywheel.getVelocity()*60)/28.2f);
            telemetry.addData("CounterRoller Velocity: ", (counterRollers.getVelocity()*60)/28.2f);
            telemetry.update();
        }

    }
}
