package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

import java.util.concurrent.atomic.AtomicReference;

public class Threads {

    private static Gamepad gamepad1;
    private static Gamepad gamepad2;
    private static AtomicReference<Boolean> hasStopped;

    public static void setGamepads(Gamepad gamepad1, Gamepad gamepad2){
        Threads.gamepad1 = gamepad1;
        Threads.gamepad2 = gamepad2;
    }

    public static void setVariables(AtomicReference<Boolean> hasStopped){
        Threads.hasStopped = hasStopped;
    }

    public static class IntakeThread implements Runnable {
        DcMotor intakeMotor;
        CRServo leftFlowerServo;

        public IntakeThread(DcMotor intakeMotor, CRServo leftFlowerServo) {
            this.intakeMotor = intakeMotor;
            this.leftFlowerServo = leftFlowerServo;
        }

        public void run() {
            while (!hasStopped.get()) {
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
            while (!hasStopped.get()) {
                outtakeMotor.setPower(gamepad1.right_trigger);
            }
        }
    }

    public static class PositionSolvingThread implements Runnable {
        Follower follower;

        public PositionSolvingThread(Follower follower) {
            this.follower = follower;
        }

        public void run() {
            while (!hasStopped.get()) {

            }
        }
    }
}
