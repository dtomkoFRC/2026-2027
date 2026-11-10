package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class CommonCommands {
    private DcMotor intakeMotor;
    private DcMotorEx outtakeMotor;

    public CommonCommands(DcMotor intakeMotor, DcMotorEx outtakeMotor) {
        this.intakeMotor = intakeMotor;
        this.outtakeMotor = outtakeMotor;
    }
    
    public Command startIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(1));

    public Command endIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(0));

    public Command startOuttake(double tps) {
        return Command.build()
                .setStart(() -> outtakeMotor.setVelocity(tps));
    }

    public Command endOuttake = Command.build()
            .setStart(() -> outtakeMotor.setVelocity(0));


}
