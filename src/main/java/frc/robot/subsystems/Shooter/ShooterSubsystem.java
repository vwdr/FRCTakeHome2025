package frc.robot.subsystems.Shooter;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.networktables.NetworkTableInstance;

/**
 * High-level Shooter subsystem that delegates hardware access to a ShooterIO implementation.
 * Use ShooterIOSparkMax, ShooterIOTalon, or ShooterIOSim when constructing.
 */
public class ShooterSubsystem extends SubsystemBase {
  private final ShooterIO m_io;

  public ShooterSubsystem(ShooterIO io) {
    m_io = io;
  }

  /** Set wheel output as percent (-1..1). Positive = shoot forward. */
  public void setSpeedPercent(double percent) {
    m_io.setPercentOutput(percent);
  }

  /** Stop shooter wheels. */
  public void stop() {
    m_io.stop();
  }

  /** Brief reverse to clear jams (non-blocking). */
  public void reverseBrief() {
    m_io.reverseBrief();
  }

  /** Current wheel velocity (units as provided by IO; e.g. RPM). */
  public double getVelocity() {
    return m_io.getVelocity();
  }

  /** Returns true if piece is staged and ready to fire. */
  public boolean isStaged() {
    return m_io.isStaged();
  }

  @Override
  public void periodic() {
    // Let IO do its periodic work (timers, sim integration, etc).
    m_io.periodic();

    // Publish telemetry to SmartDashboard for quick debugging.
    SmartDashboard.putNumber("Shooter/Velocity", getVelocity());
    SmartDashboard.putBoolean("Shooter/Staged", isStaged());

    // Also publish to NetworkTables so AdvantageScope (or other loggers) can capture the values.
    // AdvantageScope typically records NetworkTables entries; recording these keys will make them available.
    try {
      var nt = NetworkTableInstance.getDefault().getTable("Shooter");
      nt.getEntry("Velocity").setDouble(getVelocity());
      nt.getEntry("Staged").setBoolean(isStaged());
    } catch (Exception ignore) {
      // No-op if NetworkTables unavailable for some reason.
    }

    // TODO: If you want to register suppliers directly with AdvantageScope's API,
    // replace the NetworkTables writes above with the AdvantageScope registration calls.
  }
}
