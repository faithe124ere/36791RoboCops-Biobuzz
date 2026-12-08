package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class ComputerVision {
    Limelight3A limelight;

    private Pose3D latestPose = null;
    private boolean hasTarget = false;
    public ComputerVision(HardwareMap hardwareMap){
        limelight = hardwareMap.get(Limelight3A.class, HardwareNames.LIMELIGHT);
        limelight.pipelineSwitch(0);
        limelight.start();
    }

    //convert follower (pedropathing odometry) heading to degrees,
    //update the limelight's orientation
    //scan for the field and if april tags detected and valid create pose from it
    //use for absolute position correction in auto, probably not good for teleop to keep loop times down
    public void update(Follower follower){
        double yawDegrees = Math.toDegrees(follower.pose().heading());

        limelight.updateRobotOrientation(yawDegrees);

        LLResult result = limelight.getLatestResult();
        if(result != null && result.isValid() && result.getBotpose_MT2()!= null){
            latestPose = result.getBotpose_MT2();
            hasTarget=true;
        }
        else{
            hasTarget=false;
        }
    }
    public boolean hasValidTarget() {
        return hasTarget && latestPose != null;
    }


    //you dont really need this since we have pedropathing dead wheel
    public double getX() {
        return hasValidTarget() ? latestPose.getPosition().x : 0.0;
    }

    public double getY() {
        return hasValidTarget() ? latestPose.getPosition().y : 0.0;
    }


    //z is the height that the limelight is calculating
    //you may be wondering why we need this
    //if the april tags report the robot in the air or underground, use this as a check
    //to reject x and y
    public double getZ() {
        return hasValidTarget() ? latestPose.getPosition().z : 0.0;
    }

    public Pose3D getPose3D() {
        return latestPose;
    }

    public void stop() {
        limelight.stop();
    }
}
