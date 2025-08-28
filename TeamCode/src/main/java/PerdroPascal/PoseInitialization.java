package PerdroPascal;

public class PoseInitialization {
    private final Pose startPose = new Pose(9, 111, Math.toRadians(270));  // Starting position
    private final Pose scorePose = new Pose(14, 129, Math.toRadians(315)); // Scoring position

    private final Pose pickup1Pose = new Pose(37, 121, Math.toRadians(0)); // First sample pickup
    private final Pose pickup2Pose = new Pose(43, 130, Math.toRadians(0)); // Second sample pickup
    private final Pose pickup3Pose = new Pose(49, 135, Math.toRadians(0)); // Third sample pickup

    private final Pose parkPose = new Pose(60, 98, Math.toRadians(90));    // Parking position
    private final Pose parkControlPose = new Pose(60, 98, Math.toRadians(90)); // Control point for curved path
}
