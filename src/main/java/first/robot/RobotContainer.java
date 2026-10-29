// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import first.robot.commands.HopperCommand;
import first.robot.commands.IntakeCommand;
import first.robot.subsystems.Hopper;
import first.robot.subsystems.Intake;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.button.CommandNiDsXboxController;

public class RobotContainer {
  private final Intake intake = new Intake();
  private final Hopper hopper = new Hopper();

  private final CommandNiDsXboxController controller =
      new CommandNiDsXboxController(0); // on port 0

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    // fix ts
    // Right Bumper = Intake ON/OFF toggle
    controller
        .rightBumper()
        .onTrue(
            Commands.sequence(
                new IntakeCommand(intake, IntakeCommand.Position.INTAKE),
                new HopperCommand(hopper, intake, HopperCommand.Position.STOW)));

    // Back Right (y) = Reverse intake
    controller
        .y()
        .whileTrue(
            new IntakeCommand(
                intake,
                IntakeCommand.Position.OUTTAKE)); // outtaking doesn't have the current autostow btw
  }

  public Command getAutonomousCommand() {
    return null; // Put something here later
  }
}
