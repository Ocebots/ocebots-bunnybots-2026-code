package first.robot.commands;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import first.robot.config.IntakeConfig;
import first.robot.config.PivotConfig;
import first.robot.subsystems.Intake;
import first.robot.subsystems.Pivot;

@Logged
public class PivotCommand extends Command {
    public enum Position {
        EXTEND,
        RETRACT,
        STOW
    }

    private Pivot subsystem;
    private Intake intake;
    private PivotCommand.Position pose;
    private Command stow;

    public static String pivotState = "Stopped";

    public PivotCommand(Pivot subsystem, PivotCommand.Position pose) {
        this(subsystem, null, pose);
    }

    public PivotCommand(Pivot subsystem, Intake intake, PivotCommand.Position pose) {
        this.pose = pose;
        this.subsystem = subsystem;
        this.intake = intake;

        addRequirements(subsystem);

        if (pose == Position.STOW) {
            if (intake == null) {
                throw new IllegalArgumentException("add an intake subsystem plz");
            }
        }
        addRequirements(intake);
        stow = Commands.sequence(
                Commands.runOnce(() -> subsystem.move(PivotConfig.PIVOT_RETRACT_ROTATION), subsystem),
                Commands.waitUntil(() -> subsystem.atPosition(PivotConfig.PIVOT_RETRACT_ROTATION)),
                Commands.run(() -> intake.outtake(IntakeConfig.INTAKE_OUTTAKE_SPEED), intake)
                        .withTimeout(0.5),
                Commands.runOnce(() -> intake.stop(), intake),
                Commands.runOnce(() -> subsystem.stop(), subsystem));
    }

    @Override
    public void initialize() {
        switch (pose) {
            case EXTEND:
                subsystem.move(PivotConfig.PIVOT_EXTEND_ROTATION);
                pivotState = "Extending";
                break;
            case RETRACT:
                subsystem.move(PivotConfig.PIVOT_RETRACT_ROTATION);
                pivotState = "Retracting";
                break;
            case STOW:
                pivotState = "Stowing";
                stow.initialize(); // run the stow sequence when on position STOW
                break;

            default:
                break;
        }
    }

    @Override
    public void execute() {
        if (pose == Position.STOW) {
            stow.execute(); // pretty straight forward
        }
    }

    @Override
    public boolean isFinished() {
        if (pose == Position.STOW) {
            return stow.isFinished();
        }

        return false;
    }

    @Override
    public void end(boolean interrupted) {
        if (pose == Position.STOW) {
            stow.end(interrupted);

            if (interrupted) {
                intake.stop();
                subsystem.stop();
            }
        }
    }
}
