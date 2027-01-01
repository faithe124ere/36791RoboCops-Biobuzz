package org.firstinspires.ftc.teamcode.Autos;
import static com.pedropathing.api.Paths.curve;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
public class AutoPaths {
    private Follower follower;
    private PoseFactory p;

    public AutoPaths(Follower f, PoseFactory p1){
        follower = f;
        p = p1;
    }

    public Path blueParkFromScore(){
        final Pose startPose = p.of(84.7,133.3,270);
        final Pose control = p.of(119.94,111.8,270);
        final Pose park = p.of(132.81,48.01,270);
        return curve(startPose,control,park).linear(startPose,park);
    }
    public Path redParkFromScore(){
        final Pose startPose = p.of(56.4,8.5,90);
        final Pose control = p.of(17.58,28.23,90);
        final Pose park = p.of(8.62,106.77,0);
        return curve(startPose,control,park).linear(startPose,park);

    }
}
