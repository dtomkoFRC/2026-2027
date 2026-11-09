package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_SOUTH_CLOSE;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class AutoRedClose extends OpMode {

    private Follower follower;
    private Poses poses;
    private Command autoRoutine() {
        return sequential(
                follow(follower, poses.buildLine(RED_SOUTH_CLOSE)),
                follow(follower, poses.buildLine(RED_FLOWER_CLEAR))
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(poses.getPose(RED_CLOSE_START));
        follower.update();

        poses = new Poses(follower);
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
