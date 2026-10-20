package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public final class HardwareConfig {

    //Motor variables
    private DcMotor intakeMotor;
    private DcMotor outtakeMotor;
    private CRServo leftFlowerServo;

    //Sensor variables
    private Limelight3A limelight;

    //Motor configurations
    private final DcMotorSimple.Direction intakeMotorDirection = FORWARD;
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;
    private final DcMotorSimple.Direction leftFlowerServoDirection = FORWARD;

    public HardwareConfig(DcMotor intakeMotor, DcMotor outtakeMotor, CRServo leftFlowerServo, Limelight3A limelight) {
        this.intakeMotor = intakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.leftFlowerServo = leftFlowerServo;
        this.limelight = limelight;
    }

    public void applyConfig() {
        intakeMotor.setDirection(intakeMotorDirection);
        outtakeMotor.setDirection(outtakeMotorDirection);
        leftFlowerServo.setDirection(leftFlowerServoDirection);
    }
}
