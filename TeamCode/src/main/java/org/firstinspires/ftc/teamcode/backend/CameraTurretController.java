package org.firstinspires.ftc.teamcode.backend;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_MAX_ROTATION;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_MOVEMENT_PER_FRAME;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class CameraTurretController {
    //Variables
    private final Limelight3A limelight;
    private final Servo turretServo;
    private final Follower follower;
    private final AllianceColor alliance;
    private final Gamepad gamepad2;

    public CameraTurretController(Limelight3A limelight, Servo turretServo, Follower follower, AllianceColor alliance, Gamepad gamepad2) {
        this.limelight = limelight;
        this.turretServo = turretServo;
        this.follower = follower;
        this.alliance = alliance;
        this.gamepad2 = gamepad2;
    }

    public void init() {
        if (alliance == AllianceColor.BLUE) {
            limelight.pipelineSwitch(0);
        } else {
            limelight.pipelineSwitch(1);
        }
        limelight.start();
    }

    public double[] execute() {
        LLResult result = limelight.getLatestResult();

        //If more than 10 turn
        //Less than -10, also turn
        if (gamepad2.b) {
            turretServo.setPosition(0.166);
        } else if (result.getTx() > 10) {
            turretServo.setPosition(Math.min(turretServo.getPosition() + SERVO_MOVEMENT_PER_FRAME, SERVO_MAX_ROTATION)); //Move it 0.01 every frame
        } else if (result.getTx() < -10) {
            turretServo.setPosition(Math.max(turretServo.getPosition() - SERVO_MOVEMENT_PER_FRAME, 0)); //Move it -0.01 every frame
        }

        return new double[] {result.getTx(), result.getTy()};
    }
}
