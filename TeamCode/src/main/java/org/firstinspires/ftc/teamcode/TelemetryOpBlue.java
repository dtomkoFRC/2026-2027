package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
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

    //Variable declarations
    private Follower follower;
    private Pose currentPose;
    private TeleOpPoses poses;

    Thread[] threads = new Thread[3];

    //Atomic variables
    private final AtomicReference<Boolean> hasStopped = new AtomicReference<>();

    @Override
    public void init() {
        hasStopped.set(false);
        Threads.setVariables(hasStopped);
        intakeMotor = hardwareMap.get(DcMotor.class,"intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        leftFlowerServo = hardwareMap.get(CRServo.class, "leftFlowerServo");

        HardwareConfig hardwareConfig = new HardwareConfig(intakeMotor, outtakeMotor, leftFlowerServo);
        hardwareConfig.applyConfig();

        follower = Constants.create(hardwareMap);

        poses = new TeleOpPoses();

        Threads.setGamepads(gamepad1, gamepad2);

        //Initialize threads
        threads[0] = new Thread(new Threads.IntakeThread(intakeMotor, leftFlowerServo));
        threads[1] = new Thread(new Threads.OuttakeThread(outtakeMotor));
    }

    @Override
    public void start() {
        follower.setPose(poses.getPose(TeleOpPoses.TEST_START_POSE));

        for (int x = 1; x < threads.length; x++) {
            threads[x].start();
        }
    }

    @Override
    public void loop() {
        if (gamepad1.startWasPressed()) {
            follower.setPose(poses.getPose(TeleOpPoses.TEST_START_POSE));
        }

        currentPose = follower.pose();

        if (gamepad1.touchpad) {
            follower.stop();
        }

        if (gamepad1.dpad_right && currentPose.y() < 33 ) {
            follower.follow(toRightHive());
        }

        if (!(follower.following())) {
            follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x); // gamepad stick directions
        }

        follower.update();

        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));
    }

    @Override
    public void stop() {
        hasStopped.set(true);
        for (int x = 1; x < threads.length; x++) {
            threads[x].interrupt();
        }
    }

    private Path toRightHive() {
        return line(currentPose, poses.getPose(TeleOpPoses.BLUE_SOUTH)).linear(currentPose, poses.getPose(TeleOpPoses.BLUE_SOUTH));
    }
}