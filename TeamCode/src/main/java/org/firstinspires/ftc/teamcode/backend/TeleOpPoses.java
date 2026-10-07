package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.math.Pose;

import java.util.HashMap;

public final class TeleOpPoses {
    private final HashMap<String, Pose>  poseMap = new HashMap<>();
    public static final String TEST_START_POSE = "TEST_START_POSE";
    public static final String BLUE_NORTH = "BLUE_NORTH";
    public static final String BLUE_SOUTH = "BLUE_SOUTH";
    public static final String RED_NORTH = "RED_NORTH";
    public static final String RED_SOUTH = "RED_SOUTH";
    public TeleOpPoses() {
        poseMap.put(TEST_START_POSE, new Pose(144, 0, Math.toRadians(90)));
        poseMap.put(BLUE_SOUTH, new Pose(94, 14, Math.toRadians(90)));
        poseMap.put(BLUE_NORTH, new Pose(81,117,Math.toRadians(270)));
        poseMap.put(RED_SOUTH, new Pose(69,14,Math.toRadians(90)));
        poseMap.put(RED_NORTH, new Pose(54,117,Math.toRadians(270)));
    }

    public Pose getPose(String poseString) {
        return poseMap.get(poseString);
    }
}
