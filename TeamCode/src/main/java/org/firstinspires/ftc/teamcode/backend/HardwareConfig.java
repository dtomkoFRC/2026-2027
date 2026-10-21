package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor outtakeMotor;
    private final Servo leftLaunchServo;

    //Motor configurations
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;
    private final Servo.Direction leftLaunchServoDirection = Servo.Direction.REVERSE;
    public HardwareConfig(DcMotor outtakeMotor, Servo leftLaunchServo) {
        this.outtakeMotor = outtakeMotor;
        this.leftLaunchServo = leftLaunchServo;
    }

    public void applyConfig() {
        outtakeMotor.setDirection(outtakeMotorDirection);
        leftLaunchServo.setDirection(leftLaunchServoDirection);
    }
}
