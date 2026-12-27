package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

import java.util.List;

@TeleOp(name="TeleOpRose", group="Teleop")
public class TeleOpRose extends LinearOpMode {
    Robot robot;
    final String ALLIANCE = "RED";
    double xInit = 56;
    double yInit = 8;
    double hdgInit = 90;
    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap, ALLIANCE, xInit, yInit, hdgInit);

        List<LynxModule> allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }
        waitForStart();

        while(opModeIsActive()) {
            robot.teleOpController(gamepad1);
        }
    }
}