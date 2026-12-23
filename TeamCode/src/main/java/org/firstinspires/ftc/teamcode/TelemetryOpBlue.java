package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.backend.AllianceColor.BLUE;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.CLOSED_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.FLOWER_SERVO_CLOSED;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.FLOWER_SERVO_OPEN;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.INTAKE_SERVO_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.OPEN_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TELEOP_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.VELOCITY_BOOST;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.backend.AllianceColor;
import org.firstinspires.ftc.teamcode.backend.CameraTurretController;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.PoseEnums;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.backend.RevNotifierController;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.List;

@TeleOp(name = "TelemetryOpBlue", group = "OpMode")
public class TelemetryOpBlue extends OpMode {
    //Motor declarations
    DcMotor intakeMotor;
    DcMotor upperIntakeMotor;
    MotorEx outtakeMotor;
    DcMotor outtakeLaunch;
    Servo launchServo;
    Servo turretServo;
    Servo intakeServo;
    Servo flowerServo1;
    Servo flowerServo2;

    //Sensor declarations
    Limelight3A limelight;
    RevColorSensorV3 colorSensor1;
    RevColorSensorV3 colorSensor2;

    //Light declarations
    Servo light1;

    //Variables
    private Follower follower;
    private CameraTurretController camControl;
    private RevNotifierController revNotifier;
    Pose currentPose;
    private Poses poses;
    NormalizedRGBA colors1;
    NormalizedRGBA colors2;
    double distance1;
    double distance2;
//    private final Thread[] threads = new Thread[0];
    private final ElapsedTime timer = new ElapsedTime();
    double timeAtServoMoveMs = 0;
    double timeAtFlowerMoveMs = 0;

    //Constants
    private final AllianceColor ALLIANCE = BLUE;

    @Override
    public void init() {
        //Enables bulk read for better performance
        List<LynxModule> hubs = hardwareMap.getAll(LynxModule.class);

        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = new MotorEx(hardwareMap, "outtakeMotor");
        outtakeLaunch = hardwareMap.get(DcMotor.class, "outtakeLaunch");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        turretServo = hardwareMap.get(Servo.class, "turretServo");
        intakeServo = hardwareMap.get(Servo.class, "intakeServo");
        flowerServo1 = hardwareMap.get(Servo.class, "flowerServo1");
        flowerServo2 = hardwareMap.get(Servo.class, "flowerServo2");
        colorSensor1 = hardwareMap.get(RevColorSensorV3.class, "colorSensor1");
        colorSensor2 = hardwareMap.get(RevColorSensorV3.class, "colorSensor2");
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        light1 = hardwareMap.get(Servo.class, "light1");

        HardwareConfig hardwareConfig = new HardwareConfig(upperIntakeMotor, outtakeMotor, outtakeLaunch, turretServo, colorSensor1, colorSensor2);
        hardwareConfig.applyConfig();

        follower = Constants.create(hardwareMap);

        poses = new Poses(follower);

//        Threads.setGamepads(gamepad1, gamepad2);

        camControl = new CameraTurretController(limelight, turretServo, follower, ALLIANCE, gamepad2);
        camControl.init();

        revNotifier = new RevNotifierController(outtakeMotor, gamepad1, light1);

        launchServo.setPosition(CLOSED_LAUNCH_POS);
        //Initialize threads
//        threads[0] = new Thread(new Threads.IntakeThread(intakeMotor, upperIntakeMotor));
//        threads[1] = new Thread(new Threads.OuttakeThread(outtakeMotor));
//        threads[2] = new Thread(new Threads.LaunchServoThread(colorSensor1, colorSensor2, launchServo, light1));
//        threads[3] = new Thread(new Threads.PositionSolvingThread(follower, AllianceColor.BLUE, poses));
//        threads[4] = new Thread(new Threads.GamepadLightingThread(timer));
    }

    @Override
    public void start() {
        timer.reset();
        follower.setPose(OpModeStorage.getPose());
        flowerServo1.setPosition(FLOWER_SERVO_CLOSED);
        flowerServo2.setPosition(FLOWER_SERVO_OPEN);
//        for (Thread thread : threads) {
//            thread.start();
//        }

        intakeServo.setPosition(INTAKE_SERVO_POS);
    }

