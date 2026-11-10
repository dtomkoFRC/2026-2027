package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.CLOSED_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.LAUNCH_SERVO_DB_TIMER;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.OPEN_LAUNCH_POS;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.backend.AllianceColor;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.PoseEnums;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.backend.Threads;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.atomic.AtomicReference;

@TeleOp(name = "TelemetryOpBlue", group = "OpMode")
public class TelemetryOpBlue extends OpMode {

    //Motor declarations
    DcMotor intakeMotor;
    DcMotor upperIntakeMotor;
    DcMotorEx outtakeMotor;
    Servo launchServo;

    //Sensor declarations
    Limelight3A limelight;
    RevColorSensorV3 colorSensor1;
    RevColorSensorV3 colorSensor2;

    //Light declarations
    Servo light1;

    //Variable declarations
    private Follower follower;
    @SuppressWarnings("FieldCanBeLocal")
    private Pose currentPose;
    private Poses poses;
    private boolean launchServoDb = false;
    private int launchServoDbTimer = LAUNCH_SERVO_DB_TIMER;
    NormalizedRGBA colors1;
    NormalizedRGBA colors2;
    double distance1;
    double distance2;
    private final Thread[] threads = new Thread[5];
    private final ElapsedTime timer = new ElapsedTime();

    //Atomic variables
    private final AtomicReference<Boolean> hasStopped = new AtomicReference<>();

    @Override
    public void init() {
        hasStopped.set(false);

        Threads.setVariables(hasStopped);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        colorSensor1 = hardwareMap.get(RevColorSensorV3.class, "colorSensor1");
        colorSensor2 = hardwareMap.get(RevColorSensorV3.class, "colorSensor2");
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        light1 = hardwareMap.get(Servo.class, "light1");

        HardwareConfig hardwareConfig = new HardwareConfig(upperIntakeMotor, outtakeMotor, colorSensor1, colorSensor2);
        hardwareConfig.applyConfig();

        follower = Constants.create(hardwareMap);

        poses = new Poses(follower);

        Threads.setGamepads(gamepad1, gamepad2);

        limelight.pipelineSwitch(0);
        limelight.start();

        //Initialize threads
        threads[0] = new Thread(new Threads.IntakeThread(intakeMotor, upperIntakeMotor));
        threads[1] = new Thread(new Threads.OuttakeThread(outtakeMotor));
        threads[2] = new Thread(new Threads.LaunchServoThread(colorSensor1, colorSensor2, launchServo, light1));
        threads[3] = new Thread(new Threads.PositionSolvingThread(follower, AllianceColor.BLUE, poses));
        threads[4] = new Thread(new Threads.GamepadLightingThread(timer));
    }

    @Override
    public void start() {
        timer.reset();
        follower.setPose(OpModeStorage.getPose());

        for (Thread thread : threads) {
            thread.start();
        }
    }

    @Override
    public void loop() {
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

        follower.update();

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

        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));
//        telemetry.addData("RED_1", "%.3f", colors1.red);
//        telemetry.addData("GREEN_1", "%.3f", colors1.green);
//        telemetry.addData("BLUE_1", "%.3f", colors1.blue);
//        telemetry.addData("RED_2", "%.3f", colors2.red);
//        telemetry.addData("GREEN_2", "%.3f", colors2.green);
//        telemetry.addData("BLUE_2", "%.3f", colors2.blue);
//        telemetry.addData("DISTANCE_1", "%3.3f", distance1);
//        telemetry.addData("DISTANCE_2", "%3.3f", distance2);
        telemetry.addData("FlywheelVelocity", outtakeMotor.getVelocity(AngleUnit.DEGREES) / 360 * 28);
    }

    @Override
    public void stop() {
        hasStopped.set(true);

        for (Thread thread : threads) {
            thread.interrupt();
        }
    }
}