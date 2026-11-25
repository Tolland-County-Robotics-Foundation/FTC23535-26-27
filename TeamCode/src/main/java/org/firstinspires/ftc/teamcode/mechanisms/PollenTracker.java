package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.robotcore.util.ElapsedTime;
public class PollenTracker {
    Intake intake = new Intake();
    private DistanceSensor intake_Sensor_Edge;
    private DistanceSensor intake_Sensor_Inner;
    private DistanceSensor outtake_Sensor;
    private int PollenStored = 0;

    public void init() {
        intake_Sensor_Edge = hardwareMap.get(DistanceSensor.class, "intake_sensor_edge");
        intake_Sensor_Inner = hardwareMap.get(DistanceSensor.class, "intake_sensor_inner");
        outtake_Sensor = hardwareMap.get(DistanceSensor.class, "outtake_sensor");

        telemetry.addData("Status", "Initialized");
        telemetry.update();
    }

    public void trackPollen() {

        double intakeEdgeDist = intake_Sensor_Edge.getDistance(DistanceUnit.CM);
        double intakeInnerDist = intake_Sensor_Inner.getDistance(DistanceUnit.CM);
        double outtakeDist = outtake_Sensor.getDistance(DistanceUnit.CM);


        if (intakeEdgeDist < 7 && intakeInnerDist < 6) {
            PollenStored++;
            if (PollenStored > 3) {
                intake.runOuttake();
            }
        } else {
            intakeDetecte;
        }


        if (outtakeDist < THRESHOLD_CM) {
            if (!outtakeDetected) {
                y_OuttakeCount++;
                outtakeDetected = true;
            }
        } else {
            outtakeDetected = false;
        }


        P_PollenStored = x_IntakeCount - y_OuttakeCount;


        if (P_PollenStored < 0) {
            P_PollenStored = 0;
            x_IntakeCount = y_OuttakeCount;
        }

        if (gamepad1.right_trigger > 0.1) {

            if (gamepad1.back) {
                x_IntakeCount = 0;
                y_OuttakeCount = 0;
                P_PollenStored = 0;
            }
        }

        telemetry.addData("Status", "Running");
        telemetry.addData("Pollen Stored (P)", P_PollenStored + " / " + MAX_CAPACITY);
        telemetry.addData("Total Intake (x)", x_IntakeCount);
        telemetry.addData("Total Outtake (y)", y_OuttakeCount);
        telemetry.addData("At Max Capacity", P_PollenStored >= MAX_CAPACITY ? "YES (STOPPED)" : "NO");
        telemetry.addData("Intake Dist (cm)", "%.2f", intakeDist);
        telemetry.addData("Outtake Dist (cm)", "%.2f", outtakeDist);
        telemetry.update();
        ElapsedTime myTimer = new ElapsedTime();
        myTimer.reset();
        while (opModeIsActive() && myTimer.seconds() < 0.5) {
            telemetry.addData("Time Elapsed", myTimer.seconds());
            telemetry.update();
        }
    }
}