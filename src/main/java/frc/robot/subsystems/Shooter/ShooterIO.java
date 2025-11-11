package frc.robot.subsystems.Shooter;

public interface ShooterIO {
  /** Set motors as percent output (-1..1). Positive = shoot forward. */
  void setPercentOutput(double percent);

  /** Stop both motors. */
  void stop();

  /** Briefly reverse to clear jams (non-blocking). */
  void reverseBrief();

  /** Current wheel velocity (RPM or native units; document per implementation). */
  double getVelocity();

  /** Returns true if staged sensor detects a game piece. */
  boolean isStaged();

  /** Periodic housekeeping (timers, simulation updates). Call from subsystem.periodic(). */
  void periodic();
}
