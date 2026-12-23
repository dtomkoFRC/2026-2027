package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor upperIntakeMotor;
    private final MotorEx outtakeMotor;
    private final DcMotor outtakeLaunch;
    private final Servo turretServo;
    private final RevColorSensorV3 colorSensor1;
    private final RevColorSensorV3 colorSensor2;

    //Motor configurations
    private final boolean outtakeMotorReversed = true;
    private final MotorEx.RunMode outtakeMotorRunMode = MotorEx.RunMode.VelocityControl;
    private final DcMotorSimple.Direction upperIntakeMotorDirection = REVERSE;
    private final DcMotorSimple.Direction outtakeLaunchDirection = REVERSE;
    private final Servo.Direction turretServoDirection = Servo.Direction.FORWARD;

    //Light configurations
    final boolean colorSensor1Led = true;
    final boolean colorSensor2Led = true;

    //PIDF configuration
    private final double[] pidOuttakeArray = {1.96, 0, 0};
    private final double [] svOuttakeArray = {0.1, 1.638};

    //TeleOp constructor that uses color sensors
    public HardwareConfig(DcMotor upperIntakeMotor, MotorEx outtakeMotor, DcMotor outtakeLaunch, Servo turretServo, RevColorSensorV3 colorSensor1, RevColorSensorV3 colorSensor2) {
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
        this.turretServo = turretServo;
        this.colorSensor1 = colorSensor1;
        this.colorSensor2 = colorSensor2;
    }

    //Auto constructor that doesn't use color sensors
    public HardwareConfig(DcMotor upperIntakeMotor, MotorEx outtakeMotor, DcMotor outtakeLaunch, Servo turretServo) {
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
        this.turretServo = turretServo;
        this.colorSensor1 = null;
        this.colorSensor2 = null;
    }

    public void applyConfig() {
        upperIntakeMotor.setDirection(upperIntakeMotorDirection);
        outtakeMotor.setInverted(outtakeMotorReversed);
        outtakeMotor.setRunMode(outtakeMotorRunMode);
        outtakeMotor.setVeloCoefficients(pidOuttakeArray[0], pidOuttakeArray[1], pidOuttakeArray[2]);
        outtakeMotor.setFeedforwardCoefficients(svOuttakeArray[0], svOuttakeArray[1]);
        outtakeLaunch.setDirection(outtakeLaunchDirection);
        turretServo.setDirection(turretServoDirection);
        if (colorSensor1 != null && colorSensor2 != null) {
            colorSensor1.enableLed(colorSensor1Led);
            colorSensor2.enableLed(colorSensor2Led);
        }
    }
}
