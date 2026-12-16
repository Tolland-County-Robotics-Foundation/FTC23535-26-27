package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.PollenTracker;

@TeleOp(name="DistanceSensorTest", group="Linear OpMode")
public class DistanceSensorTest extends LinearOpMode {
    PollenTracker pollentracker = new PollenTracker();

    @Override
    public void runOpMode() {
        pollentracker.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            pollentracker.trackPollen();

            telemetry.addData("Status", "Running");
            telemetry.addData("Outer Intake Triggered", pollentracker.outerActive);
            telemetry.addData("Inner Intake Triggered", pollentracker.innerActive);
            telemetry.addData("Outtake Triggered", pollentracker.outakeActive);
            telemetry.addData("Outer Intake Dist (cm)", "%.2f", pollentracker.intakeOuterDist);
            telemetry.addData("Inner Intake Dist (cm)", "%.2f", pollentracker.intakeInnerDist);
            telemetry.addData("Outtake Dist (cm)", "%.2f", pollentracker.outtakeDist);
            telemetry.addData("Pollen Stored", pollentracker.PollenStored);
            telemetry.update();
        }
    }
}
