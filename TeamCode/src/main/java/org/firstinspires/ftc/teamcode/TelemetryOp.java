package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "TelemetryOp", group = "Linear OpMode")
public class TelemetryOp extends OpMode {

    //Motor declarations
    DcMotor frontLeftDrive;
    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontRightDrive;
    DcMotor intakeMotor;

    //Sensor declarations
    GoBildaPinpointDriver pinpoint;

    //Initialize threads
    Thread driveThread = new Thread(new DriveThread());
    Thread intakeThread = new Thread(new IntakeThread());

    private Follower follower;

    @Override
    public void init() {

        //Motor initializations
        frontLeftDrive = hardwareMap.get(DcMotor.class, "frontLeftDrive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeftDrive");
        backRightDrive = hardwareMap.get(DcMotor.class, "backRightDrive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRightDrive");
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");

        //Sensor initializations
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        //Motor configurations
        frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        pinpoint.setOffsets(0, 0);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);

        follower = Constants.create(hardwareMap);
    }

    @Override
    public void start() {
        driveThread.start();
        intakeThread.start();

        pinpoint.resetPosAndIMU();
    }

    @Override
    public void loop() {

        pinpoint.update();

        telemetry.addData("X_DEADWHEEL", pinpoint.getEncoderX());
        telemetry.addData("Y_DEADWHEEL", pinpoint.getEncoderY());
        telemetry.update();
    }

    @Override
    public void stop() {
        driveThread.interrupt();
        intakeThread.interrupt();
    }

    private class DriveThread implements Runnable {

        private double x;
        private double y;
        private double r;

        public DriveThread() {
            x = 0;
            y = 0;
            r = 0;
        }

        public void run() {

            while (true) {
                    x = gamepad1.left_stick_x;
                    y = gamepad1.left_stick_y;
                    r = gamepad1.right_stick_x;

                    //Slows turning
                    r *= .8;

                    //Slows drivetrain if controller 1 left bumper is being held
                    if (gamepad1.left_bumper) {
                        x *= .3;
                        y *= .3;
                        r *= .4;
                    }

                    frontLeftDrive.setPower(y - x - r);
                    frontRightDrive.setPower(y + x + r);
                    backLeftDrive.setPower(y + x - r);
                    backRightDrive.setPower(y - x + r);
            }
        }
    }

    public class IntakeThread implements Runnable {
        public IntakeThread() {}

        public void run() {
            while (true) {
                intakeMotor.setPower(gamepad1.right_trigger);
            }
        }
    }
}