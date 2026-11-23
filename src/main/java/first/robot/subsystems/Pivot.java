package first.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import first.robot.config.CANMappings;
import first.robot.config.PivotConfig;

@Logged
public class Pivot extends SubsystemBase {
    protected TalonFX hopper;
    public static String hopperState = "None";

    public Pivot() {
        hopper = new TalonFX(CANMappings.PIVOT_MOTOR_ID);

        TalonFXConfiguration hopperConfig = new TalonFXConfiguration();

        hopperConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        hopperConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        hopperConfig.CurrentLimits.StatorCurrentLimit = PivotConfig.PIVOT_STATOR_CURRENT_LIMIT;

        hopperConfig.CurrentLimits.SupplyCurrentLimit = PivotConfig.PIVOT_SUPPLY_CURRENT_LIMIT;

        hopperConfig.MotionMagic.MotionMagicCruiseVelocity = PivotConfig.PIVOT_MAX_CRUISE_VELOCITY;
        hopperConfig.MotionMagic.MotionMagicAcceleration = PivotConfig.PIVOT_TARGET_ACCELERATION;

        hopperConfig.Slot0.kP = PivotConfig.PIVOT_P;
        hopperConfig.Slot0.kI = PivotConfig.PIVOT_I;
        hopperConfig.Slot0.kD = PivotConfig.PIVOT_D;
        hopperConfig.Slot0.kS = PivotConfig.PIVOT_S;
        hopperConfig.Slot0.kV = PivotConfig.PIVOT_V;
        hopperConfig.Slot0.kA = PivotConfig.PIVOT_A;

        hopperConfig.Feedback.SensorToMechanismRatio = PivotConfig.PIVOT_GEAR_RATIO;

        hopperConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        hopperConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        hopper.getConfigurator().apply(hopperConfig);
    }

    public void move(double rotation) {
        // lots o loggin
        hopper.setControl(new MotionMagicVoltage(rotation).withSlot(0));
        if (rotation == PivotConfig.PIVOT_EXTEND_ROTATION) {
            hopperState = "Move: Extending";
        } else if (rotation == PivotConfig.PIVOT_RETRACT_ROTATION) {
            hopperState = "Move: Retracting";
        } else {
            hopperState = "Move: Unknown";
        }
    }

    public void zero() {
        hopper.setPosition(0.0);
    }

    public double getPosition() {
        return hopper.getPosition().getValueAsDouble();
        // this is not like the previous method
        // (cri-26) where it would return the value from config,
        // This returns the actual current position of the hopper
        // Its similar but not the same as atPosition()
    }

    private boolean extended = false;

    public boolean isExtended() {
        return this.extended;
    }

    public void stop() {
        hopper.stopMotor();
        hopperState = "Stopped";
    }

    public void toggleExtend() {
        if (extended) {
            move(PivotConfig.PIVOT_RETRACT_ROTATION);
            extended = false;
        } else {
            move(PivotConfig.PIVOT_EXTEND_ROTATION);
            extended = true;
        }
    }

    public boolean atPosition(double target) {
        return Math.abs(getPosition() - Math.abs(target)) <= PivotConfig.PIVOT_TOLERANCE;
    }

    public boolean isRetractedByPosition() {
        return getPosition() < PivotConfig.PIVOT_RETRACT_FOR_NEUTRAL_MODE_ROTATION;
    }
}
