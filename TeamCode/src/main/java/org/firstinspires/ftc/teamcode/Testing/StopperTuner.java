package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Stopper;


@Disabled
public class StopperTuner extends LinearOpMode {
    Stopper stopper1;

    @Override
    public void runOpMode(){
        stopper1 = new Stopper(hardwareMap);
        double openPosition = 0.7;
        double closedPosition = 0.5;
        waitForStart();

        while(opModeIsActive()) {
            if(gamepad1.right_trigger_pressed)
                stopper1.stopper.setPosition(openPosition);
            else
                stopper1.stopper.setPosition(closedPosition);

            if(gamepad1.dpad_up) {
                openPosition += 0.01;
                sleep(500);
            }
            else if (gamepad1.dpad_down) {
                openPosition -= 0.01;
                sleep(500);
            }

            if(gamepad1.dpad_right) {
                closedPosition += 0.01;
                sleep(500);
            }
            else if(gamepad1.dpad_left) {
                closedPosition -= 0.01;
                sleep(500);
            }

            telemetry.addData("openPosition", openPosition);
            telemetry.addData("closedPosition", closedPosition);
            telemetry.update();
        }
    }
}
