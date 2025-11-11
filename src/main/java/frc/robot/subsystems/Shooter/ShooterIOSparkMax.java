package frc.robot.subsystems.Shooter;

import frc.robot.Constants.ShooterConstants;

import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkMaxLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;

public class ShooterIOSparkMax implements ShooterIO {
  private final CANSparkMax m_left = new CANSparkMax(ShooterConstants.kShooterLeftMotorId, MotorType.kBrushless);
  private final CANSparkMax m_right = new CANSparkMax(ShooterConstants.kShooterRightMotorId, MotorType.kBrushless);
  private final RelativeEncoder m_leftEnc = m_left.getEncoder();
  private final RelativeEncoder m_rightEnc = m_right.getEncoder();
  private final DigitalInput m_staged = new DigitalInput(ShooterConstants.kShooterStagedDIO);

  private double m_reverseEndTime = 0.0;
  private double m_lastPercent = 0.0;

  public ShooterIOSparkMax() {
    m_left.restoreFactoryDefaults();
    m_right.restoreFactoryDefaults();
    // invert as necessary
    m_right.setInverted(true);
  }

  @Override
  public void setPercentOutput(double percent) {
    m_lastPercent = percent;
    m_left.set(percent);
    m_right.set(percent);
  }

  @Override
  public void stop() {
    m_lastPercent = 0.0;
    m_left.set(0.0);
    m_right.set(0.0);
  }

  @Override
  public void reverseBrief() {
    double now = Timer.getFPGATimestamp();
    m_reverseEndTime = now + ShooterConstants.kShooterReverseSeconds;
    setPercentOutput(ShooterConstants.kShooterReversePercent);
  }

  @Override
  public double getVelocity() {
    // Return average RPM from the REV encoders
    return (m_leftEnc.getVelocity() + m_rightEnc.getVelocity()) * 0.5;
  }

  @Override
  public boolean isStaged() {
    // DigitalInput returns true when circuit is closed; invert if your sensor is NO/NC
    return m_staged.get();
  }

  @Override
  public void periodic() {
    // handle timed reverse
    double now = Timer.getFPGATimestamp();
    if (m_reverseEndTime > 0.0 && now >= m_reverseEndTime) {
      stop();
      m_reverseEndTime = 0.0;
    }
  }
}
