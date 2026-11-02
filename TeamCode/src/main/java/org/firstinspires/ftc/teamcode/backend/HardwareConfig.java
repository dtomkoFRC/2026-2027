package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor outtakeMotor;
    private final RevColorSensorV3 colorSensor1;
    private final RevColorSensorV3 colorSensor2;


    //Motor configurations
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;

    public HardwareConfig(DcMotor outtakeMotor, RevColorSensorV3 colorSensor1, RevColorSensorV3 colorSensor2) {
        this.outtakeMotor = outtakeMotor;
        this.colorSensor1 = colorSensor1;
        this.colorSensor2 = colorSensor2;
    }

    public void applyConfig() {
        outtakeMotor.setDirection(outtakeMotorDirection);
        colorSensor1.enableLed(true);
        colorSensor2.enableLed(true);
    }
}
