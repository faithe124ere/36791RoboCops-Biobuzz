package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Turret {
    private ServoImplEx TURRET_RIGHT;

    private final String ALLIANCE;
    private double angle = 0;
    private double sentPosition = -1;
    private long lastTrackNs = 0;
    private boolean settled = false;

    public Turret(HardwareMap hardwareMap, String ALLIANCE){
        TURRET_RIGHT = hardwareMap.get(ServoImplEx.class, HardwareNames.TURRET_RIGHT);
        TURRET_RIGHT.setPwmRange(new PwmControl.PwmRange(500, 2500));
        this.ALLIANCE = ALLIANCE;
    }

    public double getTargetHeading(double x, double y) {
        double targetHeading;
        if(ALLIANCE.equals("BLUE")) {
            if(y <= 72) {
                targetHeading = Math.atan2(Constants.BLUE_HIVE1[1] - y, Constants.BLUE_HIVE1[0] - x);
            }
            else {
                targetHeading = Math.atan2(Constants.BLUE_HIVE2[1] - y, Constants.BLUE_HIVE2[0] - x);
            }
        }
        else {
            if(y <= 72) {
                targetHeading = Math.atan2(Constants.RED_HIVE1[1] - y, Constants.RED_HIVE1[0] - x);
            }
            else {
                targetHeading = Math.atan2(Constants.RED_HIVE2[1] - y, Constants.RED_HIVE2[0] - x);
            }
        }
        return targetHeading * (180/Math.PI);
    }

    public void track(double x, double y, double heading) {
        double turretX = x + Constants.TURRET_FORWARD * Math.cos(Math.toRadians(heading));
        double turretY = y + Constants.TURRET_FORWARD * Math.sin(Math.toRadians(heading));
        double relative = getTargetHeading(turretX, turretY) - heading;
        relative = relative - 360 * Math.round(relative / 360);

        double degreesPerPosition = Constants.TURRET_SERVO_RANGE * Constants.GEAR_RATIO;
        double low = Math.max(-90, -Constants.FORWARD_POSITION_RIGHT_SERVO * degreesPerPosition);
        double high = Math.min(90, (1 - Constants.FORWARD_POSITION_RIGHT_SERVO) * degreesPerPosition);
        double reachable = Math.max(low, Math.min(high, relative));

        long now = System.nanoTime();
        if(lastTrackNs == 0) {
            angle = reachable;
        }
        else {
            double step = Constants.TURRET_DEGREES_PER_SECOND * Math.min(0.05, (now - lastTrackNs) * 1e-9);
            angle += Math.max(-step, Math.min(step, reachable - angle));
        }
        lastTrackNs = now;
        settled = Math.abs(relative - angle) <= 1.5;

        double position = Constants.FORWARD_POSITION_RIGHT_SERVO + angle / degreesPerPosition;
        if(Math.abs(position - sentPosition) > 0.0005) {
            sentPosition = position;
            TURRET_RIGHT.setPosition(position);
        }
    }

    public boolean settled() {
        return settled;
    }
}