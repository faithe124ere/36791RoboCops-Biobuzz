package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Counterrollers
{
    private static final double TICKS_PER_REV = 28.0;

    public DcMotorEx counterRollers;
    private double sentPower = 0;
    private boolean notMoving = false;
    private double notMovingStartTime;

    public Counterrollers(HardwareMap hardwareMap)
    {
        counterRollers = hardwareMap.get(DcMotorEx.class, HardwareNames.SHOOTER_SPIN);
        counterRollers.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        counterRollers.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        counterRollers.setPower(0);
    }

    public void stop()
    {
        sentPower = 0;
        notMoving = false;
        counterRollers.setPower(0);
    }

    public void run(double voltageScale)
    {
        double targetRpm = Constants.counterRpm;
        if (targetRpm <= 0)
        {
            stop();
        }
        else
        {
            double rpm = getRpm();
            double power = voltageScale * (Constants.ckS + Constants.ckV * targetRpm);
            if (!isEncoderDead(rpm))
            {
                power = power + Constants.ckP * (targetRpm - rpm);
            }
            power = Math.max(0, Math.min(1, power));

            if (Math.abs(power - sentPower) >= 0.002)
            {
                sentPower = power;
                counterRollers.setPower(power);
            }
        }
    }

    public double getRpm()
    {
        return Math.abs(counterRollers.getVelocity()) * 60 / TICKS_PER_REV;
    }

    private boolean isEncoderDead(double rpm)
    {
        if (rpm >= 50 || sentPower < 0.3)
        {
            notMoving = false;
            return false;
        }

        double now = System.nanoTime() / 1000000000.0;
        if (!notMoving)
        {
            notMoving = true;
            notMovingStartTime = now;
        }
        return now - notMovingStartTime >= 0.5;
    }
}
