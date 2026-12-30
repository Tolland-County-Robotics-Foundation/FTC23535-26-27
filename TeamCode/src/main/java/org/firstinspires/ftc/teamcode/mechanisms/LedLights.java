package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class LedLights {

    public RevBlinkinLedDriver LedStrip;

    public String currentlight;

    double pollenstored;

    boolean fourpollen;

    boolean shootable;

    boolean morethenfourpollen;

    boolean idle;
    PollenTracker pollenTracker = new PollenTracker();

    limelightShooting limelight = new limelightShooting();

    public void init(HardwareMap hardwareMap) {
        LedStrip = hardwareMap.get(RevBlinkinLedDriver.class, "ledStrip");

        //pollenTracker.init(hardwareMap);

        //limelight.init(hardwareMap);

        LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.WHITE);
        currentlight = "white";
    }

    public void runLEDs(String teamcolor) {
        pollenstored = pollenTracker.trackPollen();

        if (pollenstored == 4) {
            fourpollen = true;
        } else {
            fourpollen = false;
        }

        if (pollenstored > 4) {
            morethenfourpollen = true;
        } else {
            morethenfourpollen = false;
        }

        if (limelight.isShootable(teamcolor)) {
            shootable = true;
        } else {
            shootable = false;
        }

        if (!fourpollen && !morethenfourpollen && !shootable) {
            idle = true;
        } else {
            idle = false;
        }


        if (fourpollen && shootable) {
            currentlight = "green/blue";
            if (System.currentTimeMillis() % 2000 < 1000) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.BLUE);
            } else {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.GREEN);
            }
        } else if (morethenfourpollen && shootable) {
            currentlight = "red/blue";
            if (System.currentTimeMillis() % 2000 < 1000) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.BLUE);
            } else {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.RED);
            }
        } else {

            if (idle) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.WHITE);
                currentlight = "white";
            }

            if (fourpollen) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.GREEN);
                currentlight = "green";
            }

            if (morethenfourpollen) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.RED);
                currentlight = "red";
            }

            if (shootable) {
                LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.BLUE);
                currentlight = "blue";
            }
        }
    }

    public void runLEDsChooseColor(String color) {
        if (color.equals("red")) {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.RED);
            currentlight = "red";
        } else if (color.equals("blue")) {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.BLUE);
            currentlight = "blue";
        } else if (color.equals("green")) {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.GREEN);
            currentlight = "green";
        } else {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.WHITE);
            currentlight = "white";
        }
    }

    public String currentlight() {
        return currentlight;
    }
}
