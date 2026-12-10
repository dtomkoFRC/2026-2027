package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "TestingOpMode", group = "OpMode")
public class TestingOpMode extends OpMode {
    private DcMotorEx outtakeMotor;
    Limelight3A limelight;

    @Override
    public void init() {
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        outtakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        limelight.pipelineSwitch(1);
        limelight.start();
    }

    @Override
    public void loop() {
        outtakeMotor.setPower(gamepad1.right_trigger);

//        telemetry.addData("FIDUCIAL_RESULT", limelight.getLatestResult().getFiducialResults().contains());
        telemetry.addData("FLYWHEEL_VELOCITY", outtakeMotor.getVelocity());
        telemetry.update();
    }
}
