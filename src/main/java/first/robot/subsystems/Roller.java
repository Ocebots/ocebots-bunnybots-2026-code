package first.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import first.robot.config.CANMappings;
import first.robot.config.RollerConfig;

public class Roller extends SubsystemBase {
    protected TalonFX roller;
    public static String rollerState = "None";

    public Roller() {
        roller = new TalonFX(CANMappings.ROLLER_MOTOR_ID);

        TalonFXConfiguration rollerConfig = new TalonFXConfiguration();

        rollerConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        rollerConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        rollerConfig.CurrentLimits.StatorCurrentLimit = RollerConfig.ROLLER_STATOR_CURRENT_LIMIT;

        rollerConfig.CurrentLimits.SupplyCurrentLimit = RollerConfig.ROLLER_SUPPLY_CURRENT_LIMIT;

        rollerConfig.MotionMagic.MotionMagicCruiseVelocity = RollerConfig.ROLLER_MAX_CRUISE_VELOCITY;
        rollerConfig.MotionMagic.MotionMagicAcceleration = RollerConfig.ROLLER_TARGET_ACCELERATION;

        rollerConfig.Slot0.kP = RollerConfig.ROLLER_P;
        rollerConfig.Slot0.kI = RollerConfig.ROLLER_I;
        rollerConfig.Slot0.kD = RollerConfig.ROLLER_D;
        rollerConfig.Slot0.kS = RollerConfig.ROLLER_S;
        rollerConfig.Slot0.kV = RollerConfig.ROLLER_V;
        rollerConfig.Slot0.kA = RollerConfig.ROLLER_A;

        rollerConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        rollerConfig.Feedback.SensorToMechanismRatio = RollerConfig.ROLLER_GEAR_RATIO;

        roller.getConfigurator().apply(rollerConfig);
    }

    public void spin(double speed) {
        roller.setControl(new VoltageOut(speed));
        if (speed > 0) {
            rollerState = ("Spinning forward");
        } else if (speed < 0) {
            rollerState = ("Spinning backwards");
        } else {
            rollerState = "Not Spinning";
        }
    }

    public void zero() {
        roller.setPosition(0.0);
    }

    public void stop() {
        roller.stopMotor();
        rollerState = "Stopped";
    }
}
