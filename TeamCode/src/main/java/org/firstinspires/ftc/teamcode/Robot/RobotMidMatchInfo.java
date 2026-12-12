package org.firstinspires.ftc.teamcode.Robot;

import com.pedropathing.math.Pose;

public class RobotMidMatchInfo {

    //update these at the end of auto
    //since these vars are static, they stay in the robot memory post auto and don't auto delete
    public static Pose currentPose = new Pose(0,0,0);
    public static String alliance = "";
    public static double turretPosition = 0.0;
    public static boolean autoWasCompleted = false; //this is a flag to check if auto is completed. If not, certain teleop features are disabled and a rumble/msg on driver hub will be displayed
}
//