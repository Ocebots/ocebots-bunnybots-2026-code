package first.robot.commands;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule;
import com.ctre.phoenix6.swerve.SwerveRequest;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.Command;
import first.robot.config.TunerConstants;
import first.robot.subsystems.CommandSwerveDrivetrain;
import java.util.function.DoubleSupplier;

import javax.naming.spi.DirObjectFactory;

@Logged
public class DrivetrainCommand extends Command {
    public static enum Position {
        TELEOP
    }

    private CommandSwerveDrivetrain subsystem;
    private DrivetrainCommand.Position pose;
    private DoubleSupplier leftY;
    private DoubleSupplier leftX;
    private DoubleSupplier rightX;
    public static String drivetrainState = "Stopped";

    private final double MaxSpeed =
            TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top speed
    private final double MaxAngularRate =
            RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second max angular velocity
    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.25)
            .withRotationalDeadband(MaxAngularRate * 0.25) // Add a 10% deadband
            .withDriveRequestType(
                    SwerveModule.DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors

    SwerveModuleState[] states = {
        new SwerveModuleState(0, Rotation2d.fromDegrees(45)),
        new SwerveModuleState(0, Rotation2d.fromDegrees(135)),
        new SwerveModuleState(0, Rotation2d.fromDegrees(315)),
        new SwerveModuleState(0, Rotation2d.fromDegrees(225))
    };
    private final SwerveRequest.SwerveDriveBrake brakeRequest = new SwerveRequest.SwerveDriveBrake();

    public DrivetrainCommand(
            CommandSwerveDrivetrain subsystem,
            DrivetrainCommand.Position pose,
            DoubleSupplier leftX,
            DoubleSupplier leftY,
            DoubleSupplier rightX) {
        this.pose = pose;
        this.subsystem = subsystem;
        this.leftX = leftX;
        this.leftY = leftY;
        this.rightX = rightX;

        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        switch (pose) {
            case TELEOP:
                subsystem.setControl(drive.withVelocityX(
                                -leftY.getAsDouble() * MaxSpeed) // Drive forward with negative Y (forward)
                        .withVelocityY(-leftX.getAsDouble() * MaxSpeed) // Drive left with negative X
                        .withRotationalRate(
                                -rightX.getAsDouble() * MaxAngularRate)); // Drive counterclockwise with negative X
                drivetrainState = "Teleop Drive";
                break;
            default:
                drivetrainState = "Stopped";
                break;
        }
    }

    @Override
    public void end(boolean interrupted) {}

    @Override
    public boolean isFinished() {
        return false;
    }
}
