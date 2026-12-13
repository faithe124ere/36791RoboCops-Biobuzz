package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Flywheel {
    public DcMotorEx flywheel;
    //private double TARGET_VELOCITY; //Temporary until we create interpolation
    public Flywheel(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.FLYWHEEL);
    }

    public void stop() {
        flywheel.setPower(0);
    }

    public void spin(double TARGET_VELOCITY, double kP) {
        flywheel.setPower(Constants.kS + (Constants.kV * TARGET_VELOCITY) + (kP * (this.getERROR(TARGET_VELOCITY))));
        //flywheel.setPower(TARGET_VELOCITY);
    }

    public double getERROR(double TARGET_VELOCITY) {
        return TARGET_VELOCITY - (flywheel.getVelocity()*60)/28;
    }
}
