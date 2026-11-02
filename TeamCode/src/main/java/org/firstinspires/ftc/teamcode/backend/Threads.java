package org.firstinspires.ftc.teamcode.backend;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.concurrent.atomic.AtomicReference;

public class Threads {

    private static Gamepad gamepad1;
    private static Gamepad gamepad2;
    private static AtomicReference<Boolean> hasStopped;

    public static void setGamepads(Gamepad gamepad1, Gamepad gamepad2){
        Threads.gamepad1 = gamepad1;
        Threads.gamepad2 = gamepad2;
    }

    public static void setVariables(AtomicReference<Boolean> hasStopped) {
        Threads.hasStopped = hasStopped;
    }

    public static class IntakeThread implements Runnable {
        DcMotor intakeMotor;
        CRServo intakeServo;

        public IntakeThread(DcMotor intakeMotor, CRServo intakeServo) {
            this.intakeMotor = intakeMotor;
            this.intakeServo = intakeServo;
        }

        public void run() {
            while (!hasStopped.get()) {
                intakeMotor.setPower(gamepad1.left_trigger);
                if (gamepad1.left_bumper) {
                    intakeServo.setPower(1);
                } else {
                    intakeServo.setPower(0);
                }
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
        NormalizedColorSensor colorSensor1;
        Servo launchServo;
        NormalizedRGBA colors;

        public LaunchServoThread(NormalizedColorSensor colorSensor1, Servo launchServo) {
            this.colorSensor1 = colorSensor1;
            this.launchServo = launchServo;
        }

        public void run() {
            while (!hasStopped.get()) {
//                colors = colorSensor1.getNormalizedColors();
//                colors.red *= 1000;
//                colors.green *= 1000;
//                colors.blue *= 1000;
//
//                if (colors.red > colors.blue && colors.green > colors.blue) {
//                    launchServo.setPosition(0.05);
//                    break;
//                }
//                if (colors.red > colors.green || colors.red > colors.blue) {
//                    launchServo.setPosition(0);
//                    break;
//                }
//                if (colors.blue > colors.red || colors.blue > colors.green) {
//                    launchServo.setPosition(0);
//                    break;
//                }

                
            }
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

    public static class GamepadLightingThread implements Runnable {
        ElapsedTime timer;

        public GamepadLightingThread(ElapsedTime timer) {
            this.timer = timer;
        }

        public void run() {
            while (!hasStopped.get()) {
                if (timer.seconds() < 90) {
                    gamepad1.setLedColor(255, 0, 0, -1);
                    gamepad2.setLedColor(252, 243,174, -1);
                } else {
                    gamepad1.setLedColor(255, 255 ,255, -1);
                    gamepad2.setLedColor(255, 255 ,255, -1);
                    try {
                        Thread.sleep(250);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    gamepad1.setLedColor(0, 128, 255, -1);
                    gamepad2.setLedColor(0, 128, 255, -1);
                    try {
                        Thread.sleep(250);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}