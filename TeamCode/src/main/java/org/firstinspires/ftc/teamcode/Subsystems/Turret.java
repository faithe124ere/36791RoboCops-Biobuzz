package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Turret
{
    private ServoImplEx TURRET_RIGHT;

    private final String ALLIANCE;

    public Turret(HardwareMap hardwareMap, String ALLIANCE)
    {
        TURRET_RIGHT = hardwareMap.get(ServoImplEx.class, HardwareNames.TURRET_RIGHT);
        TURRET_RIGHT.setPwmRange(new PwmControl.PwmRange(500, 2500));
        this.ALLIANCE = ALLIANCE;
    }

    public double getTargetHeading(double x, double y, double vx, double vy)
    {
        double targetHeading;
        double hiveX;
        double hiveY;

        if (ALLIANCE.equals("BLUE"))
        {
            if (y <= 72)
            {
                hiveX = Constants.BLUE_HIVE1[0];
                hiveY = Constants.BLUE_HIVE1[1];
            }
            else
            {
                hiveX = Constants.BLUE_HIVE2[0];
                hiveY = Constants.BLUE_HIVE2[1];
            }
        }
        else
        {
            if (y <= 72)
            {
                hiveX = Constants.RED_HIVE1[0];
                hiveY = Constants.RED_HIVE1[1];
            }
            else
            {
                hiveX = Constants.RED_HIVE2[0];
                hiveY = Constants.RED_HIVE2[1];
            }
        }

        double dy = hiveY - y;
        double dx = hiveX - x;

        double flightTime = Math.hypot(dx, dy) / Constants.pollenFieldVelocity;

        double aimX = dx - vx * flightTime;
        double aimY = dy - vy * flightTime;

        targetHeading = Math.atan2(aimY, aimX);

        return targetHeading * (180/Math.PI);
    }

    public void track(double x, double y, double heading, double vx, double vy)
    {
        double relative = getTargetHeading(x, y, vx, vy) - heading;
        relative = relative - 360 * Math.round(relative / 360);
        double position = Constants.FORWARD_POSITION_RIGHT_SERVO + relative / (Constants.TURRET_SERVO_RANGE * Constants.GEAR_RATIO);
        position = Math.max(0.0, Math.min(1.0, position));
        TURRET_RIGHT.setPosition(position);
    }
}