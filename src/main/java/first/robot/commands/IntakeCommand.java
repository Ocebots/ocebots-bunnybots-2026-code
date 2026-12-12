package first.robot.commands;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj.Timer;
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
    private final Timer currentTimer = new Timer();
    private boolean currentLimitReached = false;

    public IntakeCommand(Intake subsystem, IntakeCommand.Position pose) {
        this.pose = pose;
        this.subsystem = subsystem;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        currentTimer.reset();
        currentTimer.stop();
        currentLimitReached = false;
        switch (pose) {
                // runs intake and stops it when it reaches a certain current draw
            case INTAKE:
                subsystem.intake(IntakeConfig.INTAKE_INTAKE_SPEED);
                intakeState = "Intaking";
                break;
                // runs intake backwards to remove stuff
            case OUTTAKE:
                subsystem.outtake(IntakeConfig.INTAKE_OUTTAKE_SPEED);
                intakeState = "Outtaking";
                break;
            default:
                intakeState = "Stopped";
                break;
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.stop(); // i wonder what this does
        intakeState = "Stopped";
    }

    @Override
    public boolean isFinished() {
        switch (pose) {
            case INTAKE:
                if (!currentLimitReached && subsystem.getCurrentDraw() >= IntakeConfig.INTAKE_CURRENT_LIMIT_STOP) {

                    currentLimitReached = true;
                    currentTimer.start();
                }

                return currentLimitReached && currentTimer.hasElapsed(1.0);

            default:
                return false;
        }
    }
}
