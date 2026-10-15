package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public final class HardwareConfig {
    private final HardwareMap hardwareMap;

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

    public HardwareConfig(HardwareMap hardwareMap, DcMotor intakeMotor, DcMotor outtakeMotor, CRServo leftFlowerServo, Limelight3A limelight) {
        this.hardwareMap = hardwareMap;
        this.intakeMotor = intakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.leftFlowerServo = leftFlowerServo;
        this.limelight = limelight;
    }

    public void linkHardwareMap() {
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        leftFlowerServo = hardwareMap.get(CRServo.class, "leftFlowerServo");
//        limelight = hardwareMap.get(Limelight3A.class, "limelight");
    }

    public void applyConfig() {
        intakeMotor.setDirection(intakeMotorDirection);
        outtakeMotor.setDirection(outtakeMotorDirection);
        leftFlowerServo.setDirection(leftFlowerServoDirection);
    }
}
