package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.ThreeWheelConfig;
import com.pedropathing.revhub.localizers.ThreeWheelIMUConfig;
import com.pedropathing.revhub.localizers.ThreeWheelIMULocalizer;
import com.pedropathing.revhub.localizers.ThreeWheelLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("lf");
                c.frontRightName.set("rf");
                c.backLeftName.set("lr");
                c.backRightName.set("rr");
                c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);

                c.manualBrakeMode.set(true);
            });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        //c.leftEncoderName.set("lf");
        //c.rightEncoderName.set("rr");
        //c.strafeEncoderName.set("lr");

        //c.leftPodY.set(2.5);
        //c.rightPodY.set(-2.5);
        //c.strafePodX.set(-0.25);
        //c.forwardTicksToInches.set(0.001996506);
        //c.strafeTicksToInches.set(0.002002252);
        //c.turnTicksToRadians.set(0.001999379);
        //c.leftEncoderDirection.set(Encoder.REVERSE);
        //c.rightEncoderDirection.set(Encoder.FORWARD);
        //c.strafeEncoderDirection.set(Encoder.FORWARD);

    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3004708230696401);
                Controller secondaryTranslationalForward = Controller.proportional(0.1110159403959724);
                Controller primaryTranslationalLateral = Controller.proportional(2.682693998435998);
                Controller secondaryTranslationalLateral = Controller.proportional(0.9911837495182602);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017377498968825657));
                c.brake.set(Controller.proportionalFeedforward(0.014770874123501808));

                c.headingFeedback.set(Controller.proportional(5.028792879127075));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05891985470533182, 0.006023028433095477));

                c.linearBrakeCoefficients.set(Matrix.diag(0.09073373405313286, 0.05728412463724959));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0012456743962576636, 0.0016504520091014541));

                c.maxAchievableForwardVelocity.set(58.84474481386867);
                c.maxAchievableStrafeVelocity.set(44.57430344497976);
                c.naturalForwardDeceleration.set(99.83539910175789);
                c.naturalStrafeDeceleration.set(139.93776158638275);

            }
    );

    public static Follower create(HardwareMap hardwareMap) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return new Follower(
                new PinpointLocalizer(hardwareMap, localizerConfig),
                new Mecanum(hardwareMap, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}