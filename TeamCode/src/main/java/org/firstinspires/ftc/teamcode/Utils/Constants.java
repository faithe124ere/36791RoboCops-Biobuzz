package org.firstinspires.ftc.teamcode.Utils;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class Constants {

    public static final double INTAKE_SPEED = 1;
    public static final double OUTTAKE_SPEED = -0.5;

    public static final double GEAR_RATIO = 0.5;
    public static final double FORWARD_POSITION_RIGHT_SERVO = 0.545;
    public static final double TURRET_SERVO_RANGE = 350;
    public static final double TURRET_FORWARD = -1;
    public static final double TURRET_DEGREES_PER_SECOND = 270;

    public static final double CLOSED_POSITION = 0.50;
    public static final double OPEN_POSITION = 0.76;

    public static double kS = 0.067;
    public static double kV = 0.000347;
    public static double kP = 0.0025;
    public static double TUNED_AT_VOLTS = 12.95;
    public static double counterPower = 0.7;

    public static double INTAKE_LEAD_SECONDS = 0.15;
    public static double READY_MAX_WAIT_SECONDS = 1.0;

    public static double ckS = 0.0653;
    public static double ckV = 0.000150350323232;
    public static double ckP = 0.0005;

    public static double[] BLUE_HIVE1 = {89, 56};
    public static double[] BLUE_HIVE2 = {89, 88};
    public static double[] RED_HIVE1 = {55, 56};
    public static double[] RED_HIVE2 = {55, 88};

    public static double pollenFieldVelocity = 100.0; //please fill in soon (INCHES/SECOND)
}