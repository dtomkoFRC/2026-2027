package org.firstinspires.ftc.teamcode.backend;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import java.util.HashMap;

public final class Poses {
    private final HashMap<PoseEnums, Pose>  poseMap = new HashMap<>();
    final PoseFactory p = PoseFactory.degrees();
    private final Follower follower;

    public Poses(Follower follower) {
        this.follower = follower;

        poseMap.put(PoseEnums.TEST_START_POSE, p.of(144, 0, 90));
        poseMap.put(PoseEnums.RED_CALIBRATION, p.of(5, 131, 270));

        //Shooting positions
        poseMap.put(PoseEnums.BLUE_SOUTH, p.of(94, 10, 90));
        poseMap.put(PoseEnums.BLUE_NORTH, p.of(81,131, 270));
        poseMap.put(PoseEnums.RED_SOUTH, p.of(69,0, 90));
        poseMap.put(PoseEnums.RED_NORTH, p.of(54,117, 270));

        //Auto starts
        poseMap.put(PoseEnums.BLUE_CLOSE_START, p.of(79, 131, 270));
        poseMap.put(PoseEnums.BLUE_FAR_START, p.of(108, 131, 270));
        poseMap.put(PoseEnums.RED_CLOSE_START, p.of(72, 0, 90));
        poseMap.put(PoseEnums.RED_FAR_START, p.of(43, 0, 90));

        //Auto move-to
        poseMap.put(PoseEnums.BLUE_FLOWER_CLEAR, p.of(129, 82, 0));
        poseMap.put(PoseEnums.RED_FLOWER_CLEAR, p.of(19, 49, 180));
        poseMap.put(PoseEnums.BLUE_FLOWER_SAFE_SERVO_DISTANCE, p.of(120, 82, 0));
        poseMap.put(PoseEnums.RED_FLOWER_SAFE_SERVO_DISTANCE, p.of(28, 49, 180));
        poseMap.put(PoseEnums.BLUE_FLOWER_BALL_RELEASE_POSITION, p.of(127, 82, 0));
        poseMap.put(PoseEnums.RED_FLOWER_BALL_RELEASE_POSITION, p.of(21, 49, 180));

        poseMap.put(PoseEnums.BLUE_NORTH_CLOSE, p.of(79, 103, 270));
        poseMap.put(PoseEnums.RED_SOUTH_CLOSE, p.of(72, 28, 90));

//        poseMap.put(PoseEnums.BLUE_EAST_WALL, p.of(124, 103, 270));
//        poseMap.put(PoseEnums.RED_WEST_WALL, p.of(25, 28, 90));

        poseMap.put(PoseEnums.BLUE_OPPOSITE_SIDE_CONNECTION, p.of(121, 10, 90));
        poseMap.put(PoseEnums.RED_OPPOSITE_SIDE_CONNECTION, p.of(23, 117, 270));

        poseMap.put(PoseEnums.BLUE_PARK, p.of(128, 15, 270));
        poseMap.put(PoseEnums.RED_PARK, p.of(22, 113, 90));
    }

    public Pose getPose(PoseEnums poseEnum) {
        return poseMap.get(poseEnum);
    }

    //Accepts pose enumeration as current pose for auto
    public Path buildLine(PoseEnums currentPose, PoseEnums targetPose) {
        return line(getPose(currentPose), getPose(targetPose)).linear(getPose(currentPose), getPose(targetPose));
    }

    //Accepts pose for teleop
    public Path buildLine(Pose currentPose, PoseEnums targetPose) {
        return line(currentPose, getPose(targetPose)).linear(currentPose, getPose(targetPose));
    }

    //Accepts pose enumeration for auto
    public Path buildCurve(PoseEnums currentPose, PoseEnums intermediatePose, PoseEnums targetPose) {
        return curve(getPose(currentPose), getPose(intermediatePose), getPose(targetPose)).linear(getPose(currentPose), getPose(targetPose));
    }
}