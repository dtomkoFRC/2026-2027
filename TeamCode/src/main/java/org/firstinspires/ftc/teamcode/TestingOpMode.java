package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "TestingOpMode", group = "OpMode")
public class TestingOpMode extends OpMode {
    private DcMotorEx outtakeMotor;

    @Override
    public void init() {
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");

        outtakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    @Override
    public void loop() {
        outtakeMotor.setPower(gamepad1.right_trigger);

        telemetry.addData("FLYWHEEL_VELOCITY", outtakeMotor.getVelocity());
        telemetry.update();
    }
}
