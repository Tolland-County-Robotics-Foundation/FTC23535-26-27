package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class PollenTracker {
    private DistanceSensor intake_Sensor_Outer;
    private DistanceSensor intake_Sensor_Inner;
    private DistanceSensor outtake_Sensor;

    public boolean outerActive = false;
    public boolean innerActive = false;
    public boolean outakeActive = false;

    public double intakeOuterDist = 0;
    public double intakeInnerDist = 0;
    public double outtakeDist = 0;

    private double intakeOuterThreshold = 20;
    private double intakeInnerThreshold = 20;
    private double outakeThreshold = 20;

    public int PollenStored = 0;

    private boolean outerFirst = false;
    private boolean innerFirst = false;
    private boolean intakeCounted = false;
    private boolean outtakeCounter = false;

    public void init(HardwareMap hardwareMap) {
        intake_Sensor_Outer = hardwareMap.get(DistanceSensor.class, "intake_sensor_outer");
        intake_Sensor_Inner = hardwareMap.get(DistanceSensor.class, "intake_sensor_inner");
        outtake_Sensor = hardwareMap.get(DistanceSensor.class, "outtake_sensor");
    }

    public double trackPollen() {

        intakeOuterDist = intake_Sensor_Outer.getDistance(DistanceUnit.CM);
        intakeInnerDist = intake_Sensor_Inner.getDistance(DistanceUnit.CM);
        outtakeDist = outtake_Sensor.getDistance(DistanceUnit.CM);

        //Checks if the sensors are triggered
        if (intakeOuterDist < intakeOuterThreshold) {
            outerActive = true;
        } else {
            outerActive = false;
        }
        if (intakeInnerDist < intakeInnerThreshold) {
            innerActive = true;
        } else {
            innerActive = false;
        }
        if (outtakeDist < outakeThreshold) {
            outakeActive = true;
        } else {
            outakeActive = false;
        }

        //this just remembers which was triggered first
        if (outerActive && !innerFirst) {
            outerFirst = true;
        }
        if (innerActive && !outerFirst) {
            innerFirst = true;
        }

        //Checks if pollen is being intake or outtake, and +/- 1 to PollenStored
        if (!intakeCounted) {
            if (outerFirst && innerActive) {
                PollenStored++;
                intakeCounted = true;
            } else if (innerFirst && outerActive) {
                PollenStored--;
                intakeCounted = true;
            }
        }

        //resets the counters if the sensors are not being triggered
        if (!outerActive && !innerActive) {
            outerFirst = false;
            innerFirst = false;
            intakeCounted = false;
        }

        //subtracts pollen once pollen passes the sensor
        if (outakeActive) {
            outtakeCounter = true;
        }
        if (outtakeCounter && !outakeActive) {
            PollenStored--;
            outtakeCounter = false;
        }

        return PollenStored;
    }
}