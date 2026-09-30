package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "telemetryOpPedro", group = "OpMode")
public class TelemetryOpPedro extends OpMode {

    //Motor declarations
    DcMotor intakeMotor;
    DcMotor outtakeMotor;

    //Variable declarations
    private Follower follower;

    //Thread declarations
    private Thread intakeThread;
    private Thread outtakeThread;

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class,"intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        follower = Constants.create(hardwareMap);

        //Initialize threads
        intakeThread = new Thread(new Threads.IntakeThread(intakeMotor, gamepad1));
        outtakeThread = new Thread(new Threads.OuttakeThread(outtakeMotor, gamepad1));
    }

    @Override
    public void start() {
        intakeThread.start();
        outtakeThread.start();
    }

    @Override
    public void loop() {
        ManualDrive.driveOrHold(follower, -gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x); // gamepad stick directions
        follower.update();


    }


}
