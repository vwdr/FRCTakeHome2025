package frc.robot.subsystems.Elevator;

import frc.robot.Constants.ElevatorConstants;
import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkMaxLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ElevatorSubsystem extends SubsystemBase {
  private final CANSparkMax m_left =
      new CANSparkMax(ElevatorConstants.kElevatorLeftMotorId, MotorType.kBrushless);
  private final CANSparkMax m_right =
      new CANSparkMax(ElevatorConstants.kElevatorRightMotorId, MotorType.kBrushless);

  public ElevatorSubsystem() {
    m_left.restoreFactoryDefaults();
    m_right.restoreFactoryDefaults();
    // invert one side if needed by wiring
    // m_right.setInverted(true);
  }

  /** Set raw speed (-1..1). Positive raises, negative lowers. */
  public void setSpeed(double speed) {
    m_left.set(speed);
    m_right.set(speed);
  }

  /** Convenience: raise at configured speed. */
  public void raise() {
    setSpeed(ElevatorConstants.kElevatorUpSpeed);
  }

  /** Convenience: lower at configured speed (uses negative). */
  public void lower() {
    setSpeed(-ElevatorConstants.kElevatorDownSpeed);
  }

  /** Stop elevator motors. */
  public void stop() {
    setSpeed(0.0);
  }
}
