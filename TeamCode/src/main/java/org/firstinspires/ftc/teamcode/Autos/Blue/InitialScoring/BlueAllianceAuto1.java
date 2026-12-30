package org.firstinspires.ftc.teamcode.Autos.Blue.InitialScoring;

import static com.pedropathing.api.Paths.*;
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
import static com.sun.tools.doclint.Entity.or;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.limelightShooting;
import org.firstinspires.ftc.teamcode.mechanisms.transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "BlueAllianceAuto1", group = "Autonomous")
public class BlueAllianceAuto1 extends LinearOpMode {
    Intake intake = new Intake();
    limelightShooting limelightShooting = new limelightShooting();
    Flywheel flywheel = new Flywheel();
    transfer transfer = new transfer();
    private Follower follower;

    String TeamColor = "blue";
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(81.2967, 132.5035, 90);
    private final Pose path1 = poseFactory.of(132.2995, 126.1341, 90);
    private final Pose path1Control1 = poseFactory.of(135.2177, 84.6355, 0);
    private final Pose point2Start = poseFactory.of(132.2995, 131.1341, 90);
    private final Pose point2 = poseFactory.of(81.8562, 118.4422, 90);
    private final Pose point3Start = poseFactory.of(81.8562, 118.4422, 90);
    private final Pose point3 = poseFactory.of(81.8445, 16.7056, 270);
    private final Pose point4 = poseFactory.of(94.9174, 10.281, 270);
    private final Pose point4Control1 = poseFactory.of(94.2706, 21.0173, 0);
    private final Pose point5 = poseFactory.of(81.6912, 20.1103, 270);
    private final Pose point6Start = poseFactory.of(81.6912, 20.1103, 270);
    private final Pose point6 = poseFactory.of(127.6796, 22.0487, 0);
    private final Pose pointLazyStart = poseFactory.of(81.8562, 118.4422, 90);
    private final Pose pointLazy = poseFactory.of(132.2922, 52.7991, 90);
    private final Pose pointLazyControl1 = poseFactory.of(134.8695, 106.7808, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, pathstart()),
                waitMs(3000),
                follow(follower, path1()),
                waitMs(3000),
                follow(follower, path2()),
                conditional(
                        () -> limelightShooting.isTagSeen(TeamColor),
                        sequential(
                                waitMs(3000),
                                follow(follower, pathLazy())
                        ),
                        sequential(
                                follow(follower, path3()),
                                waitMs(3000),
                                follow(follower, path4()),
                                waitMs(5000),
                                follow(follower, path5()),
                                waitMs(3000),
                                follow(follower, path6())
                        )
                )
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        intake.init(hardwareMap);

        transfer.init(hardwareMap);

        flywheel.init(hardwareMap);

        limelightShooting.init(hardwareMap);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            if (follower.currentPath() == pathstart() && !follower.isBusy()) {
                flywheel.runflywheelwithcamera(TeamColor);
                if (flywheel.target > 0 && Math.abs(flywheel.RPM - flywheel.target) <= 100) {
                    transfer.runTransfer();
                } else {
                    transfer.stopTransfer();
                }
            }

            if (follower.currentPath() == path1() && !follower.isBusy()) {
                intake.runIntake();
            }

            if (limelightShooting.isTagSeen(TeamColor)) {
                flywheel.runflywheelwithcamera(TeamColor);
                if (flywheel.target > 0 && Math.abs(flywheel.RPM - flywheel.target) <= 100) {
                    transfer.runTransfer();
                } else {
                    transfer.stopTransfer();
                }
            } else {
                if (follower.currentPath() == path2() && !follower.isBusy()) {
                }
                if ((follower.currentPath() == path3() || follower.currentPath() == path5()) && !follower.isBusy()) {
                    flywheel.runflywheelwithcamera(TeamColor);
                    if (flywheel.target > 0 && Math.abs(flywheel.RPM - flywheel.target) <= 100) {
                        transfer.runTransfer();
                    } else {
                        transfer.stopTransfer();
                    }
                }
                if (follower.currentPath() == path4() && !follower.isBusy()) {
                    intake.runIntake();
                }
            }

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path pathstart() {
        return Paths.line(start, point2).constant(point2);
    }
    public Path path1() {
        return Paths.curve(point2, path1Control1, path1).linear(point2, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4).constant(point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path pathLazy() {
        return Paths.curve(pointLazyStart, pointLazyControl1, pointLazy).linear(pointLazyStart, pointLazy);
    }
}