package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class limelightShooting {
    private Limelight3A limeLight;
    private double distance = 0;
    private double angle = 0;
    private double skew = 0;
    private double tagcount = 0;
    private int currentPipeline = -1;

    public double minDistance = 50.0;
    public double maxDistance = 300.0;
    public double maxAngle = 5.0;
    public double maxSkew = 10.0;

    public void init(HardwareMap hardwareMap) {
        limeLight = hardwareMap.get(Limelight3A.class, "limeLight");
        limeLight.pipelineSwitch(0);  // AprilTag pipeline = 0
        currentPipeline = 0;
        limeLight.start();
    }

    private void checkPipeline(String teamcolor) {
        int targetPipeline;

        if (teamcolor.equalsIgnoreCase("red")) {
            targetPipeline = 0;
        } else {
            targetPipeline = 1;
        }

        if (targetPipeline != currentPipeline) {
            limeLight.pipelineSwitch(targetPipeline);
            currentPipeline = targetPipeline;
        }
    }

    public boolean isTagSeen(String teamcolor) {
        boolean tagseen;

        checkPipeline(teamcolor);
        LLResult LLResult = limeLight.getLatestResult();

        if (LLResult != null && LLResult.isValid() && !LLResult.getFiducialResults().isEmpty()) {
            tagseen = true;
        } else {
            tagseen = false;
        }

        return tagseen;
    }

    public boolean isShootable(String teamcolor) {
        if (!isTagSeen(teamcolor)) return false;

        boolean isshootable;

        double d = getDistanceFromTag(teamcolor, true);

        double a = Math.abs(getAngleFromTag(teamcolor, true));

        double s = Math.abs(getSkewFromTag(teamcolor, true));

        if (d >= minDistance && d <= maxDistance && a <= maxAngle && s <= maxSkew) {
            isshootable = true;
        } else {
            isshootable = false;
        }

        return isshootable;
    }

    public double getDistanceFromTag(String teamcolor, boolean sendzeros) {
        checkPipeline(teamcolor);

        LLResult LLResult = limeLight.getLatestResult();
        if (LLResult != null && LLResult.isValid()) {
            tagcount = LLResult.getFiducialResults().size();
            if (tagcount > 0) {
                double ta = LLResult.getTa() / tagcount;
                double scale = 83.6021;
                distance = (scale / ta);
                return distance;
            }
        }
        if (sendzeros) {
            distance = 0;
        }

        return distance;
    }

    public double getAngleFromTag(String teamcolor, boolean sendzeros) {
        checkPipeline(teamcolor);

        LLResult LLResult = limeLight.getLatestResult();
        if (LLResult != null && LLResult.isValid()) {
            tagcount = LLResult.getFiducialResults().size();
            if (tagcount > 0) {
                angle = LLResult.getTx();
                return angle;
            }
        }
        if (sendzeros) {
            angle = 0;
        }

        return angle;
    }

    public double getSkewFromTag(String teamcolor, boolean sendzeros) {
        checkPipeline(teamcolor);

        LLResult LLResult = limeLight.getLatestResult();
        if (LLResult != null && LLResult.isValid()) {
            if (!LLResult.getFiducialResults().isEmpty()) {
                LLResultTypes.FiducialResult fiducial = LLResult.getFiducialResults().get(0);
                if (fiducial.getTargetPoseCameraSpace() != null) {
                    skew = fiducial.getTargetPoseCameraSpace().getOrientation().getYaw(AngleUnit.DEGREES);
                    return skew;
                }
            }
        }
        if (sendzeros) {
            skew = 0;
        }

        return skew;
    }
}
