package org.firstinspires.ftc.teamcode.backend;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

public class CommonCommands {
    private DcMotor intakeMotor;
    private final DcMotor upperIntakeMotor;
    private DcMotorEx outtakeMotor;
    private final DcMotor outtakeLaunch;

    public CommonCommands(DcMotor intakeMotor, DcMotor upperIntakeMotor, DcMotorEx outtakeMotor, DcMotor outtakeLaunch) {
        this.intakeMotor = intakeMotor;
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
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

    public Command fireOuttake(double ms) {
        ElapsedTime timer = new ElapsedTime();
        return Command.build()
                .setStart(() -> {
                    intakeMotor.setPower(1);
                    upperIntakeMotor.setPower(1);
                    outtakeLaunch.setPower(1);
                    timer.reset();
                })
                .setDone(() -> timer.milliseconds() >= ms)
                .setEnd(endCondition -> {
                    intakeMotor.setPower(0);
                    upperIntakeMotor.setPower(0);
                    outtakeLaunch.setPower(0);
                });
    }
}
