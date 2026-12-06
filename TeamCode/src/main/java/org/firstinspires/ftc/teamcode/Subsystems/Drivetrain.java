package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain {
    Follower follower;

    public Drivetrain(HardwareMap hardwareMap) {
        follower = Constants.create(hardwareMap);
    }

    public double getX(){
        return follower.pose().x();
    }

    public double getY(){
        return follower.pose().y();
    }

    public double getHeading(){
        return follower.pose().heading();
    }
}
