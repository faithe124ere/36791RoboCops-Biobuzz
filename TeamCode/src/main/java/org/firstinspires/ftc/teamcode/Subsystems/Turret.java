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
    private double angle = 0;
    private double sentPosition = -1;
    private double lastTime = -1;
    private boolean settled = false;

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

        double turretRange = Constants.TURRET_SERVO_RANGE * Constants.GEAR_RATIO;
        double lowest = -Constants.FORWARD_POSITION_RIGHT_SERVO * turretRange;
        double highest = (1 - Constants.FORWARD_POSITION_RIGHT_SERVO) * turretRange;
        double target = Math.max(lowest, Math.min(highest, relative));

        double now = System.nanoTime() / 1000000000.0;
        double step = Constants.TURRET_DEGREES_PER_SECOND * Math.min(0.05, now - lastTime);

        if (lastTime < 0)
        {
            angle = target;
        }
        else if (target > angle + step)
        {
            angle = angle + step;
        }
        else if (target < angle - step)
        {
            angle = angle - step;
        }
        else
        {
            angle = target;
        }
        lastTime = now;
        settled = Math.abs(relative - angle) <= 1.5;

        double position = Constants.FORWARD_POSITION_RIGHT_SERVO + angle / turretRange;
        if (Math.abs(position - sentPosition) > 0.0005)
        {
            sentPosition = position;
            TURRET_RIGHT.setPosition(position);
        }
    }

    public boolean settled()
    {
        return settled;
    }
}