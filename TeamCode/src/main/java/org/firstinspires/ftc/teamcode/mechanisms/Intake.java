package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private DcMotor intake;
//initiates intake motor
    public void init(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotor.Direction.FORWARD);
    }
//intiates code
   public void runIntake() {
        intake.setPower(-1);
//runs intake

    } public void runOuttake() {
        intake.setPower(1);
    }

    public void runIntakeAt(double speed) {
    intake.setPower(-Math.abs(speed));
    }
public void stopIntake() {
        intake.setPower(0.0);
        //stops the intake motor
    }
}
