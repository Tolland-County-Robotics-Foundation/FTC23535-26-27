package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class LedLights {

    public RevBlinkinLedDriver LedStrip;

    public String currentlight;

    double pollenstored;
    PollenTracker pollenTracker = new PollenTracker();

    public void init(HardwareMap hardwareMap) {
        LedStrip = hardwareMap.get(RevBlinkinLedDriver.class, "ledStrip");

        pollenTracker.init(hardwareMap);

        LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.RAINBOW_WITH_GLITTER);
        currentlight = "white";
    }

    public void runLEDs() {
        pollenstored = pollenTracker.trackPollen();
        if (pollenstored == 4) {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.GREEN);
            currentlight = "green";
        } else if (pollenstored > 4) {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.RED);
            currentlight = "red";
        } else {
            LedStrip.setPattern(RevBlinkinLedDriver.BlinkinPattern.WHITE);
            currentlight = "white";
        }
    }

    public String currentlight() {
        return currentlight;
    }
}
