package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Flywheel {
    private static final double TICKS_PER_REV = 28.0;

    public DcMotorEx flywheel;
    private VoltageSensor battery;

    private double volts;
    private double lastBatteryTime;
    private double currentPower;

    private boolean ready;
    private boolean atSpeed;
    private double atSpeedStartTime;

    private boolean notMoving;
    private double notMovingStartTime;

    public Flywheel(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.FLYWHEEL);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        battery = hardwareMap.voltageSensor.iterator().next();
        volts = battery.getVoltage();
        lastBatteryTime = getSeconds();
        stop();
    }

    public void stop() {
        currentPower = 0;
        ready = false;
        atSpeed = false;
        notMoving = false;
        flywheel.setPower(0);
    }

    public void spin(double targetRpm) {
        if (targetRpm <= 0) {
            stop();
        } else {
            double target = targetRpm * TICKS_PER_REV / 60.0;
            double velocity = Math.abs(flywheel.getVelocity());
            double error = target - velocity;
            boolean encoderDead = isEncoderDead(velocity);

            double power = voltageScale() * (Constants.kS + Constants.kV * target);
            if (!encoderDead) {
                power = power + Constants.kP * error;
            }
            setMotorPower(limit(power, 0, 1));
            updateReady(target, error, encoderDead);
        }
    }

    public boolean ready() {
        return ready;
    }

    public double voltageScale() {
        double now = getSeconds();
        double elapsed = now - lastBatteryTime;
        if (elapsed >= 0.1) {
            double newVolts = battery.getVoltage();
            if (newVolts > 1) {
                volts = volts + (newVolts - volts) * (1 - Math.exp(-elapsed));
            }
            lastBatteryTime = now;
        }
        return limit(Constants.TUNED_AT_VOLTS / volts, 0.8, 1.3);
    }

    public double getERROR(double targetRpm) {
        double currentRpm = Math.abs(flywheel.getVelocity()) * 60 / TICKS_PER_REV;
        return targetRpm - currentRpm;
    }

    private void setMotorPower(double power) {
        if (Math.abs(power - currentPower) >= 0.002) {
            currentPower = power;
            flywheel.setPower(power);
        }
    }

    private void updateReady(double target, double error, boolean encoderDead) {
        double allowedError = 0.04 * target;
        if (ready) {
            allowedError = 0.06 * target;
        }

        if (encoderDead || Math.abs(error) > allowedError) {
            ready = false;
            atSpeed = false;
        } else {
            double now = getSeconds();
            if (!atSpeed) {
                atSpeed = true;
                atSpeedStartTime = now;
            }
            if (now - atSpeedStartTime >= 0.1) {
                ready = true;
            }
        }
    }

    private boolean isEncoderDead(double velocity) {
        if (velocity >= 20 || currentPower < 0.3) {
            notMoving = false;
            return false;
        }
        double now = getSeconds();
        if (!notMoving) {
            notMoving = true;
            notMovingStartTime = now;
        }
        return now - notMovingStartTime >= 0.5;
    }

    private double limit(double value, double min, double max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }

    private double getSeconds() {
        return System.nanoTime() / 1000000000.0;
    }
}