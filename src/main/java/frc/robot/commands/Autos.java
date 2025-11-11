// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.Constants.DriveConstants;
import frc.robot.subsystems.Drive.Drive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public final class Autos {
  public static Command exampleAuto(Drive subsystem) {
    return Commands.sequence(
        Commands.run(() -> subsystem.arcadeDrive(DriveConstants.kAutoForwardSpeed, 0.0), subsystem)
            .withTimeout(10.0),
        Commands.run(() -> subsystem.arcadeDrive(0.0, DriveConstants.kAutoTurnSpeed), subsystem)
            .withTimeout(DriveConstants.kAutoTurnSecondsFor90Deg),
        Commands.run(subsystem::stop, subsystem));
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
