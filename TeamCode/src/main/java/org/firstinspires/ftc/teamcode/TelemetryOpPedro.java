package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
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

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class,"intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void loop() {
        follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x); // gamepad stick directions
        follower.update();

        intakeMotor.setPower(gamepad1.left_trigger);
        outtakeMotor.setPower(-gamepad1.right_trigger); // Andrew set this to negative to spin correct direction during testing
    }
}
