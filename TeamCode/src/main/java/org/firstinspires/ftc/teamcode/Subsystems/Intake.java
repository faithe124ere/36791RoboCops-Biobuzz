package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Intake {

    DcMotor intake_left;
    DcMotor intake_right;

    public double INTAKE_SPEED = 1;
    public double OUTTAKE_SPEED = -0.5;

    public Intake(HardwareMap hardwareMap){
        intake_left = hardwareMap.get(DcMotor.class, HardwareNames.INTAKE_LEFT);
        intake_right = hardwareMap.get(DcMotor.class, HardwareNames.INTAKE_RIGHT);
    }

    public void in(){
        intake_left.setPower(INTAKE_SPEED);
        intake_right.setPower(INTAKE_SPEED);
    }
    public void out(){
        intake_left.setPower(OUTTAKE_SPEED);
        intake_right.setPower(OUTTAKE_SPEED);
    }

}
