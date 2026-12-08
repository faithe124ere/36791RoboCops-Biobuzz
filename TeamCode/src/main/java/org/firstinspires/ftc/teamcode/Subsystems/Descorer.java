package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Utils.HardwareNames;

public class Descorer {
    private Servo gate_left;
    private Servo gate_right;
    public Descorer(HardwareMap hardwareMap){
        gate_left = hardwareMap.get(Servo.class, HardwareNames.RAMP_LEFT);
        gate_right = hardwareMap.get(Servo.class, HardwareNames.RAMP_RIGHT);
    }


    //TEMPORARY VALUES
    public void up(){
        gate_left.setPosition(0);
        gate_right.setPosition(0);
    }
    public void down(){
        gate_left.setPosition(1);
        gate_right.setPosition(1);
    }
}
