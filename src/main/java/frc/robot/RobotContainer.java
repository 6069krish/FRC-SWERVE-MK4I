package frc.robot;

import frc.robot.commands.TeleopDriveCommand;
import frc.robot.subsystems.DriveSubsystem;

public class RobotContainer {

  private final DriveSubsystem drive = new DriveSubsystem();

  public RobotContainer() {
    drive.setDefaultCommand(new TeleopDriveCommand(drive));
  }
}
