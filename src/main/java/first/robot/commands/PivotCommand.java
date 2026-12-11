package first.robot.commands;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.Command;
import first.robot.config.PivotConfig;
import first.robot.subsystems.Pivot;

@Logged
public class PivotCommand extends Command {
    public enum Position {
        EXTEND,
        RETRACT,
        INTAKE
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
            case INTAKE:
                subsystem.move(PivotConfig.PIVOT_INTAKE_ROTATION);
                pivotState = "Intaking";
                break;
            default:
                break;
        }
    }

    @Override
    public void execute() {}

    @Override
    public boolean isFinished() {
        switch (pose) {
            case EXTEND:
                return subsystem.atPosition(PivotConfig.PIVOT_EXTEND_ROTATION);
            case RETRACT:
                 return subsystem.atPosition(PivotConfig.PIVOT_RETRACT_ROTATION);
            case INTAKE:
                return subsystem.atPosition(PivotConfig.PIVOT_INTAKE_ROTATION);
            default:
                return false;
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.stop();
    }
}
