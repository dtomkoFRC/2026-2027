package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.PoseEnums;
import org.firstinspires.ftc.teamcode.backend.TeleOpPoses;
import org.firstinspires.ftc.teamcode.backend.TeleOpPoses.*;
import org.firstinspires.ftc.teamcode.backend.Threads;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.atomic.AtomicReference;

@TeleOp(name = "TelemetryOpBlue", group = "OpMode")
public class TelemetryOpBlue extends OpMode {

    //Motor declarations
    DcMotor intakeMotor;
    DcMotor outtakeMotor;
    CRServo leftFlowerServo;
    Servo leftLaunchServo;
    Servo rightLaunchServo;

    //Sensor declarations
    Limelight3A limelight;
    ColorSensor colorSensor1;

    //Variable declarations
    private Follower follower;
    @SuppressWarnings("FieldCanBeLocal")
    private Pose currentPose;
    private TeleOpPoses poses;

    private double leftServoPos = 0;
    private double rightServoPos = 0;

    Thread[] threads = new Thread[2];

    //Atomic variables
    private final AtomicReference<Boolean> hasStopped = new AtomicReference<>();

    @Override
    public void init() {
        hasStopped.set(false);

        Threads.setVariables(hasStopped);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        leftFlowerServo = hardwareMap.get(CRServo.class, "leftFlowerServo");
        leftLaunchServo = hardwareMap.get(Servo.class, "leftLaunchServo");
        rightLaunchServo = hardwareMap.get(Servo.class, "rightLaunchServo");
        colorSensor1 = hardwareMap.get(ColorSensor.class, "colorSensor1");

        HardwareConfig hardwareConfig = new HardwareConfig(intakeMotor, outtakeMotor, leftFlowerServo);
        hardwareConfig.applyConfig();

        follower = Constants.create(hardwareMap);

        poses = new TeleOpPoses();

        Threads.setGamepads(gamepad1, gamepad2);

//        limelight.pipelineSwitch(0);
//        limelight.start();

        //Initialize threads
        threads[0] = new Thread(new Threads.IntakeThread(intakeMotor, leftFlowerServo));
        threads[1] = new Thread(new Threads.OuttakeThread(outtakeMotor));
//        threads[2] = new Thread(new Threads.PositionSolvingThread(follower, AllianceColor.BLUE, poses));
    }

    @Override
    public void start() {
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
        if (gamepad1.dpad_right) {
            leftServoPos += .01;
        }
        if (gamepad1.dpad_left) {
            leftServoPos -= .01;
        }
        if (gamepad1.dpad_up) {
            rightServoPos += .01;
        }
        if (gamepad1.dpad_down) {
            rightServoPos -= .01;
        }

        leftLaunchServo.setPosition(leftServoPos);
        rightLaunchServo.setPosition(rightServoPos);

        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));
        telemetry.addData("LEFT_SERVO_POS", leftServoPos);
        telemetry.addData("RIGHT_SERVO_POS", rightServoPos);

    }

    @Override
    public void stop() {
        hasStopped.set(true);

        for (Thread thread : threads) {
            thread.interrupt();
        }
    }
}