// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import first.robot.commands.DrivetrainCommand;
import first.robot.commands.IntakeCommand;
import first.robot.commands.PivotCommand;
import first.robot.commands.RollerCommand;
import first.robot.config.RollerConfig;
import first.robot.config.TunerConstants;
import first.robot.subsystems.CommandSwerveDrivetrain;
import first.robot.subsystems.Intake;
import first.robot.subsystems.Pivot;
import first.robot.subsystems.Roller;

@Logged
public class RobotContainer {
    private final Intake intake = new Intake();
    private final Pivot pivot = new Pivot();
    private final Roller roller = new Roller();
    private final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
    private final CommandXboxController controller = new CommandXboxController(0); // on port 0
    private final SendableChooser<Command> autoChooser;

    public RobotContainer() {

        NamedCommands.registerCommand(
                "intake",
                Commands.sequence(
                        new IntakeCommand(intake, IntakeCommand.Position.INTAKE),
                        new PivotCommand(pivot, PivotCommand.Position.RETRACT),
                        Commands.run(() -> System.out.println("Intaking"))));
        NamedCommands.registerCommand(
                "RollerPurge",
                Commands.runOnce(() -> roller.spin(RollerConfig.ROLLER_MAX_CRUISE_VELOCITY), roller)
                        .alongWith(Commands.run(() -> System.out.println("Roller Purging"))));
        autoChooser = AutoBuilder.buildAutoChooser();
        SmartDashboard.putData("Auto Mode", autoChooser);

        configureBindings();
    }

    private void configureBindings() {

        drivetrain.setDefaultCommand(new DrivetrainCommand(
                drivetrain,
                DrivetrainCommand.Position.TELEOP,
                controller::getLeftX,
                controller::getLeftY,
                controller::getRightX));

        // Right Bumper = Intake ON/OFF toggle
        controller
                .rightBumper()
                .toggleOnTrue(Commands.sequence(
                        new IntakeCommand(intake, IntakeCommand.Position.INTAKE),
                        new PivotCommand(pivot, PivotCommand.Position.RETRACT)));
        // Y runs the outtake while held.
        controller
                .y()
                .whileTrue(new IntakeCommand(
                        intake, IntakeCommand.Position.OUTTAKE)); // outtaking doesn't have the current autostow btw

        controller.leftBumper().whileTrue(new RollerCommand(roller, RollerCommand.Position.FORWARD));
        controller.x().whileTrue(new RollerCommand(roller, RollerCommand.Position.REVERSE)); // Reverse flywheel
        controller.back().onTrue(Commands.runOnce(drivetrain::zeroPigeon));
        controller.a().onTrue(Commands.runOnce(pivot::zero));
        // Right Trigger - Roller Box Thingy Intake
        controller
                .leftTrigger()
                .whileTrue(Commands.parallel(
                        new IntakeCommand(intake, IntakeCommand.Position.OUTTAKE),
                        new PivotCommand(pivot, PivotCommand.Position.RETRACT)));
    }

    public Command getAutonomousCommand() {
        return autoChooser.getSelected();
    }

    public CommandSwerveDrivetrain getDrivetrain() {
        return drivetrain;
    }
}
