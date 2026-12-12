package first.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import first.robot.config.RollerConfig;
import first.robot.subsystems.Roller;

public class RollerCommand extends Command {

    public enum Position {
        FORWARD,
        REVERSE
    }

    private Roller subsystem;
    private RollerCommand.Position pose;

    public static String rollerState = "Stopped";

    public RollerCommand(Roller subsystem, RollerCommand.Position pose) {
        this.subsystem = subsystem;
        this.pose = pose;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        switch (pose) {
            case FORWARD:
                subsystem.spin(RollerConfig.ROLLER_SPIN_SPEED);
                rollerState = "Forward";
                break;
            case REVERSE:
                subsystem.spin(-RollerConfig.ROLLER_SPIN_SPEED);
                rollerState = "Reverse";
                break;
            default:
                rollerState = "Stopped";
                break;
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.stop();
    }
}
