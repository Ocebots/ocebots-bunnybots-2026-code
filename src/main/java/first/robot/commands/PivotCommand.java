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
        RETRACT
    }

    private Pivot subsystem;
    private PivotCommand.Position pose;

    public static String pivotState = "Stopped";

    public PivotCommand(Pivot subsystem, PivotCommand.Position pose) {
        this.pose = pose;
        this.subsystem = subsystem;

        addRequirements(subsystem);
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
            default:
                break;
        }
    }

    @Override
    public void execute() {
    }

    @Override
    public boolean isFinished() {
        switch (pose) {
            case EXTEND:
                if (subsystem.atPosition(PivotConfig.PIVOT_EXTEND_ROTATION))
                    return true;
            case RETRACT:
                if (subsystem.atPosition(PivotConfig.PIVOT_RETRACT_ROTATION))
                    return true;
            default:
                return false;
        }
            
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.stop();
    }
}
