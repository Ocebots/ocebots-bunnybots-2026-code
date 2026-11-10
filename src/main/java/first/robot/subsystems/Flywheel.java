package first.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.config.CANMappings;
import first.robot.config.FlywheelConfig;


public class Flywheel extends SubsystemBase {
    protected TalonFX flywheel;
    public static String flywheelState = "None";

    public Flywheel() {
        flywheel = new TalonFX(CANMappings.FLYWHEEL_MOTOR_ID);

        TalonFXConfiguration flywheelConfig = new TalonFXConfiguration();

        flywheelConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        flywheelConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        flywheelConfig.CurrentLimits.StatorCurrentLimit = FlywheelConfig.FLYWHEEL_STATOR_CURRENT_LIMIT;

        flywheelConfig.CurrentLimits.SupplyCurrentLimit = FlywheelConfig.FLYWHEEL_SUPPLY_CURRENT_LIMIT;

        flywheelConfig.MotionMagic.MotionMagicCruiseVelocity = FlywheelConfig.FLYWHEEL_MAX_CRUISE_VELOCITY;
        flywheelConfig.MotionMagic.MotionMagicAcceleration = FlywheelConfig.FLYWHEEL_TARGET_ACCELERATION;

        flywheelConfig.Slot0.kP = FlywheelConfig.FLYWHEEL_P;
        flywheelConfig.Slot0.kI = FlywheelConfig.FLYWHEEL_I;
        flywheelConfig.Slot0.kD = FlywheelConfig.FLYWHEEL_D;
        flywheelConfig.Slot0.kS = FlywheelConfig.FLYWHEEL_S;
        flywheelConfig.Slot0.kV = FlywheelConfig.FLYWHEEL_V;
        flywheelConfig.Slot0.kA = FlywheelConfig.FLYWHEEL_A;

        flywheelConfig.Feedback.SensorToMechanismRatio = FlywheelConfig.FLYWHEEL_GEAR_RATIO;
    }
}
