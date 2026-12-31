package org.firstinspires.ftc.teamcode.TeleOp;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot.Robot;
import org.firstinspires.ftc.teamcode.Robot.RobotMidMatchInfo;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Disabled
public class TeleOpBase extends LinearOpMode {

    //init constants
    Robot robot;
    Follower follower;
    double fieldHeading;
    boolean waiting = false;
    ElapsedTime delayTime = new ElapsedTime();

    public void runOpMode(){
        follower = Constants.create(hardwareMap);

        follower.setPose(RobotMidMatchInfo.currentPose);

        follower.update();


        robot = new Robot(hardwareMap,
                RobotMidMatchInfo.alliance,
                (int)(follower.pose().x()),
                (int)(follower.pose().y()),
                (int)(follower.pose().heading())
        ); //if robot class changes to doubles remove casting to int


        boolean fieldCentric = RobotMidMatchInfo.autoWasCompleted;


        telemetry.addLine("standing by for start");
        telemetry.addData("robot x coord", follower.pose().x());
        telemetry.addData("robot y coord", follower.pose().y());
        telemetry.addData("robot hdg", follower.pose().heading());
        telemetry.update();
        waitForStart();

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------//



        while(opModeIsActive()){
            //
            telemetry.addData("robot x coord", follower.pose().x());
            telemetry.addData("robot y coord", follower.pose().y());
            telemetry.addData("robot hdg", follower.pose().heading());
            //turret tracking with current position
            robot.turret.track(follower.pose().x(), follower.pose().y(), Math.toDegrees(follower.pose().heading()), follower.velocity().vx, follower.velocity().vy);

            //update the robot's field heading input for driver centric
            if(RobotMidMatchInfo.alliance.equals("Blue"))
            {
                fieldHeading = follower.pose().heading() + Math.toRadians(180);
            }
            else
            {
                fieldHeading = follower.pose().heading();
            }

            //drivetrain
            //a simple check for if the driver wants field centric
            if(gamepad1.yWasPressed() && RobotMidMatchInfo.autoWasCompleted)
            {
                fieldCentric = !fieldCentric;
            }


            //field centric
            if(fieldCentric)
            {
                follower.manual(ManualDrive.fieldCentric(-gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        -gamepad1.right_stick_x,
                        fieldHeading ));
            }
            //robot centric
            else
            {
                follower.manual(-gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        -gamepad1.right_stick_x);
            }


            //this is a simple condition to check for delay for shooting

            boolean shooting = gamepad1.right_trigger > 0.3; //boolean for if the right trigger is depressed
//------------------------------------------------------to check for shooting----------------------------------------------------------------------------------------------------------------------------------------------------------------------//
            if (shooting && !waiting)
            {//waiting is a boolean inited up top
                delayTime.reset();
                waiting = true;
            }

            else if (!shooting)
            {
                waiting = false;
            }
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------//

            // One owner per loop for intake and stopper

            //shoot w/ delay
            if (shooting)
            {
                robot.intake.in();
                if (waiting && delayTime.milliseconds() >= 500)
                {
                    robot.stopper.open();//if the robot was waiting and the delay is complete
                }

                else
                {
                    robot.stopper.close();//otherwise, stop
                }
            }
            //intake
            else if (gamepad1.right_bumper)
            {
                robot.intake.in();
                robot.stopper.close();
            }
            //outtake
            else if (gamepad1.left_bumper)
            {
                robot.intake.out();
                robot.stopper.open();
            }
            //nothing
            else
            {
                robot.intake.stop();
                robot.stopper.close();
            }
            //update required
            telemetry.update();
            follower.update();



        }
    }
}
