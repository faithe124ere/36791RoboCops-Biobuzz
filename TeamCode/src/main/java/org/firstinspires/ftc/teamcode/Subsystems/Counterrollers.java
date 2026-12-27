package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Counterrollers {
    public DcMotorEx counterRollers;
    private double sentPower = 0;

    public Counterrollers(HardwareMap hardwareMap) {
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
        counterRollers.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        counterRollers.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        counterRollers.setPower(0);
    }

    public void stop() {
        sentPower = 0;
        counterRollers.setPower(0);
    }

    public void run(double voltageScale) {
        double power = Math.max(0, Math.min(1, Constants.counterPower * voltageScale));
        if (Math.abs(power - sentPower) >= 0.002) {
            sentPower = power;
            counterRollers.setPower(power);
        }
    }
}