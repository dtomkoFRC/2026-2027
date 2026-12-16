package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor upperIntakeMotor;
    private final DcMotorEx outtakeMotor;
    private final DcMotor outtakeLaunch;
    private final Servo turretServo;
    private final RevColorSensorV3 colorSensor1;
    private final RevColorSensorV3 colorSensor2;

    //Motor configurations
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;
    private final DcMotor.RunMode outtakeMotorRunMode = RUN_USING_ENCODER;
    private final DcMotorSimple.Direction upperIntakeMotorDirection = REVERSE;
    private final DcMotorSimple.Direction outtakeLaunchDirection = REVERSE;
    private final Servo.Direction turretServoDirection = Servo.Direction.FORWARD;

    //Light configurations
    final boolean colorSensor1Led = true;
    final boolean colorSensor2Led = true;

    //PIDF configuration
    private final PIDFCoefficients pidfOuttake = new PIDFCoefficients();
    private final double[] pidfOuttakeArray = {1.560, 0.156, 0, 15.603};

    //TeleOp constructor that uses color sensors
    public HardwareConfig(DcMotor upperIntakeMotor, DcMotorEx outtakeMotor, DcMotor outtakeLaunch, Servo turretServo, RevColorSensorV3 colorSensor1, RevColorSensorV3 colorSensor2) {
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
        this.turretServo = turretServo;
        this.colorSensor1 = colorSensor1;
        this.colorSensor2 = colorSensor2;
    }

    //Auto constructor that doesn't use color sensors
    public HardwareConfig(DcMotor upperIntakeMotor, DcMotorEx outtakeMotor, DcMotor outtakeLaunch, Servo turretServo) {
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
        this.turretServo = turretServo;
        this.colorSensor1 = null;
        this.colorSensor2 = null;
    }

    public void applyConfig() {
        upperIntakeMotor.setDirection(upperIntakeMotorDirection);
        outtakeMotor.setDirection(outtakeMotorDirection);
        outtakeMotor.setMode(outtakeMotorRunMode);
        pidfOuttake.p = pidfOuttakeArray[0];
        pidfOuttake.i = pidfOuttakeArray[1];
        pidfOuttake.d = pidfOuttakeArray[2];
        pidfOuttake.f = pidfOuttakeArray[3];
        outtakeMotor.setPIDFCoefficients(RUN_USING_ENCODER, pidfOuttake);
        outtakeLaunch.setDirection(outtakeLaunchDirection);
        turretServo.setDirection(turretServoDirection);
        if (colorSensor1 != null && colorSensor2 != null) {
            colorSensor1.enableLed(colorSensor1Led);
            colorSensor2.enableLed(colorSensor2Led);
        }
    }
}
