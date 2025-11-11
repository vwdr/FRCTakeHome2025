package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.subsystems.Elevator.ElevatorSubsystem;

public class LowerElevator extends CommandBase {
  private final ElevatorSubsystem m_elevator;

  public LowerElevator(ElevatorSubsystem elevator) {
    m_elevator = elevator;
    addRequirements(elevator);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_elevator.lower();
  }

  @Override
  public void end(boolean interrupted) {
    m_elevator.stop();
  }

  @Override
  public boolean isFinished() {
    return false; // run until interrupted (button release)
  }
}
