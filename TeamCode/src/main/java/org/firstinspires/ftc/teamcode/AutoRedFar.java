package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.AUTO_CLOSE_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_FIRE_AUTO;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_FAR_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_PARK;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_WEST_WALL;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.backend.CommonCommands;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class AutoRedFar extends OpMode {
    //Motors
    private DcMotor intakeMotor;
    private DcMotor upperIntakeMotor;
    private DcMotorEx outtakeMotor;
    private DcMotor outtakeLaunch;
    private Servo launchServo;
    private Servo turretServo;
    private Servo intakeServo;

    //Variables
    private Follower follower;
    private Poses poses;
    private CommonCommands commands;
    private HardwareConfig config;

    private Command autoRoutine() {
        return sequential(
                commands.lockOuttakeServos(false),
                commands.startOuttake(AUTO_CLOSE_VELOCITY),
                race(
                        commands.startFiring(TIME_TO_FIRE_AUTO),
                        waitMs(3000)
                ),
                commands.endFiring(),
                commands.endOuttake,
                follow(follower, poses.buildLine(RED_FAR_START, RED_PARK))
        );
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.update();
        poses = new Poses(follower);

        Scheduler.reset();
        follower.setPose(poses.getPose(RED_FAR_START));

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");
        outtakeLaunch = hardwareMap.get(DcMotor.class, "outtakeLaunch");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        turretServo = hardwareMap.get(Servo.class, "turretServo");
        intakeServo = hardwareMap.get(Servo.class, "intakeServo");

        config = new HardwareConfig(upperIntakeMotor, outtakeMotor, outtakeLaunch, turretServo);
        config.applyConfig();

        commands = new CommonCommands(intakeMotor, upperIntakeMotor, outtakeMotor, outtakeLaunch, launchServo, turretServo, intakeServo);
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }

    @Override
    public void stop() {
        OpModeStorage.setPose(follower.pose());
    }
}
