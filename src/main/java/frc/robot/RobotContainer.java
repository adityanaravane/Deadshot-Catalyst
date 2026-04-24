// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.units.LinearVelocityUnit;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.lib.TunerConstants;
import frc.lib.catalyst.subsystems.swerve.SwerveSubsystem;

public class RobotContainer {
  private final CommandXboxController pilot = new CommandXboxController(0);



  private final SwerveSubsystem drive;


  public RobotContainer() {
    drive = createDriveSubsystem();




    configureBindings();
  }

  private void configureBindings() {
    drive.setDefaultCommand(drive.advancedDrive(
      () -> pilot.getLeftX(),
      () -> pilot.getLeftY(),
      () -> pilot.getRightX(),
      0
    ));



  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }


  public SwerveSubsystem createDriveSubsystem() {
    SwerveSubsystem driveSubsystem = new SwerveSubsystem(
      TunerConstants.createDrivetrain(), 
      TunerConstants.kSpeedAt12Volts.magnitude(),
      SwerveSubsystem.PathPlannerConfig.builder()
        .translationPID(0, 0, 0)
        .rotationPID(0, 0, 0)
        .build()
    );

    driveSubsystem.setSkewCorrectionEnabled(true);
    driveSubsystem.enableSlewRateLimiting(4, 5);


    return driveSubsystem;
  }
}
