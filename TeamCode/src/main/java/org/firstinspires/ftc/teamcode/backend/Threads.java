package org.firstinspires.ftc.teamcode.backend;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.CLOSED_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.OPEN_LAUNCH_POS;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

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
        DcMotor upperIntakeMotor;

        public IntakeThread(DcMotor intakeMotor, DcMotor upperIntakeMotor) {
            this.intakeMotor = intakeMotor;
            this.upperIntakeMotor = upperIntakeMotor;
        }

        public void run() {
            while (!hasStopped.get()) {
                intakeMotor.setPower(gamepad2.left_trigger);
                if (gamepad2.left_bumper) {
                    upperIntakeMotor.setPower(1);
                } else {
                    upperIntakeMotor.setPower(0);
                }
            }
        }
    }

    public static class OuttakeThread implements Runnable {
        DcMotorEx outtakeMotor;

        public OuttakeThread(DcMotorEx outtakeMotor) {
            this.outtakeMotor = outtakeMotor;
        }

        public void run() {
            while (!hasStopped.get()) {
//                outtakeMotor.setPower(gamepad1.right_trigger);
                  if (gamepad1.y) {
                      outtakeMotor.setVelocity(2500);
                  } else if (gamepad1.x) {
                      outtakeMotor.setVelocity(1500);
                  } else if (gamepad1.b) {
                      outtakeMotor.setVelocity(750);
                  } else {
                      outtakeMotor.setVelocity(0);
                  }
            }
        }
    }

    public static class LaunchServoThread implements Runnable {
        RevColorSensorV3 colorSensor1;
        RevColorSensorV3 colorSensor2;
        Servo launchServo;
        Servo light1;
        NormalizedRGBA colors1;
        NormalizedRGBA colors2;
        double distance1;
        double distance2;

        public LaunchServoThread(RevColorSensorV3 colorSensor1, RevColorSensorV3 colorSensor2, Servo launchServo, Servo light1) {
            this.colorSensor1 = colorSensor1;
            this.colorSensor2 = colorSensor2;
            this.launchServo = launchServo;
            this.light1 = light1;
        }

        public void run() {
            while (!hasStopped.get()) {
                colors1 = colorSensor1.getNormalizedColors();
                colors2 = colorSensor2.getNormalizedColors();

                distance1 = colorSensor1.getDistance(DistanceUnit.CM);
                distance2 = colorSensor2.getDistance(DistanceUnit.CM);

                if ((distance1 < 4 || distance2 < 3)) { //Is there a ball there at all?
                    if ((colors1.blue > colors1.green && colors1.green > colors2.red) || //Checking if it's blue
                            (colors2.blue > colors2.green && colors2.green > colors2.red)) {
                        launchServo.setPosition(OPEN_LAUNCH_POS);
                        light1.setPosition(0.611);
                        sleep(1500);
                        light1.setPosition(0);
                    } else if ((colors1.red > colors1.green && colors1.green > colors1.blue) || //Checking if it's red
                            (colors2.red > colors2.green && colors2.green > colors2.blue)) {
                        launchServo.setPosition(OPEN_LAUNCH_POS);
                        light1.setPosition(0.277);
                        sleep(1500);
                        light1.setPosition(0);
                    } else { //Then it's yellow
                        launchServo.setPosition(CLOSED_LAUNCH_POS);
                        light1.setPosition(0.388);
                        sleep(1500);
                        light1.setPosition(0);
                    }
                }
            }
        }
    }

//    public static class PositionSolvingThread implements Runnable {
//        Follower follower;
//        AllianceColor color;
//        Pose currentPose;
//        Poses poses;

//        public PositionSolvingThread(Follower follower, AllianceColor color, Poses poses) {
//            this.follower = follower;
//            this.color = color;
//            this.poses = poses;
//        }
//
//        public void run() {
//            while (!hasStopped.get()) {
//                if (!follower.following()) {
//                    switch (color) {
//                        case BLUE:
//                            if (gamepad1.dpad_right) {
//                                currentPose = follower.pose();
//                                if (currentPose.y() < 33) {
//                                    follower.follow(poses.buildLine(PoseEnums.BLUE_SOUTH));
//                                }
//                            } else if (gamepad1.dpad_left) {
//                                currentPose = follower.pose();
//                                if (currentPose.y() > 95) {
//                                    follower.follow(poses.buildLine(PoseEnums.BLUE_NORTH));
//                                }
//                            }
//                            break;
//
//                        case RED:
//                            if (gamepad1.dpad_left) {
//                                currentPose = follower.pose();
//                                if (currentPose.y() < 33) {
//                                    follower.follow(poses.buildLine(PoseEnums.RED_SOUTH));
//                                }
//                            } else if (gamepad1.dpad_right) {
//                                currentPose = follower.pose();
//                                if (currentPose.y() > 95) {
//                                    follower.follow(poses.buildLine(PoseEnums.RED_NORTH));
//                                }
//                            }
//                            break;
//                    }
//                }
//            }
//        }
//    }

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
                    sleep(250);
                    gamepad1.setLedColor(0, 128, 255, -1);
                    gamepad2.setLedColor(0, 128, 255, -1);
                    sleep(250);
                }
            }
        }
    }

    public static class LimelightThread implements Runnable {
        private Limelight3A limelight;
        private LLResult result;

        public LimelightThread(Limelight3A limelight) {
            this.limelight = limelight;
        }

        public void run() {
            while (!hasStopped.get()){
                result = limelight.getLatestResult();
            }
        }
    }

    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException ignored) {}
    }
}