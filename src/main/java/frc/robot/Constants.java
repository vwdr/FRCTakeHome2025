// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  // New drive constants
  public static final class DriveConstants {
    // CAN IDs for CANSparkMax motors (adjust to match your robot)
    public static final int kLeftFrontMotorId = 1;
    public static final int kLeftRearMotorId = 2;
    public static final int kRightFrontMotorId = 3;
    public static final int kRightRearMotorId = 4;

    // Simple tuning constants (adjust on robot)
    public static final double kTeleopDriveMaxSpeed = 0.8; // scale joystick forward/back
    public static final double kTeleopTurnMaxSpeed = 0.6;  // scale joystick rotation

    // Autonomous tuning
    public static final double kAutoForwardSpeed = 0.5;
    public static final double kAutoTurnSpeed = 0.5;
    // Estimated time to turn ~90 degrees at kAutoTurnSpeed (tune on robot)
    public static final double kAutoTurnSecondsFor90Deg = 1.2;
  }

  // New elevator constants
  public static final class ElevatorConstants {
    // CAN IDs for elevator motors (adjust to match your robot)
    public static final int kElevatorLeftMotorId = 5;
    public static final int kElevatorRightMotorId = 6;

    // Speeds (positive = raise)
    public static final double kElevatorUpSpeed = 0.6;
    public static final double kElevatorDownSpeed = 0.5; // magnitude when lowering

    // Safety: max run time or limits would go here if available (not implemented)
  }

  // New Shooter constants
  public static final class ShooterConstants {
    // CAN IDs for shooter motors (adjust to match your robot)
    public static final int kShooterLeftMotorId = 7;
    public static final int kShooterRightMotorId = 8;

    // Digital input channel for staged sensor
    public static final int kShooterStagedDIO = 0;

    // Simulation / behavior tuning
    public static final double kShooterMaxRPM = 6000.0; // used in sim to convert percent->RPM
    public static final double kShooterReversePercent = -0.4; // percent to reverse briefly
    public static final double kShooterReverseSeconds = 0.25; // duration for brief reverse

    public static final double kShooterTargetPercent = 0.85; // nominal percent output for shooting
  }
}
