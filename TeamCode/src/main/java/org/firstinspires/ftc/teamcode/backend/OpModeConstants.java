package org.firstinspires.ftc.teamcode.backend;

public final class OpModeConstants {
    //Launch servo
    public static final double OPEN_LAUNCH_POS = 0;
    public static final double CLOSED_LAUNCH_POS = 0.06;
    public static final int LAUNCH_SERVO_DB_TIMER = 5;

    //Outtake
    public static final int TIME_TO_FIRE_AUTO = 3000;
    public static final int TIME_TO_REV_AUTO = 3000;
    public static final int AUTO_CLOSE_VELOCITY = 1100;
    public static final int AUTO_FAR_VELOCITY = 1150;
    public static final int TELEOP_VELOCITY = 1100;
    public static final int VELOCITY_BOOST = 100;
//    public static final int AUTO_INCREASED_VELOCITY = 2200;

    //Camera & Turret
    public static final double SERVO_MOVEMENT_PER_QUARTER_ROTATION = 0.244;
    public static final double SERVO_MOVEMENT_PER_FRAME = 0.007;
    public static final double SERVO_MAX_ROTATION = 0.41;
    public static final double SERVO_CENTER_FIRING = 0.166;
    public static final double SERVO_RIGHT_FIRING = 0.22;
    public static final double SERVO_AUTO_START_FIRING = 0.152;

    //Intake
    public static final double INTAKE_SERVO_POS = 0.33;
    public static final double FLOWER_SERVO_OPEN = 0.3;
    public static final double FLOWER_SERVO_CLOSED = 0.7;
    public static final int TIME_TO_INTAKE_AUTO = 5000;
}
