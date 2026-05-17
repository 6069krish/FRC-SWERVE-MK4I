package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class DriveSubsystem extends SubsystemBase {

  private final SparkMax flDrive, frDrive, blDrive, brDrive;
  private final SparkMax flRotate, frRotate, blRotate, brRotate;

  public DriveSubsystem() {

    // Drive motors
    flDrive = new SparkMax(Constants.DriveConstants.FRONT_LEFT_DRIVE, MotorType.kBrushless);
    frDrive = new SparkMax(Constants.DriveConstants.FRONT_RIGHT_DRIVE, MotorType.kBrushless);
    blDrive = new SparkMax(Constants.DriveConstants.BACK_LEFT_DRIVE, MotorType.kBrushless);
    brDrive = new SparkMax(Constants.DriveConstants.BACK_RIGHT_DRIVE, MotorType.kBrushless);

    // Rotate motors
    flRotate = new SparkMax(Constants.DriveConstants.FRONT_LEFT_ROTATE, MotorType.kBrushless);
    frRotate = new SparkMax(Constants.DriveConstants.FRONT_RIGHT_ROTATE, MotorType.kBrushless);
    blRotate = new SparkMax(Constants.DriveConstants.BACK_LEFT_ROTATE, MotorType.kBrushless);
    brRotate = new SparkMax(Constants.DriveConstants.BACK_RIGHT_ROTATE, MotorType.kBrushless);
  
  }

  public void drive(double speed) {
    flDrive.set(speed);
    frDrive.set(speed);
    blDrive.set(speed);
    brDrive.set(speed);
  }

  public void rotate(double rotation) {
    flRotate.set(rotation);
    frRotate.set(rotation);
    blRotate.set(rotation);
    brRotate.set(rotation);
  }

  public void stop() {
    drive(0);
    rotate(0);
  }
}
