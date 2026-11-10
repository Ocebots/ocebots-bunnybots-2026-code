package first.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import first.robot.config.FlywheelConfig;
import first.robot.subsystems.Flywheel;

public class FlywheelCommand extends Command {

    public enum Position {
        FORWARD,
        REVERSE
    }

    private Flywheel subsystem;
    private FlywheelCommand.Position pose;

    public FlywheelCommand(Flywheel subsystem, FlywheelCommand.Position pose) {
        this.subsystem = subsystem;
        this.pose = pose;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        switch (pose) {
            case FORWARD:
                subsystem.spin(FlywheelConfig.FLYWHEEL_MAX_CRUISE_VELOCITY * FlywheelConfig.FLYWHEEL_SPEED_FACTOR);
                break;
            case REVERSE:
                subsystem.spin(-FlywheelConfig.FLYWHEEL_MAX_CRUISE_VELOCITY * FlywheelConfig.FLYWHEEL_SPEED_FACTOR);
            default:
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
