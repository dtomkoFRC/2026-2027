package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name = "TestingOpMode", group = "OpMode")
public class TestingOpMode extends OpMode {
//    private MotorEx outtakeMotor;
    private Limelight3A limelight;
    private DcMotorEx outtakeMotor;

    @Override
    public void init() {
//        outtakeMotor = new MotorEx(hardwareMap, "outtakeMotor");
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");

//        outtakeMotor.setRunMode(MotorEx.RunMode.VelocityControl);
//        outtakeMotor.setInverted(true);
//        outtakeMotor.setVeloCoefficients(1.56, 0, 0);
//        outtakeMotor.setFeedforwardCoefficients(0.1, 1.56);

        limelight.pipelineSwitch(1);
        limelight.start();
    }

    @Override
    public void loop() {
        outtakeMotor.setPower(gamepad1.right_trigger);
//        outtakeMotor.setVelocity(1100);
//        outtakeMotor.setPower(gamepad1.right_trigger);

//        telemetry.addData("FIDUCIAL_RESULT", limelight.getLatestResult().getFiducialResults().contains());
//        telemetry.addData("POWER", outtakeMotor.getRawPower());
//        telemetry.addData("FLYWHEEL_VELOCITY", outtakeMotor.getVelocity());
        telemetry.addData("POWER", outtakeMotor.getPower());
        telemetry.addData("SPEED", outtakeMotor.getVelocity());
        telemetry.update();
    }
}
