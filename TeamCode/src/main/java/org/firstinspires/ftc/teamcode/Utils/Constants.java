package org.firstinspires.ftc.teamcode.Utils;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class Constants {

    //drive


    //intake
    public static final double INTAKE_SPEED = 1;
    public static final double OUTTAKE_SPEED = -0.5;

    //turret
    public static final double GEAR_RATIO = 0.5;
    public static final double FORWARD_POSITION_RIGHT_SERVO = 0.545;

    //stopper
    public static final double CLOSED_POSITION = 0.50;
    public static final double OPEN_POSITION = 0.70;

    //flywheel
    //public static final double BASE_FLYWHEEL_RPM = 2200; //base reference rpm corresponds to around 2 tiles behind the hive

    public static double kS = 0.087;//minimum voltage needed to overcome static friction
    public static double kV = 0.000154;//voltage required to maintain 1 unit of target velocity
    public static double kP = 0.005; //proportional

    public static double ckS = 0.0653;
    public static double ckV = 0.000150350323232;
    public static double ckP = 0.0005;
    public static double counterTarget = 4000;
    //descorer

    //limelight

    //Field constants
    public static double[] BLUE_HIVE1 = {84, 48};
    public static double[] BLUE_HIVE2 = {84, 96};
    public static double[] RED_HIVE1 = {60, 48};
    public static double[] RED_HIVE2 = {60, 96};
}