package org.firstinspires.ftc.teamcode.Math;

import org.firstinspires.ftc.teamcode.Utils.Constants;

public class Interpolation {
    private final String ALLIANCE;

    public Interpolation(String ALLIANCE) {
        this.ALLIANCE = ALLIANCE;
    }

    public double getDistToHive(double x, double y) {
        if(ALLIANCE.equals("BLUE")) {
            if(y <= 72) {
                return Math.sqrt(Math.pow(Constants.BLUE_HIVE1[0] - x, 2) + Math.pow(Constants.BLUE_HIVE1[1] - y, 2));
            }
            else {
                return Math.sqrt(Math.pow(Constants.BLUE_HIVE2[0] - x, 2) + Math.pow(Constants.BLUE_HIVE2[1] - y, 2));
            }
        }
        else {
            if(y <= 72) {
                return Math.sqrt(Math.pow(Constants.RED_HIVE1[0] - x, 2) + Math.pow(Constants.RED_HIVE1[1] - y, 2));
            }
            else {
                return Math.sqrt(Math.pow(Constants.RED_HIVE2[0] - x, 2) + Math.pow(Constants.RED_HIVE2[1] - y, 2));
            }
        }
    }

    public double getTargetVelocity(double x, double y) {
        //return getDistToHive(x, y); //Find equation for velocity vs distance (to hive) using a data table and testing
        return 2400; // temporary until interpolation equation
    }
}