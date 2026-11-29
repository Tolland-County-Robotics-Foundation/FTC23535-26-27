package org.firstinspires.ftc.teamcode.mechanisms;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Config
public class Flywheel {

    PIDF pidf = new PIDF();
    limelightShooting limelightShooting = new limelightShooting();
    public DcMotorEx flywheel;

    public DcMotorEx backwheels;
    public static double kp = 0.0075;
    public static double ki = 0.0001;
    public static double kd = 0;
    public static double ks = 0.18;
    public static double ka = 0;
    public static double kv = 0.000175;

    public static double kpBackwheels = 0.0003;
    public static double kiBackwheels = 0.00005;
    public static double kdBackwheels = 0;
    public static double ksBackwheels = 0.2;
    public static double kaBackwheels = 0;
    public static double kvBackwheels = 0.0001;

    public double target;

    public double backwheelsTarget;

    public double RPM;

    public double backwheelsRPM;

    public void init(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        backwheels = hardwareMap.get(DcMotorEx.class, "backwheels");
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        backwheels.setDirection(DcMotorEx.Direction.REVERSE);
        limelightShooting.init(hardwareMap);
    }


    public void runflywheel(double targets, double backwheelsTargets){

        target = targets;
        backwheelsTarget = backwheelsTargets;

        RPM = flywheel.getVelocity() * (60.0/28.0);
        backwheelsRPM = backwheels.getVelocity() * (60.0/28.0);

        double power = pidf.CALCULATE(kp, ki, kd, targets, RPM, ks,ka,kv);
        double powerBackwheels = pidf.CALCULATE(kpBackwheels, kiBackwheels, kdBackwheels, backwheelsTarget, backwheelsRPM, ksBackwheels, kaBackwheels ,kvBackwheels);
        backwheels.setPower(powerBackwheels);
        flywheel.setPower(power);

    }

    public void runflywheel(double targets){
        runflywheel(targets, targets * 0.55);
    }

    public void runflywheelwithcamera(String teamcolor){
        double distance = limelightShooting.getDistanceFromTag(teamcolor);

        double angle = limelightShooting.getAngleFromTag(teamcolor);

        if (distance > 0) {
            target = (-0.421233 * distance) + (9.619907 * angle) + 1927.82603;
            backwheelsTarget = (7.302967 * distance) - (40.663243 * angle) + 1002.64787;
        }

        RPM = flywheel.getVelocity() * (60.0/28.0);
        backwheelsRPM = backwheels.getVelocity() * (60.0/28.0);

        double power = pidf.CALCULATE(kp, ki, kd, target, RPM, ks,ka,kv);
        double powerBackwheels = pidf.CALCULATE(kpBackwheels, kiBackwheels, kdBackwheels, backwheelsTarget, backwheelsRPM, ksBackwheels, kaBackwheels ,kvBackwheels);
        backwheels.setPower(powerBackwheels);
        flywheel.setPower(power);

    }


    public void stopflywheel(){
        flywheel.setPower(0);
        backwheels.setPower(0);
        pidf.Reset();
    }

    public void reverse(){
        flywheel.setPower(-1);
    }
}


