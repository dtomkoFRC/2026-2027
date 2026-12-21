package org.firstinspires.ftc.teamcode.backend;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.CLOSED_LAUNCH_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.INTAKE_SERVO_POS;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_AUTO_START_FIRING;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.SERVO_RIGHT_FIRING;

import com.pedropathing.ivy.Command;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class CommonCommands {
    private DcMotor intakeMotor;
    private final DcMotor upperIntakeMotor;
    private MotorEx outtakeMotor;
    private final DcMotor outtakeLaunch;
    private Servo launchServo;
    private Servo turretServo;
    private Servo intakeServo;
    private Limelight3A limelight;
    private AtomicInteger outtakeSpeed;

    public CommonCommands(DcMotor intakeMotor, DcMotor upperIntakeMotor, MotorEx outtakeMotor, DcMotor outtakeLaunch, Servo launchServo, Servo turretServo, Servo intakeServo, AtomicInteger outtakeSpeed) {
        this.intakeMotor = intakeMotor;
        this.upperIntakeMotor = upperIntakeMotor;
        this.outtakeMotor = outtakeMotor;
        this.outtakeLaunch = outtakeLaunch;
        this.launchServo = launchServo;
        this.turretServo = turretServo;
        this.intakeServo = intakeServo;
        this.outtakeSpeed = outtakeSpeed;
    }
    
    public Command startIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(1))
            .setDone(() -> true);

    public Command endIntake = Command.build()
            .setStart(() -> intakeMotor.setPower(0))
            .setDone(() -> true);

    public Command startOuttake(int tps) {
        return Command.build()
                .setStart(() -> outtakeSpeed.set(tps))
                .setDone(() -> true);
    }

    public Command endOuttake = Command.build()
            .setStart(() -> outtakeMotor.setVelocity(0))
            .setDone(() -> true);

    public Command startFiring(double ms) {
        return Command.build()
                .setStart(() -> {
                    intakeMotor.setPower(1);
                    upperIntakeMotor.setPower(1);
                    outtakeLaunch.setPower(1);
//                    while (true) {
//                        if (outtakeMotor.getVelocity() >= 1300) {
//                            upperIntakeMotor.setPower(1);
//                            outtakeLaunch.setPower(1);
//                        } else {
//                            upperIntakeMotor.setPower(0);
//                            outtakeLaunch.setPower(0);
//                        }
//                    }
                })
                .setDone(() -> true);
    }

    public Command endFiring() {
        return Command.build()
                .setStart(() -> {
                    intakeMotor.setPower(0);
                    upperIntakeMotor.setPower(0);
                    outtakeLaunch.setPower(0);
                })
                .setDone(() -> true);
    }

    //Offset controls if the robot is firing straight on or not
    public Command lockOuttakeServos(boolean offset) {
        return Command.build()
                .setStart(() -> {
                    intakeServo.setPosition(INTAKE_SERVO_POS);
                    launchServo.setPosition(CLOSED_LAUNCH_POS);
                    if (!offset) {
                        turretServo.setPosition(SERVO_AUTO_START_FIRING);
                    } else {
                        turretServo.setPosition(SERVO_RIGHT_FIRING);
                    }
                })
                .setDone(() -> true);
    }

//    public Command checkForTag(AtomicBoolean seesTag) {
//        return Command.build()
//                .setStart(() -> {
//                    LLResult result = limelight.getLatestResult();
//                    if (result.getFiducialResults().)
//                })
//                .setDone(() -> true);
//    }
}
