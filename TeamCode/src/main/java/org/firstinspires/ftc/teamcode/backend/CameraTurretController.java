package org.firstinspires.ftc.teamcode.backend;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_MAX_ROTATION;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_MOVEMENT_PER_FRAME;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Servo;
public class CameraTurretController {
    //Variables
    private final Limelight3A limelight;
    private final Servo turretServo;
    private final Follower follower;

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

        //If more than 10 turn
        //Less than -10, also turn
        if (result.getTx() > 10) {
            turretServo.setPosition(Math.min(turretServo.getPosition() + SERVO_MOVEMENT_PER_FRAME, SERVO_MAX_ROTATION)); //Move it 0.01 every frame
        } else if (result.getTx() < -10) {
            turretServo.setPosition(Math.max(turretServo.getPosition() - SERVO_MOVEMENT_PER_FRAME, 0)); //Move it -0.01 every frame
        }

        return new double[] {result.getTx(), result.getTy()};
    }
}
