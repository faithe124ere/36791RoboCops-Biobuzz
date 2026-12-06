package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Turret {
    private Servo TURRET_RIGHT;
    private Servo TURRET_LEFT;
    private final String ALLIANCE;

    public Turret(HardwareMap hardwareMap, String ALLIANCE){
        TURRET_RIGHT = hardwareMap.get(Servo.class, HardwareNames.TURRET_RIGHT);
        TURRET_LEFT = hardwareMap.get(Servo.class, HardwareNames.TURRET_LEFT);
        this.ALLIANCE = ALLIANCE;
    }

    public double getTargetHeading(double x, double y) {
        double targetHeading;
        if(ALLIANCE.equals("BLUE")) {
            if(y <= 72) {
                targetHeading = 90 - Math.atan((Constants.BLUE_HIVE1[0] - x) / (Constants.BLUE_HIVE1[1] - y));
            }
            else {
                targetHeading = 90 - Math.atan((Constants.BLUE_HIVE2[0] - x) / (Constants.BLUE_HIVE2[1] - y));
            }
        }
        else {
            if(y <= 72) {
                targetHeading = 90 - Math.atan((Constants.RED_HIVE1[0] - x) / (Constants.RED_HIVE1[1] - y));
            }
            else {
                targetHeading = 90 - Math.atan((Constants.RED_HIVE2[0] - x) / (Constants.RED_HIVE2[1] - y));
            }
        }
        return targetHeading * (180 / Math.PI);
    }

    public void track(double x, double y, double heading) {

    }
}
