// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import first.robot.commands.FlywheelCommand;
import first.robot.commands.HopperCommand;
import first.robot.commands.IntakeCommand;
import first.robot.subsystems.Flywheel;
import first.robot.subsystems.Hopper;
import first.robot.subsystems.Intake;

public class RobotContainer {
    private final Intake intake = new Intake();
    private final Hopper hopper = new Hopper();
    private final Flywheel flywheel = new Flywheel();

    private final CommandXboxController controller = new CommandXboxController(0); // on port 0

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // Right Bumper = Intake ON/OFF toggle
        controller
                .rightBumper()
                .toggleOnTrue(Commands.sequence(
                        new IntakeCommand(intake, IntakeCommand.Position.INTAKE),
                        new HopperCommand(hopper, intake, HopperCommand.Position.STOW)));
        // Y runs the outtake while held.
        controller
                .y()
                .whileTrue(new IntakeCommand(
                        intake, IntakeCommand.Position.OUTTAKE)); // outtaking doesn't have the current autostow btw

        controller.leftBumper().onTrue(new FlywheelCommand(flywheel, FlywheelCommand.Position.FORWARD));
        controller.x().onTrue(new FlywheelCommand(flywheel, FlywheelCommand.Position.REVERSE)); // Reverse flywheel
    }

    public Command getAutonomousCommand() {
        return null; // a put something here later
    }
}
