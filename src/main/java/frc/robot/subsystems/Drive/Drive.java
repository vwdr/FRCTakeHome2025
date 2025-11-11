// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Drive;

import frc.robot.Constants.DriveConstants;
import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkMaxLowLevel.MotorType;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drive extends SubsystemBase {
  // Drive motors
  private final CANSparkMax m_leftFront = new CANSparkMax(DriveConstants.kLeftFrontMotorId, MotorType.kBrushless);
  private final CANSparkMax m_leftRear = new CANSparkMax(DriveConstants.kLeftRearMotorId, MotorType.kBrushless);
  private final CANSparkMax m_rightFront = new CANSparkMax(DriveConstants.kRightFrontMotorId, MotorType.kBrushless);
  private final CANSparkMax m_rightRear = new CANSparkMax(DriveConstants.kRightRearMotorId, MotorType.kBrushless);

  private final MotorControllerGroup m_leftGroup = new MotorControllerGroup(m_leftFront, m_leftRear);
  private final MotorControllerGroup m_rightGroup = new MotorControllerGroup(m_rightFront, m_rightRear);

  private final DifferentialDrive m_drive = new DifferentialDrive(m_leftGroup, m_rightGroup);

  /** Creates a new ExampleSubsystem. */
  public Drive() {
    // Optional: restore factory defaults and invert right side if necessary
    m_leftFront.restoreFactoryDefaults();
    m_leftRear.restoreFactoryDefaults();
    m_rightFront.restoreFactoryDefaults();
    m_rightRear.restoreFactoryDefaults();

    // Typical drivetrain: right motors inverted
    m_rightFront.setInverted(true);
    m_rightRear.setInverted(true);
  }

  /**
   * Arcade drive for teleop and commands.
   * fwd: forward/backward (-1..1), rot: rotation (-1..1)
   */
  public void arcadeDrive(double fwd, double rot) {
    double forward = fwd * DriveConstants.kTeleopDriveMaxSpeed;
    double rotation = rot * DriveConstants.kTeleopTurnMaxSpeed;
    m_drive.arcadeDrive(forward, rotation);
  }

  /** Stop the drivetrain. */
  public void stop() {
    m_drive.stopMotor();
  }

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
