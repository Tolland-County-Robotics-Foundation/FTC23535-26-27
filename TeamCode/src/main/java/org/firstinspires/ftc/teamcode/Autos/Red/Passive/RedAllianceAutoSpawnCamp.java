package org.firstinspires.ftc.teamcode.Autos.Red.Passive;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.limelightShooting;
import org.firstinspires.ftc.teamcode.mechanisms.transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "RedSpawnCamp", group = "Autonomous")
public class RedAllianceAutoSpawnCamp extends LinearOpMode {
    String TeamColor = "red";
    limelightShooting limelightShooting = new limelightShooting();
    Flywheel flywheel = new Flywheel();
    transfer transfer = new transfer();
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorY(70.5).mirrorX(70.5);

    private final Pose start = poseFactory.of(80, 9, 270);
    private final Pose path1 = poseFactory.of(82.3355, 22.8323, 270);
    private final Pose point2 = poseFactory.of(127.9831, 21.6974, 270);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                race(
                        sequential(
                                waitUntil(() -> limelightShooting.isTagSeen(TeamColor)),
                                waitMs(3000)
                        ),
                        waitMs(20000) // 20-second timeout
                ),
                follow(follower, path2())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        transfer.init(hardwareMap);

        flywheel.init(hardwareMap);

        limelightShooting.init(hardwareMap);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            if (limelightShooting.isTagSeen(TeamColor)) {
                if (follower.currentPath() == path1()) {
                    flywheel.runflywheelwithcamera(TeamColor);
                    if (flywheel.target > 0 && Math.abs(flywheel.RPM - flywheel.target) <= 100) {
                        transfer.runTransfer();
                    }
                    else {
                        transfer.stopTransfer();
                    }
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

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).constant(path1);
    }
}
