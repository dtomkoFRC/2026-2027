package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;

public class CommonCommands {
    private DcMotor intakeMotor;
    private DcMotor outtakeMotor;

    public CommonCommands(DcMotor intakeMotor, DcMotor outtakeMotor) {
        this.intakeMotor = intakeMotor;
        this.outtakeMotor = outtakeMotor;
    }
    
    public Command startIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(1));

    public Command endIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(0));

    public Command startOuttake = Command.build()
            .setStart(() -> outtakeMotor.setPower(0.6));

    public Command endOuttake = Command.build()
            .setStart(() -> outtakeMotor.setPower(0));


}
