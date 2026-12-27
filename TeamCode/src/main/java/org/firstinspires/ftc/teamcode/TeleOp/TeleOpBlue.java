package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

import java.util.List;

@TeleOp(name="TeleOpBlue", group="Teleop")
public class TeleOpBlue extends LinearOpMode {
    Robot robot;
    final String ALLIANCE = "BLUE";
    double xInit = 88;
    double yInit = 136;
    double hdgInit = 270;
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