    @Override
    public void loop() {
        //Loop time
        long startTime = System.nanoTime();

        //Movement
        follower.update();

        if (gamepad1.startWasPressed()) {
            follower.setPose(poses.getPose(PoseEnums.TEST_START_POSE));
        }

        currentPose = follower.pose();

        if (gamepad1.touchpad) {
            follower.stop();
        }

        if (!(follower.following())) {
            follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x); // gamepad stick directions
        }

        double[] camAngles = camControl.execute();
        revNotifier.execute();

        //Intake
        if (gamepad2.right_trigger_pressed) {
            intakeMotor.setPower(gamepad2.right_trigger);
        } else if (gamepad2.left_trigger_pressed) {
            intakeMotor.setPower(-gamepad2.left_trigger);
        } else if (intakeMotor.getPower() != 0) {
            intakeMotor.setPower(0);
        }

//        if (gamepad2.right_bumper) {
//            upperIntakeMotor.setPower(1);
//        } else if (gamepad2.left_bumper) {
//            upperIntakeMotor.setPower(-1);
//        } else {
//            upperIntakeMotor.setPower(0);
//        }

        //Outtake
        if (gamepad1.y && gamepad2.dpad_up) {
            outtakeMotor.setVelocity(TELEOP_VELOCITY + VELOCITY_BOOST);
        } else if (gamepad1.y) {
            outtakeMotor.setVelocity(TELEOP_VELOCITY);
//        } else if (gamepad1.x) {
//            outtakeMotor.setVelocity(1500);
//        } else if (gamepad1.b) {
//            outtakeMotor.setVelocity(750);
        } else if (outtakeMotor.getVelocity() != 0) {
            outtakeMotor.setVelocity(0);
        }

        //Outtake launcher & upper intake
        if (gamepad1.right_trigger_pressed) {//was gamepad1.right_trigger
            outtakeLaunch.setPower(1);
            upperIntakeMotor.setPower(1);
        } else if (gamepad1.left_trigger_pressed){
            outtakeLaunch.setPower(-1);
            upperIntakeMotor.setPower(-1);
        } else if (outtakeLaunch.getPower() != 0) {
            outtakeLaunch.setPower(0);
            upperIntakeMotor.setPower(0);
        }

        //Read of colors and distance from each sensor
//        colors1 = colorSensor1.getNormalizedColors();
//        colors2 = colorSensor2.getNormalizedColors();
//        distance1 = colorSensor1.getDistance(CM);
//        distance2 = colorSensor2.getDistance(CM);

        //Outtake servo
//        if ((distance1 < 4 || distance2 < 3) && timer.milliseconds() >= timeAtServoMoveMs + 1000) { //Is there a ball there at all, and has it been long enough?
//            if ((colors1.blue > colors1.green && colors1.green > colors2.red) || //Checking if it's blue
//                    (colors2.blue > colors2.green && colors2.green > colors2.red)) {
//                launchServo.setPosition(OPEN_LAUNCH_POS);
//                light1.setPosition(0.611);
//                timeAtServoMoveMs = timer.milliseconds();
//            } else if ((colors1.red > colors1.green && colors1.green > colors1.blue) || //Checking if it's red
//                    (colors2.red > colors2.green && colors2.green > colors2.blue)) {
//                launchServo.setPosition(OPEN_LAUNCH_POS);
//                light1.setPosition(0.277);
//                timeAtServoMoveMs = timer.milliseconds();
//            } else { //Then it's yellow
//                launchServo.setPosition(CLOSED_LAUNCH_POS);
//                light1.setPosition(0.388);
//                timeAtServoMoveMs = timer.milliseconds();
//            }
//        }

        //Reset color if 1000 ms have passed
//        if (timer.milliseconds() >= timeAtServoMoveMs + 1000) {
//            light1.setPosition(0);
//        }

//        if (distance1 < 1.5 && distance2 < 2.5 && timer.milliseconds() >= timeAtServoMoveMs) {
//            launchServo.setPosition(OPEN_LAUNCH_POS);
//            timeAtServoMoveMs = timer.milliseconds() + 3000;
//        } else if (launchServo.getPosition() == OPEN_LAUNCH_POS && timer.milliseconds() >= timeAtServoMoveMs) {
//            launchServo.setPosition(CLOSED_LAUNCH_POS);
//        }

