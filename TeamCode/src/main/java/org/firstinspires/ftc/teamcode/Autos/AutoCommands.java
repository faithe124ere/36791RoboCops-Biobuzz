package org.firstinspires.ftc.teamcode.Autos;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import org.firstinspires.ftc.teamcode.Robot.Robot;
import com.pedropathing.ivy.Command;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Flywheel;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
public class AutoCommands {
    Robot robot;
    Follower follower;

    public AutoCommands(Robot r, Follower f){
        robot = r;
        follower = f;
    }

    public Command intake(){
        return sequential(
                instant(() -> robot.intake.in())
        );
    }

    public Command outtake(){
        return sequential(
                instant(() -> robot.stopper.open()),
                instant(() -> robot.intake.out())
        );
    }
    public Command shoot(){
        return sequential(
                instant(() -> robot.intake.in()),
                waitMs(400),
                instant(() -> robot.stopper.open())
        );
    }
    
}
