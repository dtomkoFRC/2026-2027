package org.firstinspires.ftc.teamcode.backend;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Threads {

    private static Gamepad gamepad1;
    private static Gamepad gamepad2;

    public static void setGamepads(Gamepad gamepad1, Gamepad gamepad2){
        Threads.gamepad1 = gamepad1;
        Threads.gamepad2 = gamepad2;
    }
    public static class IntakeThread implements Runnable {
        DcMotor intakeMotor;
        CRServo leftFlowerServo;

        public IntakeThread(DcMotor intakeMotor, CRServo leftFlowerServo) {
            this.intakeMotor = intakeMotor;
            this.leftFlowerServo = leftFlowerServo;
        }

        public void run() {
            while (true) {
                intakeMotor.setPower(gamepad1.left_trigger);
                if (gamepad1.dpad_left)
                    leftFlowerServo.setPower(1);
                else
                    leftFlowerServo.setPower(0);
            }
        }
    }

    public static class OuttakeThread implements Runnable {
        DcMotor outtakeMotor;

        public OuttakeThread(DcMotor outtakeMotor) {
            this.outtakeMotor = outtakeMotor;
        }

        public void run() {
            while (true) {
                outtakeMotor.setPower(gamepad1.right_trigger);
            }
        }
    }
}
