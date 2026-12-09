package org.firstinspires.ftc.teamcode.tests;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.PollenTracker;

@TeleOp(name="DistanceSensorTest", group="Linear OpMode")
public class DistanceSensorTest {
    PollenTracker pollentracker = new PollenTracker();

    Intake intake = new Intake();
    private DistanceSensor intake_Sensor_Outer;
    private DistanceSensor intake_Sensor_Inner;
    private DistanceSensor outtake_Sensor;

    private double intakeOuterThreshold = 20;

    private double intakeInnerThreshold = 20;
    public int PollenStored = 0;

    private int intakeOuterCounter = 0;
    private int intakeInnerCounter = 0;
    private boolean outtakeCounter = false;

    ElapsedTime outtakeTimer = new ElapsedTime();

    double outtakeTime = outtakeTimer.milliseconds();

    public void init() {
        intake_Sensor_Outer = hardwareMap.get(DistanceSensor.class, "intake_sensor_edge");
        intake_Sensor_Inner = hardwareMap.get(DistanceSensor.class, "intake_sensor_inner");
        outtake_Sensor = hardwareMap.get(DistanceSensor.class, "outtake_sensor");

        telemetry.addData("Status", "Initialized");
        telemetry.update();
    }

    public void trackPollen() {

        double intakeOuterDist = intake_Sensor_Outer.getDistance(DistanceUnit.CM);
        double intakeInnerDist = intake_Sensor_Inner.getDistance(DistanceUnit.CM);
        double outtakeDist = outtake_Sensor.getDistance(DistanceUnit.CM);

        if (intakeInnerCounter > intakeOuterCounter) {
            if (intakeOuterDist < intakeOuterThreshold) {
                intakeOuterCounter++;
                PollenStored --;
            }
        } else if (intakeOuterCounter > intakeInnerCounter){
            if (intakeInnerDist < intakeInnerThreshold) {
                intakeInnerCounter++;
                PollenStored++;
            }
        } else {
            if (intakeInnerDist < intakeInnerThreshold) {
                intakeInnerCounter ++;
            }
            else if (intakeOuterDist < intakeOuterThreshold) {
                intakeOuterCounter ++;
            }
        }
        if (outtakeCounter == false) {
            if (outtakeDist < 5) {
                PollenStored--;
                outtakeCounter = true;
            }
            else {
                outtakeTimer.reset();
                outtakeTimer.startTime();
                outtakeTimer.milliseconds();

                if (outtakeTime >= 3) {
                    if (outtakeDist >= 5) {
                        outtakeCounter = false;
                    }
                }
            }
        }
        telemetry.addData("Status", "Running");
        telemetry.addData("Outer Intake Dist (cm)", "%.2f", intakeOuterDist);
        telemetry.addData("Inner Intake Dist (cm)", "%.2f", intakeInnerDist);
        telemetry.addData("Outtake Dist (cm)", "%.2f", outtakeDist);
        telemetry.update();
    }
}
