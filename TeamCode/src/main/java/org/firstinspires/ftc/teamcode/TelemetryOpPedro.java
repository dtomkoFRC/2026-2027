package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "TelemetryOpPedro", group = "OpMode")
public class TelemetryOpPedro extends OpMode {

    //Motor declarations
    DcMotor intakeMotor;
    DcMotor outtakeMotor;
    CRServo leftFlowerServo;

    //Variable declarations
    private Follower follower;
    private Pose currentPose;

    //Constant declarations
    private final Pose testPose = new Pose(144, 0, Math.toRadians(90));

    //Thread declarations
    private Thread intakeThread;
    private Thread outtakeThread;

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class,"intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        leftFlowerServo = hardwareMap.get(CRServo.class, "leftFlowerServo");
        follower = Constants.create(hardwareMap);

        //Initialize threads
        intakeThread = new Thread(new Threads.IntakeThread(intakeMotor, leftFlowerServo, gamepad1));
        outtakeThread = new Thread(new Threads.OuttakeThread(outtakeMotor, gamepad1));
    }

    @Override
    public void start() {
        follower.setPose(testPose);

        intakeThread.start();
        outtakeThread.start();
    }

    @Override
    public void loop() {
        if (gamepad1.startWasPressed()) {
            follower.setPose(testPose);
        }

        ManualDrive.driveOrHold(follower, -gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x); // gamepad stick directions
        follower.update();

        currentPose = follower.pose();

        telemetry.addData("X", currentPose.x());
        telemetry.addData("Y", currentPose.y());
        telemetry.addData("HEADING", Math.toDegrees(currentPose.heading()));

    }


}
