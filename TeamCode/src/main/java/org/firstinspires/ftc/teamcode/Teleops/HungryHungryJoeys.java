/* This is the base Teleop program for mecanum drive.
 */
package org.firstinspires.ftc.teamcode.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.mechanisms.MechanumDrive;


@TeleOp(name="Hungry Hungry Hippos", group="Linear OpMode")
public class HungryHungryJoeys extends LinearOpMode {

    MechanumDrive drivetrain = new MechanumDrive();

    ElapsedTime timer = new ElapsedTime();

    ElapsedTime timer2 = new ElapsedTime();

    ElapsedTime timer3 = new ElapsedTime();

    double speed = 0.75;

    @Override
    public void runOpMode() {
        telemetry.setDisplayFormat(Telemetry.DisplayFormat.MONOSPACE);
        drivetrain.init(hardwareMap, 1);

        // Pre-Start Telemetry with Hippo & Controller Diagram
        telemetry.addLine("HUNGRY HIPPO");
        telemetry.addLine("  .---.____.---. ");
        telemetry.addLine(" /   o      o   \\  READY!");
        telemetry.addLine("|   (________)   |");
        telemetry.addLine(" \\  \\________/  /");
        telemetry.addLine("  `------------' ");
        telemetry.addLine("----------------------------");
        telemetry.addLine("CONTROLLER GUIDE:");
        telemetry.addLine("  Left Stick Y  : Drive Fwd/Back");
        telemetry.addLine("  Right Stick X : Turn Left/Right");
        telemetry.addLine("  [A] Button    : Turbo Boost");
        telemetry.addLine("----------------------------");
        telemetry.update();

        waitForStart();

        timer.reset();
        timer2.reset();
        timer3.reset();

        while (opModeIsActive()) {

            if (timer.seconds() > 15 && gamepad1.a) {
                speed = 1;
                timer.reset();
                timer2.reset();
            }

            if (timer2.seconds() > 3) {
                speed = 0.75;
            }

            // Movement logic
            if (timer3.seconds() < 60) {
                drivetrain.Drive(gamepad1.left_stick_y * speed, 0, gamepad1.right_stick_x * speed);
            } else {
                drivetrain.Drive(0, 0, 0);
            }

            // Live Telemetry
            telemetry.addLine("HUNGRY HIPPO");
            telemetry.addLine("  .---.____.---. ");
            telemetry.addLine(" /   o      o   \\  NOM NOM!");
            telemetry.addLine("|   (________)   |");
            telemetry.addLine(" \\  \\________/  /");
            telemetry.addLine("  `------------' ");

            double remainingTime = Math.max(0, 60 - timer3.seconds());
            if (remainingTime > 0) {
                int gameBlocks = Math.max(0, Math.min(10, (int) Math.round((remainingTime / 60.0) * 10)));
                String gameBar = "==========".substring(0, gameBlocks) + "----------".substring(gameBlocks);
                telemetry.addData("Time Left", "[%s] %.0fs", gameBar, remainingTime);
            } else {
                telemetry.addLine("TIME'S UP! Game Over!");
            }

            // Boost telemetry with progress bar
            if (timer2.seconds() < 3) {
                double remainingBoost = Math.max(0, 3 - timer2.seconds());
                int boostBlocks = Math.max(0, Math.min(10, (int) Math.round((remainingBoost / 3.0) * 10)));
                String boostBar = "==========".substring(0, boostBlocks) + "----------".substring(boostBlocks);
                telemetry.addData("Speed", "TURBO BOOST [%s] %.1fs", boostBar, remainingBoost);
            } else if (timer.seconds() < 15) {
                double cooldownLeft = Math.max(0, 15 - timer.seconds());
                int cooldownBlocks = Math.max(0, Math.min(10, (int) Math.round((cooldownLeft / 15.0) * 10)));
                String cooldownBar = "==========".substring(0, cooldownBlocks) + "----------".substring(cooldownBlocks);
                telemetry.addData("Speed", "Normal | Cooldown [%s] %.0fs", cooldownBar, cooldownLeft);
            } else {
                telemetry.addData("Speed", "Normal | BOOST READY! Press [A]");
            }

            telemetry.addLine("\nCONTROLS: [LS Y] Drive | [RS X] Turn | [A] Boost");

            telemetry.setMsTransmissionInterval(10);
            telemetry.update();
        }
    }
}