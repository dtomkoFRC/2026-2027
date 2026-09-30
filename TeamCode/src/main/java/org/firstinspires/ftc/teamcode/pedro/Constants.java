package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower (new PinpointLocalizer(h, localizerConfig),// Passes the localizer, drivetrain, and foresight algorithm
                             new Mecanum(h, drivetrainConfig),         // to the follower object
                             new Foresight(foresightConfig));

    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontLeftDrive");
        c.frontRightName.set("frontRightDrive");
        c.backLeftName.set("backLeftDrive");
        c.backRightName.set("backRightDrive");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
//        c.manualBrakeMode.set(false);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(3.918991989976778);
        c.yPodOffset.set(-4.249799533153143);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.17830162335678856);
                Controller secondaryTranslationalForward = Controller.proportional(0.06587768552321178);
                Controller primaryTranslationalLateral = Controller.proportional(0.22439942781687822);
                Controller secondaryTranslationalLateral = Controller.proportional(0.08290959251519417);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.011814603851306192));
                c.brake.set(Controller.proportionalFeedforward(0.010042413273610263));

                c.headingFeedback.set(Controller.proportional(3.1024785348019375));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.0467271424878544, 0.004518774817808697));

                c.linearBrakeCoefficients.set(Matrix.diag(0.05843949447021233, 0.05693944798027119));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013995842170664618, 0.0012602220653563452));

                c.maxAchievableForwardVelocity.set(84.26284192720443);
                c.maxAchievableStrafeVelocity.set(73.53357791873844);
                c.naturalForwardDeceleration.set(35.04373459944666);
                c.naturalStrafeDeceleration.set(51.70820598979742);
            }
    );
}