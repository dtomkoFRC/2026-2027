package org.firstinspires.ftc.teamcode.backend;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TELEOP_VELOCITY;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class RevNotifierController {
    private final MotorEx outtakeMotor;
    private final Gamepad gamepad1;
    private final Servo light1;

    public RevNotifierController(MotorEx outtakeMotor, Gamepad gamepad1, Servo light1) {
        this.outtakeMotor = outtakeMotor;
        this.gamepad1 = gamepad1;
        this.light1 = light1;
    }

    public void execute() {
        if (outtakeMotor.getVelocity() >= TELEOP_VELOCITY - 50) {
            gamepad1.rumble(-1);
            light1.setPosition(0.5);
        } else if (outtakeMotor.getVelocity() >= TELEOP_VELOCITY - 250) {
            light1.setPosition(0.388);
            gamepad1.stopRumble();
        } else {
            gamepad1.stopRumble();
            light1.setPosition(0);
        }
    }
}
