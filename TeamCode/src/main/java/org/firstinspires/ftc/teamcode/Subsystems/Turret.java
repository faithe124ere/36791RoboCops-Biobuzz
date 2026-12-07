package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Turret {
    private Servo TURRET_RIGHT;
    //private Servo TURRET_LEFT;
    private final String ALLIANCE;

    public Turret(HardwareMap hardwareMap, String ALLIANCE){
        TURRET_RIGHT = hardwareMap.get(Servo.class, HardwareNames.TURRET_RIGHT);
        //TURRET_LEFT = hardwareMap.get(Servo.class, HardwareNames.TURRET_LEFT);
        this.ALLIANCE = ALLIANCE;
    }

    public double getTargetHeading(double x, double y) {
        double targetHeading;
        if(ALLIANCE.equals("BLUE")) {
            if(y <= 72) {
                if (x <= Constants.BLUE_HIVE1[0]) {
                    targetHeading = Math.atan(Math.abs(Constants.BLUE_HIVE1[1] - y) / Math.abs(Constants.BLUE_HIVE1[0] - x)) * (180 / Math.PI);
                }
                else {
                    targetHeading = 90 + (90 - Math.atan(Math.abs(Constants.BLUE_HIVE1[1] - y) / Math.abs(Constants.BLUE_HIVE1[0] - x)) * (180 / Math.PI));
                }
            }
            else {
                if (x <= Constants.BLUE_HIVE2[0]) {
                    targetHeading = 180 + Math.atan(Math.abs(Constants.BLUE_HIVE2[1] - y) / Math.abs(Constants.BLUE_HIVE2[0] - x)) * (180 / Math.PI);
                }
                else {
                    targetHeading = 270 + (90 - Math.atan(Math.abs(Constants.BLUE_HIVE2[1] - y) / Math.abs(Constants.BLUE_HIVE2[0] - x)) * (180 / Math.PI));
                }
            }
        }
        else {
            if(y <= 72) {
                if (x <= Constants.RED_HIVE1[0]) {
                    targetHeading = Math.atan(Math.abs(Constants.RED_HIVE1[1] - y) / Math.abs(Constants.RED_HIVE1[0] - x)) * (180 / Math.PI);
                }
                else {
                    targetHeading = 90 + (90 - Math.atan(Math.abs(Constants.RED_HIVE1[1] - y) / Math.abs(Constants.RED_HIVE1[0] - x)) * (180 / Math.PI));
                }
            }
            else {
                if (x <= Constants.RED_HIVE2[0]) {
                    targetHeading = 180 + Math.atan(Math.abs(Constants.RED_HIVE2[1] - y) / Math.abs(Constants.RED_HIVE2[0] - x)) * (180 / Math.PI);
                }
                else {
                    targetHeading = 270 + (90 - Math.atan(Math.abs(Constants.RED_HIVE2[1] - y) / Math.abs(Constants.RED_HIVE2[0] - x)) * (180 / Math.PI));
                }
            }
        }
        return targetHeading;
    }

    public void track(double x, double y, double heading) {
        if(getTargetHeading(x, y) - heading > 180) {
            //assume targetHeading is never negative or greater than 360
            //subtract (360-(target-robotheading))
            // if heading is at 360, set back to 0
            TURRET_RIGHT.setPosition(Constants.FORWARD_POSITION_RIGHT_SERVO - (2*(360-(getTargetHeading(x, y) - heading)))/360);
        }
        else {
            //add (target-robotheading)
            TURRET_RIGHT.setPosition(Constants.FORWARD_POSITION_RIGHT_SERVO + (2*(getTargetHeading(x, y) - heading))/360);
        }
        //TURRET_RIGHT.setPosition(Constants.FORWARD_POSITION_RIGHT_SERVO + (getTargetHeading(x, y) - heading)); //add (target heading - robot heading), if (target>180), subtract (360-target)
    }
} //
