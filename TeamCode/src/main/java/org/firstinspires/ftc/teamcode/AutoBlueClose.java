package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_NORTH_CLOSE;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class AutoBlueClose extends OpMode {

    private Follower follower;
    private Poses poses;
    private Command autoRoutine() {
        return sequential(
                follow(follower, poses.buildLine(BLUE_NORTH_CLOSE)),
                follow(follower, poses.buildLine(BLUE_FLOWER_CLEAR))
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(poses.getPose(BLUE_CLOSE_START));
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