        if (gamepad2.y && timer.milliseconds() >= timeAtServoMoveMs) {
            if (launchServo.getPosition() == CLOSED_LAUNCH_POS) {
                launchServo.setPosition(OPEN_LAUNCH_POS);
            } else {
                launchServo.setPosition(CLOSED_LAUNCH_POS);
            }
            timeAtServoMoveMs = timer.milliseconds() + 200;
        }

//        if (launchServo.getPosition() == OPEN_LAUNCH_POS) {
//            light1.setPosition(0.611);
//        } else if (light1.getPosition() == 0.611) {
//            light1.setPosition(0.388);
//        }

        //Movement Solver
//        if (gamepad1.dpad_down && !follower.following()) {
//            currentPose = follower.pose();
//            if (currentPose.y() < 33) {
//                follower.follow(poses.buildLine(follower.pose(), PoseEnums.BLUE_SOUTH));
//            } else if (currentPose.y() > 95) {
//                follower.follow(poses.buildLine(follower.pose(), PoseEnums.BLUE_NORTH));
//            }
//        }

        if (gamepad2.a && timer.milliseconds() >= timeAtFlowerMoveMs) {
            timeAtFlowerMoveMs = timer.milliseconds() + 200;
            if (flowerServo1.getPosition() == FLOWER_SERVO_CLOSED) {
                flowerServo1.setPosition(FLOWER_SERVO_OPEN);
                flowerServo2.setPosition(FLOWER_SERVO_CLOSED);
            } else {
                flowerServo1.setPosition(FLOWER_SERVO_CLOSED);
                flowerServo2.setPosition(FLOWER_SERVO_OPEN);
            }
        }

        //Manual turret control
//        if (gamepad1.dpad_up) {
//            turretPos += 0.001;
//        } else if (gamepad1.dpad_down) {
//            turretPos -= 0.001;
//        }

//        if (launchServoDb) {
//            if (launchServoDbTimer < 0) {
//                launchServoDbTimer = LAUNCH_SERVO_DB_TIMER;
//                launchServoDb = false;
//            } else {
//                launchServoDbTimer--;
//            }
//        }

//        if ((gamepad1.y) && !launchServoDb) {
//            launchServoDb = true;
//            if (launchServo.getPosition() == OPEN_LAUNCH_POS) {
//                launchServo.setPosition(CLOSED_LAUNCH_POS);
//            } else {
//                launchServo.setPosition(OPEN_LAUNCH_POS);
//            }
//        }

//        colors1 = colorSensor1.getNormalizedColors();
//        colors2 = colorSensor2.getNormalizedColors();
//
//        distance1 = colorSensor1.getDistance(DistanceUnit.CM);
//        distance2 = colorSensor2.getDistance(DistanceUnit.CM);

        //Telemetry
        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));
        telemetry.addData("TIMER_MS", timer.milliseconds());
        telemetry.addData("TIME_AT_SERVO_MOVE", timeAtServoMoveMs);
        telemetry.addData("TIME_AT_FLOWER_MOVE", timeAtFlowerMoveMs);
        telemetry.addData("TURRET_POS", turretServo.getPosition());
        telemetry.addData("tX", camAngles[0]);
        telemetry.addData("tY", camAngles[1]);
//        telemetry.addData("RED_1", "%.3f", colors1.red);
//        telemetry.addData("GREEN_1", "%.3f", colors1.green);
//        telemetry.addData("BLUE_1", "%.3f", colors1.blue);
//        telemetry.addData("RED_2", "%.3f", colors2.red);
//        telemetry.addData("GREEN_2", "%.3f", colors2.green);
//        telemetry.addData("BLUE_2", "%.3f", colors2.blue);
//        telemetry.addData("DISTANCE_1", "%3.3f", distance1);
//        telemetry.addData("DISTANCE_2", "%3.3f", distance2);
        telemetry.addData("LOOP_TIME", (System.nanoTime() - startTime) / 1000000);
        telemetry.addData("FLYWHEEL_VEL", outtakeMotor.getVelocity());
        telemetry.addData("FLYWHEEL_POWER", outtakeMotor.getRawPower());
    }

    @Override
    public void stop() {
//        hasStopped.set(true);
//
//        for (Thread thread : threads) {
//            thread.interrupt();
//        }
    }
}