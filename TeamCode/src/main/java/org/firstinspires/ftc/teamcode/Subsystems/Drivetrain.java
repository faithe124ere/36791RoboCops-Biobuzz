package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain {
    public Follower follower;

    public Drivetrain(HardwareMap hardwareMap, double xInit, double yInit, double hdgInit) {
        follower = Constants.create(hardwareMap);
        PoseFactory p = PoseFactory.degrees();
        Pose startPose = p.of(xInit,yInit,hdgInit);
        follower.setPose(startPose);
    }

    public double getX(){
        return follower.pose().x();
    }

    public double getY(){
        return follower.pose().y();
    }

    public double getHeading(){
        return follower.pose().heading() * (180/Math.PI);
    }

    public void updateFollower() {
        follower.update();
    }
}
