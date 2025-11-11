package frc.robot.subsystems.Shooter;

import frc.robot.Constants.ShooterConstants;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonFX;
import com.ctre.phoenix.motorcontrol.ControlMode;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;

public class ShooterIOTalon implements ShooterIO {
  private final WPI_TalonFX m_left = new WPI_TalonFX(ShooterConstants.kShooterLeftMotorId);
  private final WPI_TalonFX m_right = new WPI_TalonFX(ShooterConstants.kShooterRightMotorId);
  private final DigitalInput m_staged = new DigitalInput(ShooterConstants.kShooterStagedDIO);

  private double m_reverseEndTime = 0.0;
  private double m_lastPercent = 0.0;

  public ShooterIOTalon() {
    // optional factory resets/configs if needed
    // m_left.configFactoryDefault();
    // m_right.configFactoryDefault();
    m_right.setInverted(true);
  }

  @Override
  public void setPercentOutput(double percent) {
    m_lastPercent = percent;
    m_left.set(ControlMode.PercentOutput, percent);
    m_right.set(ControlMode.PercentOutput, percent);
  }

  @Override
  public void stop() {
    m_lastPercent = 0.0;
    m_left.set(ControlMode.PercentOutput, 0.0);
    m_right.set(ControlMode.PercentOutput, 0.0);
  }

  @Override
  public void reverseBrief() {
    double now = Timer.getFPGATimestamp();
    m_reverseEndTime = now + ShooterConstants.kShooterReverseSeconds;
    setPercentOutput(ShooterConstants.kShooterReversePercent);
  }

  @Override
  public double getVelocity() {
    // Returns average of Talon sensor velocities (native units per 100ms).
    // Convert externally if you need RPM. Documented here as raw Talon units.
    double lv = m_left.getSelectedSensorVelocity();
    double rv = m_right.getSelectedSensorVelocity();
    return (lv + rv) * 0.5;
  }

  @Override
  public boolean isStaged() {
    return m_staged.get();
  }

  @Override
  public void periodic() {
    double now = Timer.getFPGATimestamp();
    if (m_reverseEndTime > 0.0 && now >= m_reverseEndTime) {
      stop();
      m_reverseEndTime = 0.0;
    }
  }
}
