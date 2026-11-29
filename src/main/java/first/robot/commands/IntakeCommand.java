package first.robot.commands;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.Command;
import first.robot.config.IntakeConfig;
import first.robot.subsystems.Intake;

@Logged
public class IntakeCommand extends Command {
    public static enum Position {
        INTAKE,
        OUTTAKE
    }

    private Intake subsystem;
    private IntakeCommand.Position pose;

    public static String intakeState = "Stopped";

    public IntakeCommand(Intake subsystem, IntakeCommand.Position pose) {
        this.pose = pose;
        this.subsystem = subsystem;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        switch (pose) {
                // runs intake and stops it when it reaches a certain current draw
            case INTAKE:
                subsystem.intake(IntakeConfig.INTAKE_INTAKE_SPEED);
                intakeState = "Outtaking";
                break;
                // runs intake backwards to remove stuff
            case OUTTAKE:
                subsystem.outtake(IntakeConfig.INTAKE_OUTTAKE_SPEED);
                intakeState = "Outtaking";
                break;
            default:
                break;
        }
    }

    @Override
    public void end(boolean interupted) {
        subsystem.stop(); // i wonder what this does
    }

    @Override
    public boolean isFinished() {
        // if the pose is intake return current draw >= current stopper
        if (pose == Position.INTAKE) {
            return subsystem.getCurrentDraw() >= IntakeConfig.INTAKE_CURRENT_LIMIT_STOP;
        } else {
            // return false and continue movin
            return false;
        }
    }
}
