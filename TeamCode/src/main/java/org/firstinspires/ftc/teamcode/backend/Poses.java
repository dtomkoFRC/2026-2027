package org.firstinspires.ftc.teamcode.backend;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import java.util.HashMap;

public final class Poses {
    private final HashMap<PoseEnums, Pose>  poseMap = new HashMap<>();
    final PoseFactory p = PoseFactory.degrees();
    private Follower follower;

    public Poses(Follower follower) {
        this.follower = follower;

        poseMap.put(PoseEnums.TEST_START_POSE, p.of(144, 0, 90));

        //Shooting positions
        poseMap.put(PoseEnums.BLUE_SOUTH, p.of(94, 14, 90));
        poseMap.put(PoseEnums.BLUE_NORTH, p.of(81,117, 270));
        poseMap.put(PoseEnums.RED_SOUTH, p.of(69,14, 90));
        poseMap.put(PoseEnums.RED_NORTH, p.of(54,117, 270));

        //Auto starts
        poseMap.put(PoseEnums.BLUE_CLOSE_START, p.of(79, 131, 270));
        poseMap.put(PoseEnums.BLUE_FAR_START, p.of(108, 131, 270));
        poseMap.put(PoseEnums.RED_CLOSE_START, p.of(0, 72, 90));
        poseMap.put(PoseEnums.RED_FAR_START, p.of(0, 43, 90));
    }

    public Pose getPose(PoseEnums poseEnum) {
        return poseMap.get(poseEnum);
    }

    Path buildLine(PoseEnums targetPose) {
        Pose currentPose = follower.pose();
        return line(currentPose, getPose(targetPose)).linear(currentPose, getPose(targetPose));
    }
}