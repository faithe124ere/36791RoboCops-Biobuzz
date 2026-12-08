package org.firstinspires.ftc.teamcode.Robot;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class Robot {
    public Drivetrain drivetrain;
    public Intake intake;
    public Flywheel flywheel;
    public Stopper stopper;
    public Turret turret;

    public Robot(HardwareMap hardwareMap, String ALLIANCE) {
        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        stopper = new Stopper(hardwareMap);
        turret = new Turret(hardwareMap, ALLIANCE);
    }
}
