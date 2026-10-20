package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class AutoTemplate extends OpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();

    //Poses
    private final Pose startPose = p.of(72,0, 90);
    private final Pose park = p.of(131, 25, 90);
    private final Pose controlPose = p.of(120, 62, 90);
    private final Pose park2 = p.of(136, 114, 90);

    //Paths
    private Path park() {
        return line(startPose, park).linear(startPose, park);
    }

    private Path park2() {
        return curve(park, controlPose, park2).linear(park, park2);
    }

    //Ivy commands
    private Command autoRoutine() {
        return sequential(
                follow(follower, park()),
                follow(follower, park2())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }

    @Override
    public void stop() {
        OpModeStorage.setPose(follower.pose());
    }
}
