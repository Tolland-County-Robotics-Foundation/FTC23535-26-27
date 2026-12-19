package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.LedLights;
import org.firstinspires.ftc.teamcode.mechanisms.PollenTracker;

@TeleOp(name="LedLightTest", group="Linear OpMode")
public class LedLightTest extends LinearOpMode {
    LedLights ledLights = new LedLights();

    String teamcolor = "red";

    @Override
    public void runOpMode() {
        ledLights.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            ledLights.runLEDs(teamcolor);

            telemetry.addData("Status", "Running");
            telemetry.addData("Connection Info", ledLights.LedStrip.getConnectionInfo());
            telemetry.addData("current light", ledLights.currentlight());
            telemetry.update();
        }
    }
}
