package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.AUTO_CLOSE_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.AUTO_FAR_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_FIRE_AUTO;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_INTAKE_AUTO;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_REV_AUTO;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_FAR_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_FLOWER_BALL_RELEASE_POSITION;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_FLOWER_SAFE_SERVO_DISTANCE;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_OPPOSITE_SIDE_CONNECTION;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_PARK;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_SOUTH;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.backend.CommonCommands;
import org.firstinspires.ftc.teamcode.backend.HardwareConfig;
import org.firstinspires.ftc.teamcode.backend.OpModeStorage;
import org.firstinspires.ftc.teamcode.backend.Poses;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.atomic.AtomicInteger;

@Autonomous
public class AutoBlueFar extends OpMode {
    //Motors
    private DcMotor intakeMotor;
    private DcMotor upperIntakeMotor;
    private MotorEx outtakeMotor;
    private DcMotor outtakeLaunch;
    private Servo launchServo;
    private Servo turretServo;
    private Servo intakeServo;
    private Servo flowerServo1;
    private Servo flowerServo2;

    //Variables
    private Follower follower;
    private Poses poses;
    private CommonCommands commands;
    private HardwareConfig config;
    private AtomicInteger outtakeSpeed = new AtomicInteger(0);

    private Command autoRoutine() {
        return sequential(
                commands.lockServos(true),
                commands.startOuttake(AUTO_FAR_VELOCITY),
                waitMs(TIME_TO_REV_AUTO),
                commands.startFiring(),
                waitMs(TIME_TO_FIRE_AUTO),
                commands.endFiring(),
                commands.endOuttake,
                follow(follower, poses.buildLine(BLUE_FAR_START, BLUE_FLOWER_SAFE_SERVO_DISTANCE)),
                commands.lowerFlower(),
                follow(follower, poses.buildLine(BLUE_FLOWER_SAFE_SERVO_DISTANCE, BLUE_FLOWER_CLEAR)),
                waitMs(500),
                follow(follower, poses.buildLine(BLUE_FLOWER_CLEAR, BLUE_FLOWER_BALL_RELEASE_POSITION)),
                follow(follower, poses.buildLine(BLUE_FLOWER_BALL_RELEASE_POSITION, BLUE_FLOWER_CLEAR)),
                waitMs(500),
                follow(follower, poses.buildLine(BLUE_FLOWER_CLEAR, BLUE_FLOWER_BALL_RELEASE_POSITION)),
                follow(follower, poses.buildLine(BLUE_FLOWER_BALL_RELEASE_POSITION, BLUE_FLOWER_CLEAR)),
                commands.startIntake(),
                waitMs(TIME_TO_INTAKE_AUTO),
                commands.endIntake(),
                commands.startOuttake(AUTO_CLOSE_VELOCITY),
                follow(follower, poses.buildLine(BLUE_FLOWER_CLEAR, BLUE_FLOWER_SAFE_SERVO_DISTANCE)),
                commands.raiseFlower(),
                follow(follower, poses.buildCurve(BLUE_FLOWER_SAFE_SERVO_DISTANCE, BLUE_OPPOSITE_SIDE_CONNECTION, BLUE_SOUTH)),
                commands.startFiring(),
                waitMs(TIME_TO_FIRE_AUTO),
                commands.endFiring(),
                commands.endOuttake
        );
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.update();
        poses = new Poses(follower);

        Scheduler.reset();
        follower.setPose(poses.getPose(BLUE_FAR_START));

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = new MotorEx(hardwareMap, "outtakeMotor");
        outtakeLaunch = hardwareMap.get(DcMotor.class, "outtakeLaunch");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        turretServo = hardwareMap.get(Servo.class, "turretServo");
        intakeServo = hardwareMap.get(Servo.class, "intakeServo");
        flowerServo1 = hardwareMap.get(Servo.class, "flowerServo1");
        flowerServo2 = hardwareMap.get(Servo.class, "flowerServo2");

        config = new HardwareConfig(upperIntakeMotor, outtakeMotor, outtakeLaunch, turretServo);
        config.applyConfig();

        commands = new CommonCommands(intakeMotor, upperIntakeMotor, outtakeMotor, outtakeLaunch, launchServo, turretServo, intakeServo, flowerServo1, flowerServo2, outtakeSpeed);
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        outtakeMotor.setVelocity(outtakeSpeed.get());

        telemetry.addData("FLYWHEEL_VELOCITY", outtakeMotor.getVelocity());
        telemetry.addData("FLYWHEEL_POWER", outtakeMotor.getRawPower());
        telemetry.update();
    }

    @Override
    public void stop() {
        OpModeStorage.setPose(follower.pose());
    }
}
