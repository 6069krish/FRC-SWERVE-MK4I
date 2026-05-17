package frc.robot.commands;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.DriveSubsystem;

public class TeleopDriveCommand extends Command {

  private final DriveSubsystem drive;
  private final Joystick joystick;

  public TeleopDriveCommand(DriveSubsystem drive) {
    this.drive = drive;
    joystick = new Joystick(Constants.OIConstants.DRIVER_CONTROLLER);
    addRequirements(drive);
  }

  @Override
  public void execute() {
    double speed    = -joystick.getRawAxis(Constants.OIConstants.DRIVE_AXIS);
    double rotation = -joystick.getRawAxis(Constants.OIConstants.ROTATE_AXIS);

    drive.drive(speed);
    drive.rotate(rotation);
  }

  @Override
  public void end(boolean interrupted) {
    drive.stop();
  }
}
