// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import edu.wpi.first.epilogue.Epilogue;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructPublisher;
import edu.wpi.first.wpilibj.DataLogManager;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import first.robot.commands.DrivetrainCommand;
import first.robot.commands.IntakeCommand;
import first.robot.commands.PivotCommand;
import first.robot.commands.RollerCommand;
import first.robot.subsystems.CommandSwerveDrivetrain;

@Logged
public class Robot extends TimedRobot {

    private Command autonomousCommand;
    private Pose2d robotPose = new Pose2d();
    private final RobotContainer robotContainer;
    private final CommandSwerveDrivetrain drivetrain;
    StructPublisher<Pose2d> publisher = NetworkTableInstance.getDefault()
            .getStructTopic("Robot Pose", Pose2d.struct)
            .publish();
    Field2d field = new Field2d();

    public Robot() {
        robotContainer = new RobotContainer();
        drivetrain = robotContainer.getDrivetrain();
        Epilogue.bind(this);
        DataLogManager.start();
        DriverStation.startDataLog(DataLogManager.getLog());
    }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
        SmartDashboard.putString("Roller State", RollerCommand.rollerState);
        SmartDashboard.putString("Drivetrain State", DrivetrainCommand.drivetrainState);
        SmartDashboard.putString("Pivot State", PivotCommand.pivotState);
        SmartDashboard.putString("Intake State", IntakeCommand.intakeState);
        SmartDashboard.putNumber(
                "Gyro YAW", drivetrain.getPigeon2().getRotation2d().getDegrees());
        robotPose = drivetrain.getState().Pose;
        publisher.set(robotPose);
        field.setRobotPose(robotPose);
        SmartDashboard.putData("Field", field);
    }

    @Override
    public void disabledInit() {}

    @Override
    public void disabledPeriodic() {}

    @Override
    public void autonomousInit() {
        autonomousCommand = robotContainer.getAutonomousCommand();

        if (autonomousCommand != null) {
            CommandScheduler.getInstance().schedule(autonomousCommand);
        }
    }

    @Override
    public void autonomousPeriodic() {}

    @Override
    public void teleopInit() {
        if (autonomousCommand != null) {
            autonomousCommand.cancel();
        }
    }

    @Override
    public void teleopPeriodic() {}
    /** This function is called once when the robot is first started up. */
    @Override
    public void simulationInit() {}

    /** This function is called periodically whilst in simulation. */
    @Override
    public void simulationPeriodic() {}
}
