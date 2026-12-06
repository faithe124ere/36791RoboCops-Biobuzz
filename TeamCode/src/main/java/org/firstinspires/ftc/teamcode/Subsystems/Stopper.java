package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.Constants;
import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Stopper {
    private final Servo stopper;
    public Stopper(HardwareMap hardwareMap){
        stopper = hardwareMap.get(Servo.class, HardwareNames.STOPPER);
    }


    //behavior
    public void open(){
        stopper.setPosition(Constants.OPEN_POSITION);
    }
    public void close(){
        stopper.setPosition(Constants.CLOSED_POSITION);
    }

}
