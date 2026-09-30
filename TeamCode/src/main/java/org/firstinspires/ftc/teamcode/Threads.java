package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Threads {
    public static class IntakeThread implements Runnable {
        DcMotor intakeMotor;
        Gamepad gamepad1;

        public IntakeThread(DcMotor intakeMotor, Gamepad gamepad1) {
            this.intakeMotor = intakeMotor;
            this.gamepad1 = gamepad1;
        }

        public void run() {
            while (true) {
                intakeMotor.setPower(gamepad1.left_trigger);
            }
        }
    }

    public static class OuttakeThread implements Runnable {
        DcMotor outtakeMotor;
        Gamepad gamepad1;

        public OuttakeThread(DcMotor outtakeMotor, Gamepad gamepad1) {
            this.outtakeMotor = outtakeMotor;
            this.gamepad1 = gamepad1;
        }

        public void run() {
            while (true) {
                outtakeMotor.setPower(-gamepad1.right_trigger);
            }
        }
    }
}
