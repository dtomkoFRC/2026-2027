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
                Controller primaryTranslationalForward = Controller.proportional(0.4056561305090665);
                Controller secondaryTranslationalForward = Controller.proportional(0.14987910089166204);
                Controller primaryTranslationalLateral = Controller.proportional(0.6598859189177334);
                Controller secondaryTranslationalLateral = Controller.proportional(0.24381021456360708);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.012863462846606069));
                c.brake.set(Controller.proportionalFeedforward(0.010933943419615158));

                c.headingFeedback.set(Controller.proportional(7.88191564194975));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06217757037910293, 0.004461170741955459));

                c.linearBrakeCoefficients.set(Matrix.diag(0.1020048802891314, 0.07490575754894896));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0017351954324121375, 0.0016357726997762137));

                c.maxAchievableForwardVelocity.set(77.60614172822712);
                c.maxAchievableStrafeVelocity.set(59.15595045437584);
                c.naturalForwardDeceleration.set(22.08430897228805);
                c.naturalStrafeDeceleration.set(63.53324335761599);
            }
    );
}