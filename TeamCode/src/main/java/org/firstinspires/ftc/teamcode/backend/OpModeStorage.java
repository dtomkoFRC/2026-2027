package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.math.Pose;

public class OpModeStorage {
    private static Pose autoEndPose = new Pose(144, 144, Math.toRadians(90));

    public static void setPose(Pose pose) {
        autoEndPose = pose;
    }

    public static Pose getPose() {
        return autoEndPose;
    }
}
