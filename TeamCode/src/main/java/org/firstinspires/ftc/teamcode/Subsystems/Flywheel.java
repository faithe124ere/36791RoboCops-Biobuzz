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
    private final VoltageSensor battery;
    private double volts;
    private long lastVoltsNs;
    private double sentPower = 0;
    private long noMotionSinceNs = 0;
    private long inBandSinceNs = 0;
    private boolean ready = false;

    public Flywheel(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.FLYWHEEL);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flywheel.setPower(0);
        battery = hardwareMap.voltageSensor.iterator().next();
        volts = battery.getVoltage();
        lastVoltsNs = System.nanoTime();
    }

    public void stop() {
        sentPower = 0;
        noMotionSinceNs = 0;
        inBandSinceNs = 0;
        ready = false;
        flywheel.setPower(0);
    }

    public void spin(double TARGET_VELOCITY) {
        if (TARGET_VELOCITY <= 0) {
            stop();
            return;
        }
        double target = TARGET_VELOCITY * TICKS_PER_REV / 60.0;
        double velocity = Math.abs(flywheel.getVelocity());
        double power = voltageScale() * (Constants.kS + Constants.kV * target);
        boolean dead = encoderDead(velocity);
        if (!dead)
            power += Constants.kP * (target - velocity);
        power = Math.max(0, Math.min(1, power));

        if (Math.abs(power - sentPower) >= 0.002) {
            sentPower = power;
            flywheel.setPower(power);
        }
        updateReady(target, velocity, dead);
    }

    public boolean ready() {
        return ready;
    }

    private void updateReady(double target, double velocity, boolean dead) {
        double band = (ready ? 0.06 : 0.04) * target;
        if (dead || Math.abs(velocity - target) > band) {
            ready = false;
            inBandSinceNs = 0;
            return;
        }
        long now = System.nanoTime();
        if (inBandSinceNs == 0)
            inBandSinceNs = now;
        if (now - inBandSinceNs >= 100_000_000L)
            ready = true;
    }

    public double voltageScale() {
        long now = System.nanoTime();
        double dt = (now - lastVoltsNs) * 1e-9;
        if (dt >= 0.1) {
            double raw = battery.getVoltage();
            if (raw > 1)
                volts += (raw - volts) * (1 - Math.exp(-dt));
            lastVoltsNs = now;
        }
        return Math.max(0.8, Math.min(1.3, Constants.TUNED_AT_VOLTS / volts));
    }

    private boolean encoderDead(double velocity) {
        if (velocity >= 20 || sentPower < 0.3) {
            noMotionSinceNs = 0;
            return false;
        }
        long now = System.nanoTime();
        if (noMotionSinceNs == 0)
            noMotionSinceNs = now;
        return now - noMotionSinceNs >= 500_000_000L;
    }

    public double getERROR(double TARGET_VELOCITY) {
        return TARGET_VELOCITY - Math.abs(flywheel.getVelocity()) * 60 / TICKS_PER_REV;
    }
}