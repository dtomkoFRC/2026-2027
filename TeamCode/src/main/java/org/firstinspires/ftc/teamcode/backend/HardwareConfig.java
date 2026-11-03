package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor upperIntakeMotor;
    private final DcMotor outtakeMotor;
    private final RevColorSensorV3 colorSensor1;
    private final RevColorSensorV3 colorSensor2;


    //Motor configurations
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;
    private final DcMotorSimple.Direction upperIntakeMotorDirection = REVERSE;

    //Light configurations
    final boolean colorSensor1Led = true;
    final boolean colorSensor2Led = true;

    public HardwareConfig(DcMotor upperIntakeMotor, DcMotor outtakeMotor, RevColorSensorV3 colorSensor1, RevColorSensorV3 colorSensor2) {
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.colorSensor1 = colorSensor1;
        this.colorSensor2 = colorSensor2;
    }

    public void applyConfig() {
        upperIntakeMotor.setDirection(upperIntakeMotorDirection);
        outtakeMotor.setDirection(outtakeMotorDirection);
        colorSensor1.enableLed(colorSensor1Led);
        colorSensor2.enableLed(colorSensor2Led);
    }
}
