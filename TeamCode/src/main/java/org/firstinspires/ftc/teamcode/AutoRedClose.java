package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.AUTO_CLOSE_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_FIRE_AUTO;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_PARK;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_SOUTH_CLOSE;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_WEST_WALL;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.backend.CommonCommands;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.atomic.AtomicInteger;

@Autonomous
public class AutoRedClose extends OpMode {
    //Motors
    private DcMotor intakeMotor;
    private DcMotor upperIntakeMotor;
    private MotorEx outtakeMotor;
    private DcMotor outtakeLaunch;
    private Servo launchServo;
    private Servo turretServo;
    private Servo intakeServo;

    //Variables
    private Follower follower;
    private Poses poses;
    private CommonCommands commands;
    private HardwareConfig config;
    private AtomicInteger outtakeSpeed = new AtomicInteger(0);

    private Command autoRoutine() {
        return sequential(
                commands.lockOuttakeServos(false),
                commands.startOuttake(AUTO_CLOSE_VELOCITY),
                waitMs(5000),
                commands.startFiring(TIME_TO_FIRE_AUTO),
                waitMs(TIME_TO_FIRE_AUTO),
                commands.endFiring(),
                commands.endOuttake,
                follow(follower, poses.buildLine(RED_CLOSE_START, RED_SOUTH_CLOSE)),
                follow(follower, poses.buildLine(RED_SOUTH_CLOSE, RED_WEST_WALL)),
                follow(follower, poses.buildLine(RED_WEST_WALL, RED_PARK))
        );
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.update();
        poses = new Poses(follower);

        Scheduler.reset();
        follower.setPose(poses.getPose(RED_CLOSE_START));

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = new MotorEx(hardwareMap, "outtakeMotor");
        outtakeLaunch = hardwareMap.get(DcMotor.class, "outtakeLaunch");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        turretServo = hardwareMap.get(Servo.class, "turretServo");
        intakeServo = hardwareMap.get(Servo.class, "intakeServo");

        config = new HardwareConfig(upperIntakeMotor, outtakeMotor, outtakeLaunch, turretServo);
        config.applyConfig();

        commands = new CommonCommands(intakeMotor, upperIntakeMotor, outtakeMotor, outtakeLaunch, launchServo, turretServo, intakeServo, outtakeSpeed);
    }

    @Override
    public void start() {
        schedule(sequential(
                commands.lockOuttakeServos(false),
                commands.startOuttake(AUTO_CLOSE_VELOCITY),
                waitMs(5000),
                commands.startFiring(TIME_TO_FIRE_AUTO),
                waitMs(TIME_TO_FIRE_AUTO),
                commands.endFiring(),
                commands.endOuttake,
                follow(follower, poses.buildLine(RED_CLOSE_START, RED_SOUTH_CLOSE)),
                follow(follower, poses.buildLine(RED_SOUTH_CLOSE, RED_WEST_WALL)),
                follow(follower, poses.buildLine(RED_WEST_WALL, RED_PARK))
        ));
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        outtakeMotor.setVelocity(outtakeSpeed.get());

        telemetry.addData("FLYWHEEL_VEL", outtakeMotor.getVelocity());
        telemetry.addData("FLYWHEEL_POWER", outtakeMotor.getRawPower());
        telemetry.update();
    }

    @Override
    public void stop() {
        OpModeStorage.setPose(follower.pose());
    }
}
