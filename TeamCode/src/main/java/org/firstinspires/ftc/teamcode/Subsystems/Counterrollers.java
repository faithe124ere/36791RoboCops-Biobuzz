package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Counterrollers {
    public DcMotorEx counterRollers;
        public Counterrollers(HardwareMap hardwareMap) {
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
    }

    public void stop() {
        counterRollers.setPower(0);
    }

    public void spin(double TARGET_VELOCITY) {
        counterRollers.setPower(Constants.ckS + (Constants.ckV * TARGET_VELOCITY) + (Constants.ckP * (this.getERROR(TARGET_VELOCITY))));
            }

    public double getERROR(double TARGET_VELOCITY) {
        return TARGET_VELOCITY - (counterRollers.getVelocity()*60)/28;
    }
}
