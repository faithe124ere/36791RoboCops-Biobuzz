package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;

import java.util.List;

@TeleOp(name="TeleOpMain", group="Teleop")
public class TeleOpMain extends LinearOpMode {
    Robot robot;
    String ALLIANCE = RobotMidMatchInfo.alliance;
    double xInit = RobotMidMatchInfo.currentPose.x();
    double yInit = RobotMidMatchInfo.currentPose.y();
    double hdgInit = Math.toDegrees(RobotMidMatchInfo.currentPose.heading());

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