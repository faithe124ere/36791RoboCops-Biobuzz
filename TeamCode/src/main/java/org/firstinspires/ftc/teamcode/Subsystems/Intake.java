package org.firstinspires.ftc.teamcode.Subsystems;
import org.firstinspires.ftc.teamcode.Utils.Constants;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Intake {

    DcMotor intake_left;
    DcMotor intake_right;



    public Intake(HardwareMap hardwareMap){
        intake_left = hardwareMap.get(DcMotor.class, HardwareNames.INTAKE_LEFT);
        intake_right = hardwareMap.get(DcMotor.class, HardwareNames.INTAKE_RIGHT);

        intake_left.setDirection(DcMotorSimple.Direction.REVERSE);
        intake_right.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void in(){
        intake_left.setPower(Constants.INTAKE_SPEED);
        intake_right.setPower(Constants.INTAKE_SPEED);
    }
    public void out(){
        intake_left.setPower(Constants.OUTTAKE_SPEED);
        intake_right.setPower(Constants.OUTTAKE_SPEED);
    }
    public void stop(){
        intake_left.setPower(0);
        intake_right.setPower(0);
    }

    public double getIntakeSpeed(){
        return intake_right.getPower();
    }
}
