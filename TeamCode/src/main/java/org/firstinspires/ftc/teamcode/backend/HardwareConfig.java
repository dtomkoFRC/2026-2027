package org.firstinspires.ftc.teamcode.backend;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public final class HardwareConfig {

    //Motor variables
    private final DcMotor outtakeMotor;

    //Motor configurations
    private final DcMotorSimple.Direction outtakeMotorDirection = REVERSE;

    public HardwareConfig(DcMotor outtakeMotor) {
        this.outtakeMotor = outtakeMotor;
    }

    public void applyConfig() {
        outtakeMotor.setDirection(outtakeMotorDirection);
    }
}
