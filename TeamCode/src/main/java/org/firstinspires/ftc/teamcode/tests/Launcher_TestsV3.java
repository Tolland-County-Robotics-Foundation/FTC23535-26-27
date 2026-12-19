package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.limelightShooting;
import org.firstinspires.ftc.teamcode.mechanisms.transfer;

@Config
@TeleOp(name="Flywheel_TestV3", group="Linear OpMode")
public class Launcher_TestsV3 extends LinearOpMode {

    Flywheel flywheel = new Flywheel();

    transfer Transfer = new transfer();

    Intake intake = new Intake();

    limelightShooting limelightShooting = new limelightShooting();

    public static double RPM = 0;

    public static double backwheelsRPM = 0;

    public static String teamcolor = "red";
    public ElapsedTime runtime = new ElapsedTime();


    @Override
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        intake.init(hardwareMap);

        Transfer.init(hardwareMap);

        flywheel.init(hardwareMap);

        limelightShooting.init(hardwareMap);

        runtime.startTime();

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.right_bumper) {
                intake.runIntake();
                Transfer.runTransfer();
            } else if (gamepad1.left_bumper) {
                intake.runOuttake();
                Transfer.runTransferback();
            } else {
                intake.stopIntake();
                Transfer.stopTransfer();
            }

            if (gamepad1.a) {
                teamcolor = "red";
            } else if (gamepad1.b) {
                teamcolor = "blue";
            }

            if (gamepad1.dpad_up && runtime.seconds() > 0.1 ) {
                RPM = RPM + 10;
                runtime.reset();
            } else if (gamepad1.dpad_down && runtime.seconds() > 0.1) {
                RPM = RPM - 10;
                runtime.reset();
            }

            if (gamepad1.dpad_right && runtime.seconds() > 0.1 ) {
                backwheelsRPM = backwheelsRPM + 10;
                runtime.reset();
            } else if (gamepad1.dpad_left && runtime.seconds() > 0.1) {
                backwheelsRPM = backwheelsRPM - 10;
                runtime.reset();
            }

            if (gamepad1.left_trigger > 0.2) {
                flywheel.runflywheel(RPM, backwheelsRPM);
            } else {
                flywheel.stopflywheel();
            }

            telemetry.addLine("Dpad up/down to adjust flywheel RPM, Dpad right/left to adjust backwheels RPM");
            telemetry.addLine("Press a to switch to red, Press b to switch to blue");
            telemetry.addData("TeamColor", teamcolor);
            telemetry.addData("Distance", limelightShooting.getDistanceFromTag(teamcolor, true));
            telemetry.addData("rpm", flywheel.flywheel.getVelocity() * (60.0/28.0));
            telemetry.addData("target RPM", RPM);
            telemetry.addData("Backwheels RPM", flywheel.backwheelsRPM);
            telemetry.addData("Backwheels Target", flywheel.backwheelsTarget);
            telemetry.addData("Camera Offset", limelightShooting.getAngleFromTag(teamcolor, true));
            telemetry.addData("kp", Flywheel.kp);
            telemetry.addData("ki", Flywheel.ki);
            telemetry.addData("kd", Flywheel.kd);
            telemetry.addData("ks", Flywheel.ks);
            telemetry.addData("ka", Flywheel.ka);
            telemetry.addData("kv", Flywheel.kv);
            telemetry.addData("kpBackwheels", Flywheel.kpBackwheels);
            telemetry.addData("kiBackwheels", Flywheel.kiBackwheels);
            telemetry.addData("kdBackwheels", Flywheel.kdBackwheels);
            telemetry.addData("ksBackwheels", Flywheel.ksBackwheels);
            telemetry.addData("kaBackwheels", Flywheel.kaBackwheels);
            telemetry.addData("kvBackwheels", Flywheel.kvBackwheels);
            telemetry.setMsTransmissionInterval(50);
            telemetry.update();
        }
    }
}