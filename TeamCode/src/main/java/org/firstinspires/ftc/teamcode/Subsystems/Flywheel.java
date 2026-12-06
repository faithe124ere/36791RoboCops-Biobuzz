package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Flywheel {
    //imports
    DcMotorEx flywheel;
    private double TARGET_VELOCITY;
    public Flywheel(HardwareMap hardwareMap){
        flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.FLYWHEEL);


    }

    public void stop(){
        flywheel.setPower(0);
    }

    public void spin(){
        flywheel.setPower(Constants.kS + (Constants.kV * TARGET_VELOCITY) + (Constants.kP * this.getError()));
    }


    public double getError(){
        return TARGET_VELOCITY - flywheel.getVelocity();
    }

}
