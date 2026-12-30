/* This is the base Teleop program for mecanum drive.
*/
package org.firstinspires.ftc.teamcode.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;


@TeleOp(name="TeleOp1", group="Linear OpMode")
public class TeleOp1 extends LinearOpMode {

    MecanumDrive drivetrain = new MecanumDrive();

    Intake intake = new Intake();

    @Override
    public void runOpMode() {
        //Initializes the motors in our Method aka function
        drivetrain.init(hardwareMap, 3);

        intake.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.right_bumper) {
                intake.runIntake();
            } else if (gamepad1.left_bumper) {
                intake.runOuttake();
            } else {
                intake.stopIntake();
            }


            //runs our movement method with our gamepad parameters
            drivetrain.DriverOrientedDrive(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);


        }
    }
}