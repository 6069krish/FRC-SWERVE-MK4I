package main.java.frc.robot.subsystems;

import com.ctre.phoenix6.hardware.Pigeon2;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import frc.robot.Constants;
import frc.robot.SwerveModule;

public class SwerveSubsystem {

    private final Pigeon2 pigeon = new Pigeon2(Constants.PIGEON_ID);

    private final SwerveModule frontLeft =
        new SwerveModule(Constants.FRONT_LEFT_DRIVE, Constants.FRONT_LEFT_TURN);

    private final SwerveModule frontRight =
        new SwerveModule(Constants.FRONT_RIGHT_DRIVE, Constants.FRONT_RIGHT_TURN);

    private final SwerveModule backLeft =
        new SwerveModule(Constants.BACK_LEFT_DRIVE, Constants.BACK_LEFT_TURN);

    private final SwerveModule backRight =
        new SwerveModule(Constants.BACK_RIGHT_DRIVE, Constants.BACK_RIGHT_TURN);

    private final SwerveDriveKinematics kinematics =
        new SwerveDriveKinematics(
            new Translation2d( Constants.WHEEL_BASE / 2,  Constants.TRACK_WIDTH / 2),
            new Translation2d( Constants.WHEEL_BASE / 2, -Constants.TRACK_WIDTH / 2),
            new Translation2d(-Constants.WHEEL_BASE / 2,  Constants.TRACK_WIDTH / 2),
            new Translation2d(-Constants.WHEEL_BASE / 2, -Constants.TRACK_WIDTH / 2)
        );

    public Rotation2d getHeading() {
        return Rotation2d.fromDegrees(pigeon.getYaw().getValue());
    }

    public void drive(double xSpeed, double ySpeed, double rot, boolean fieldRelative) {

        SwerveModuleState[] states =
            kinematics.toSwerveModuleStates(
                fieldRelative
                    ? edu.wpi.first.math.kinematics.ChassisSpeeds.fromFieldRelativeSpeeds(
                        xSpeed, ySpeed, rot, getHeading())
                    : new edu.wpi.first.math.kinematics.ChassisSpeeds(xSpeed, ySpeed, rot)
            );

        SwerveDriveKinematics.desaturateWheelSpeeds(states, Constants.MAX_SPEED);

        frontLeft.setState(states[0]);
        frontRight.setState(states[1]);
        backLeft.setState(states[2]);
        backRight.setState(states[3]);
    }

    public void zeroGyro() {
        pigeon.setYaw(0);
    }
}


