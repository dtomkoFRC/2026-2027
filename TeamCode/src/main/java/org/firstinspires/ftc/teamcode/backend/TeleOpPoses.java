package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.math.Pose;

import java.util.HashMap;

public final class TeleOpPoses {
    private final HashMap poseMap = new HashMap<>();

    //Park poses
    private final Pose testStartPose = new Pose(144, 0, Math.toRadians(90));

    //hive poses
    private final Pose hiveRight = new Pose(94, 14, Math.toRadians(90));
    public TeleOpPoses() {
        poseMap.put("testStartPose", testStartPose);
        poseMap.put("hiveRight", hiveRight);
    }

    public Pose getPose(String poseString) {
        return (Pose)poseMap.get(poseString);
    }
}
