package org.firstinspires.ftc.teamcode.Testing;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;

@Disabled
public class IntakeTest extends LinearOpMode {
    Intake intake;
    @Override
    public void runOpMode(){
        intake = new Intake(hardwareMap);
        waitForStart();

        while(opModeIsActive()) {
            if(gamepad1.right_bumper)
                intake.in();
            else if (gamepad1.left_bumper)
                intake.out();
            else
                intake.stop();//
        }
    }
}
