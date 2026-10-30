package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.CLOSED_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.LAUNCH_SERVO_DB_TIMER;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.OPEN_LAUNCH_POS;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.backend.AllianceColor;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.PoseEnums;
import org.firstinspires.ftc.teamcode.backend.TeleOpPoses;
import org.firstinspires.ftc.teamcode.backend.Threads;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.atomic.AtomicReference;

@TeleOp(name = "TelemetryOpBlue", group = "OpMode")
public class TelemetryOpBlue extends OpMode {

    //Motor declarations
    DcMotor intakeMotor;
    DcMotor outtakeMotor;
    Servo launchServo;
    CRServo intakeServo;

    //Sensor declarations
    Limelight3A limelight;
    NormalizedColorSensor colorSensor1;

    //Variable declarations
    private Follower follower;
    @SuppressWarnings("FieldCanBeLocal")
    private Pose currentPose;
    private TeleOpPoses poses;
    private boolean launchServoDb = false;
    private int launchServoDbTimer = LAUNCH_SERVO_DB_TIMER;
    @SuppressWarnings("FieldCanBeLocal")
    private NormalizedRGBA colors;
    private final Thread[] threads = new Thread[5];
    private final ElapsedTime timer = new ElapsedTime();

    //Atomic variables
    private final AtomicReference<Boolean> hasStopped = new AtomicReference<>();

    @Override
    public void init() {
        hasStopped.set(false);

        Threads.setVariables(hasStopped);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        intakeServo = hardwareMap.get(CRServo.class, "intakeServo");
        colorSensor1 = hardwareMap.get(NormalizedColorSensor.class, "colorSensor1");

        HardwareConfig hardwareConfig = new HardwareConfig(outtakeMotor);
        hardwareConfig.applyConfig();

        follower = Constants.create(hardwareMap);

        poses = new TeleOpPoses();

        Threads.setGamepads(gamepad1, gamepad2);

//        limelight.pipelineSwitch(0);
//        limelight.start();

        //Initialize threads
        threads[0] = new Thread(new Threads.IntakeThread(intakeMotor, intakeServo));
        threads[1] = new Thread(new Threads.OuttakeThread(outtakeMotor));
        threads[2] = new Thread(new Threads.LaunchServoThread(colorSensor1, launchServo));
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

        if (launchServoDb) {
            if (launchServoDbTimer < 0) {
                launchServoDbTimer = LAUNCH_SERVO_DB_TIMER;
                launchServoDb = false;
            } else {
                launchServoDbTimer--;
            }
        }

        if ((gamepad1.y) && !launchServoDb) {
            launchServoDb = true;
            if (launchServo.getPosition() == OPEN_LAUNCH_POS) {
                launchServo.setPosition(CLOSED_LAUNCH_POS);
            } else {
                launchServo.setPosition(OPEN_LAUNCH_POS);
            }
        }

        colors = colorSensor1.getNormalizedColors();

        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));
        telemetry.addData("RGB_1", colors.red * 1000 + ", " + colors.green * 1000 + ", " + colors.blue * 1000);
    }

    @Override
    public void stop() {
        hasStopped.set(true);

        for (Thread thread : threads) {
            thread.interrupt();
        }
    }
}