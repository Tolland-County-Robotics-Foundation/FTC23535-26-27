package org.firstinspires.ftc.teamcode.Autos.tests;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.mechanisms.AutoAlign;
import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "test1", group = "Autonomous")
public class test1 extends LinearOpMode {

    Intake intake = new Intake();
    transfer transfer = new transfer();
    Flywheel flywheel = new Flywheel();

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(82.5, 133, 90);
    private final Pose point1 = poseFactory.of(82.5, 125.2013, 90);

    private final Pose point2Start = poseFactory.of(82.5, 125.2013, 30);
    private final Pose point2 = poseFactory.of(131.26, 128.36, 90);
    private final Pose point2Control1 = poseFactory.of(126.0002, 113.4146, 0);

    private final Pose point3Start = poseFactory.of(131.26, 128.36, 90);
    private final Pose point3 = poseFactory.of(90, 15, -90);
    private final Pose point3Control1 = poseFactory.of(90.6041, 108.9418, 0);
    private final Pose point3Control2 = poseFactory.of(141.8031, 14.9724, 0);

    private final Pose point4Start = poseFactory.of(87.4965, 14.9957, 0);
    private final Pose point4 = poseFactory.of(126.0946, 43.1667, 0);

    private final Path path1 = Paths.line(start, point1).linear(start, point1);
    private final Path path2 = Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    private final Path path3 = Paths.curve(point3Start, point3Control1, point3Control2, point3).linear(point3Start, point3);
    private final Path path4 = Paths.line(point4Start, point4).linear(point4Start, point4);

    private Path lastPath = null;

    public Command autoRoutine() {
        return sequential(
                // drive forward to shoot
                follow(follower, path1),

                waitMs(5000),
                // drive to intake
                follow(follower, path2),
                waitMs(3000),
                // drive over to other side to shoot
                follow(follower, path3),
                waitMs(5000),
                // park
                follow(follower, path4)
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        intake.init(hardwareMap);
        flywheel.init(hardwareMap);
        transfer.init(hardwareMap);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            if (follower.currentPath() != null) {
                lastPath = follower.currentPath();
            }

            // Intake & Flywheel control
            if (lastPath == path2 || lastPath == path3) {
                intake.runIntake();
                transfer.stopTransfer();
            } else if ((lastPath == path1 || lastPath == path3) && !follower.isBusy()) {
                flywheel.runflywheelwithcamera("blue");
                if (flywheel.target > 0 && Math.abs(flywheel.RPM - flywheel.target) <= 100) {
                    transfer.runTransfer();
                    intake.runIntake();
                } else {
                    transfer.stopTransfer();
                    intake.stopIntake();
                }
            } else {
                intake.stopIntake();
                transfer.stopTransfer();
                flywheel.stopflywheel();
            }

            telemetry.addData("X", follower.pose().x());
            telemetry.addData("Y", follower.pose().y());
            telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
            telemetry.addData("Follower Mode", follower.mode());
            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }
            telemetry.update();
        }
    }
}
