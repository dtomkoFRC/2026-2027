package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "TelemetryOp", group = "Linear OpMode")
public class TelemetryOp extends LinearOpMode {

    //Motor declarations
    DcMotor frontLeftDrive;
    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontRightDrive;
    DcMotor intakeMotor;

    //Sensor declarations
    GoBildaPinpointDriver pinpoint;

    @Override
    public void runOpMode() {

        //Motor initializations
        frontLeftDrive = hardwareMap.get(DcMotor.class, "frontLeftDrive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeftDrive");
        backRightDrive = hardwareMap.get(DcMotor.class, "backRightDrive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRightDrive");
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");

        //Sensor initializations
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        //Motor configurations
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        //Initialize threads
        Thread driveThread = new Thread(new DriveThread());
        Thread intakeThread = new Thread(new IntakeThread());

        pinpoint.setOffsets(0, 0);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);

        waitForStart();
        driveThread.start();
        intakeThread.start();

        pinpoint.resetPosAndIMU();

        while (opModeIsActive()) {

            pinpoint.update();

            telemetry.addData("X_DEADWHEEL", pinpoint.getEncoderX());
            telemetry.addData("Y_DEADWHEEL", pinpoint.getEncoderY());
            telemetry.update();
        }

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

            while (!isStopRequested()) {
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
            while (!isStopRequested()) {
                intakeMotor.setPower(gamepad1.right_trigger);
            }
        }
    }
}