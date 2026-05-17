package frc.robot;

public final class Constants {

  /* ================= Drive ================= */
  public static final class DriveConstants {
    public static final int FRONT_LEFT_DRIVE  = 1;
    public static final int FRONT_RIGHT_DRIVE = 3;
    public static final int BACK_LEFT_DRIVE   = 5;
    public static final int BACK_RIGHT_DRIVE  = 7;

    public static final int FRONT_LEFT_ROTATE  = 2;
    public static final int FRONT_RIGHT_ROTATE = 4;
    public static final int BACK_LEFT_ROTATE   = 6;
    public static final int BACK_RIGHT_ROTATE  = 8;
  }

  /* ================= OI ================= */
  public static final class OIConstants {
    public static final int DRIVER_CONTROLLER = 0;
    public static final int DRIVE_AXIS        = 1;  // Forward / Back
    public static final int ROTATE_AXIS       = 0;  // Rotation
    public static final double MAX_SPEED = 4.5;
  }
}
