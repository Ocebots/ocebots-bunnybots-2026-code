package first.robot.commands;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import first.robot.config.HopperConfig;
import first.robot.config.IntakeConfig;
import first.robot.subsystems.Hopper;
import first.robot.subsystems.Intake;

@Logged
public class HopperCommand extends Command {
    public enum Position {
        EXTEND,
        RETRACT,
        STOW
    }

    private Hopper subsystem;
    private Intake intake;
    private HopperCommand.Position pose;
    private Command stow;

    public HopperCommand(Hopper subsystem, HopperCommand.Position pose) {
        this(subsystem, null, pose);
    }

    public HopperCommand(Hopper subsystem, Intake intake, HopperCommand.Position pose) {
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
                Commands.runOnce(() -> subsystem.move(HopperConfig.HOPPER_RETRACT_ROTATION), subsystem),
                Commands.waitUntil(() -> subsystem.atPosition(HopperConfig.HOPPER_RETRACT_ROTATION)),
                Commands.run(() -> intake.outtake(IntakeConfig.INTAKE_OUTTAKE_SPEED), intake)
                        .withTimeout(0.5),
                Commands.runOnce(() -> intake.stop(), intake),
                Commands.runOnce(() -> subsystem.stop(), subsystem));
    }

    @Override
    public void initialize() {
        switch (pose) {
            case EXTEND:
                subsystem.move(HopperConfig.HOPPER_EXTEND_ROTATION);
                break;
            case RETRACT:
                subsystem.move(HopperConfig.HOPPER_RETRACT_ROTATION);
                break;
            case STOW:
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
