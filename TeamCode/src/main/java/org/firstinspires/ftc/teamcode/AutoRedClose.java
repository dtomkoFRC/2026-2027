package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.AUTO_CLOSE_VELOCITY;
import static org.firstinspires.ftc.teamcode.backend.OpModeConstants.TIME_TO_FIRE_AUTO;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.BLUE_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_CLOSE_START;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_FLOWER_CLEAR;
import static org.firstinspires.ftc.teamcode.backend.PoseEnums.RED_SOUTH_CLOSE;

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
public class AutoRedClose extends OpMode {
    //Motors
    private DcMotor intakeMotor;
    private DcMotor upperIntakeMotor;
    private DcMotorEx outtakeMotor;
    private DcMotor outtakeLaunch;
    private Servo turretServo;

    //Variables
    private Follower follower;
    private Poses poses;
    private CommonCommands commands;
    private HardwareConfig config;

    private Command autoRoutine() {
        return sequential(
                commands.startOuttake(AUTO_CLOSE_VELOCITY),
                commands.fireOuttake(TIME_TO_FIRE_AUTO),
                commands.endOuttake,
                follow(follower, poses.buildLine(RED_SOUTH_CLOSE)),
                follow(follower, poses.buildLine(RED_FLOWER_CLEAR))
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(poses.getPose(RED_CLOSE_START));
        follower.update();

        poses = new Poses(follower);

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(poses.getPose(BLUE_CLOSE_START));
        follower.update();

        poses = new Poses(follower);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        upperIntakeMotor = hardwareMap.get(DcMotor.class, "upperIntakeMotor");
        outtakeMotor = hardwareMap.get(DcMotorEx.class, "outtakeMotor");
        outtakeLaunch = hardwareMap.get(DcMotor.class, "outtakeLaunch");
        turretServo = hardwareMap.get(Servo.class, "turretServo");

        config = new HardwareConfig(upperIntakeMotor, outtakeMotor, outtakeLaunch, turretServo);
        config.applyConfig();

        commands = new CommonCommands(intakeMotor, upperIntakeMotor, outtakeMotor, outtakeLaunch);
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
