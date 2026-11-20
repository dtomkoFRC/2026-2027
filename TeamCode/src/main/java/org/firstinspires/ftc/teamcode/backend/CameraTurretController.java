package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Servo;

public class CameraTurretController {
    //Variables
    private Limelight3A limelight;
    private Servo turretServo;
    private Follower follower;

    //Constants
    private final double SERVO_MOVEMENT_PER_QUARTER_ROTATION = 0.244;

    public CameraTurretController(Limelight3A limelight, Servo turretServo, Follower follower) {
        this.limelight = limelight;
        this.turretServo = turretServo;
        this.follower = follower;
    }

    public void init() {
        limelight.pipelineSwitch(0);
        limelight.start();
    }

    public double[] execute() {
        LLResult result = limelight.getLatestResult();

        return new double[]{result.getTx(), result.getTy()};
    }
}
