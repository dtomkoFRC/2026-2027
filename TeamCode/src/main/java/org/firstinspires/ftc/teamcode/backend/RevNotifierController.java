package org.firstinspires.ftc.teamcode.backend;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;

public class RevNotifierController {
    private final DcMotorEx outtakeMotor;
    private final Gamepad gamepad1;

    public RevNotifierController(DcMotorEx outtakeMotor, Gamepad gamepad1) {
        this.outtakeMotor = outtakeMotor;
        this.gamepad1 = gamepad1;
    }

    public void execute() {
        if (outtakeMotor.getVelocity() >= 1300) {
            gamepad1.rumble(-1);
        } else {
            gamepad1.stopRumble();
        }
    }
}
