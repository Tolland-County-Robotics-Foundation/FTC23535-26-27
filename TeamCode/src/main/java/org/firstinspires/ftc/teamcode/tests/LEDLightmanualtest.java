package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.LedLights;
import org.firstinspires.ftc.teamcode.mechanisms.PollenTracker;

@TeleOp(name="LedLightManualTest", group="Linear OpMode")
public class LEDLightmanualtest extends LinearOpMode {
    LedLights ledLights = new LedLights();

    String color = "white";

    @Override
    public void runOpMode() {
        ledLights.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                color = "red";
            } else if (gamepad1.b) {
                color = "blue";
            } else if (gamepad1.x) {
                color = "green";
            }
            ledLights.runLEDsChooseColor(color);

            telemetry.addData("Controls", "A: Red | B: Blue | X: Green");
            telemetry.addData("Status", "Running");
            telemetry.addData("Connection Info", ledLights.LedStrip.getConnectionInfo());
            telemetry.addData("current light", ledLights.currentlight());
            telemetry.update();
        }
    }
}
