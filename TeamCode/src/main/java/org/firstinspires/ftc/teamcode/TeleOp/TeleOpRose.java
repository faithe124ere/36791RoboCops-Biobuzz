package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

@TeleOp(name="TeleOpRose", group="Teleop")
public class TeleOpRose extends LinearOpMode {
    Robot robot;
    final String ALLIANCE = "RED";
    double xInit = RobotMidMatchInfo.currentPose.x();
    double yInit = RobotMidMatchInfo.currentPose.y();
    double hdgInit = RobotMidMatchInfo.currentPose.heading();
    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap, ALLIANCE, xInit, yInit, hdgInit);
        waitForStart();

        while(opModeIsActive()) {
            robot.teleOpController(gamepad1);
        }
    }
}