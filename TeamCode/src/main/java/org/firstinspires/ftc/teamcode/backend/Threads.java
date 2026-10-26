package org.firstinspires.ftc.teamcode.backend;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.AllianceColor;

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

        public IntakeThread(DcMotor intakeMotor) {
            this.intakeMotor = intakeMotor;
        }

        public void run() {
            while (!hasStopped.get()) {
                intakeMotor.setPower(gamepad1.left_trigger * 0.4);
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

    public static class LaunchServoThread implements Runnable {
        ColorSensorEx colorSensor1;
        Servo launchServo;
        byte[] argb;

        public LaunchServoThread(ColorSensorEx colorSensor1, Servo launchServo) {
            this.colorSensor1 = colorSensor1;
            this.launchServo = launchServo;
        }

        public void run() {
            argb = colorSensor1.getARGB();
        }
    }

    public static class PositionSolvingThread implements Runnable {
        Follower follower;
        AllianceColor color;
        Pose currentPose;
        TeleOpPoses poses;

        public PositionSolvingThread(Follower follower, AllianceColor color, TeleOpPoses poses) {
            this.follower = follower;
            this.color = color;
            this.poses = poses;
        }

        public void run() {
            while (!hasStopped.get()) {
                if (!follower.following()) {
                    switch (color) {
                        case BLUE:
                            if (gamepad1.dpad_right) {
                                currentPose = follower.pose();
                                if (currentPose.y() < 33) {
                                    follower.follow(buildLine(PoseEnums.BLUE_SOUTH));
                                }
                            } else if (gamepad1.dpad_left) {
                                currentPose = follower.pose();
                                if (currentPose.y() > 95) {
                                    follower.follow(buildLine(PoseEnums.BLUE_NORTH));
                                }
                            }
                            break;

                        case RED:
                            if (gamepad1.dpad_left) {
                                currentPose = follower.pose();
                                if (currentPose.y() < 33) {
                                    follower.follow(buildLine(PoseEnums.RED_SOUTH));
                                }
                            } else if (gamepad1.dpad_right) {
                                currentPose = follower.pose();
                                if (currentPose.y() > 95) {
                                    follower.follow(buildLine(PoseEnums.RED_NORTH));
                                }
                            }
                            break;
                    }
                }
            }
        }

        private Path buildLine(PoseEnums targetPose) {
            return line(currentPose, poses.getPose(targetPose)).linear(currentPose, poses.getPose(targetPose));
        }
    }
}
