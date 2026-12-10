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
    protected TalonFX pivot;
    public static String pivotState = "None";

    public Pivot() {
        pivot = new TalonFX(CANMappings.PIVOT_MOTOR_ID);

        TalonFXConfiguration pivotConfig = new TalonFXConfiguration();

        pivotConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        pivotConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        pivotConfig.CurrentLimits.StatorCurrentLimit = PivotConfig.PIVOT_STATOR_CURRENT_LIMIT;

        pivotConfig.CurrentLimits.SupplyCurrentLimit = PivotConfig.PIVOT_SUPPLY_CURRENT_LIMIT;

        pivotConfig.MotionMagic.MotionMagicCruiseVelocity = PivotConfig.PIVOT_MAX_CRUISE_VELOCITY;
        pivotConfig.MotionMagic.MotionMagicAcceleration = PivotConfig.PIVOT_TARGET_ACCELERATION;

        pivotConfig.Slot0.kP = PivotConfig.PIVOT_P;
        pivotConfig.Slot0.kI = PivotConfig.PIVOT_I;
        pivotConfig.Slot0.kD = PivotConfig.PIVOT_D;
        pivotConfig.Slot0.kS = PivotConfig.PIVOT_S;
        pivotConfig.Slot0.kV = PivotConfig.PIVOT_V;
        pivotConfig.Slot0.kA = PivotConfig.PIVOT_A;

        pivotConfig.Feedback.SensorToMechanismRatio = PivotConfig.PIVOT_GEAR_RATIO;

        pivotConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        pivotConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        pivot.getConfigurator().apply(pivotConfig);
    }

    public void move(double rotation) {
        // lots o loggin
        pivot.setControl(new MotionMagicVoltage(rotation).withSlot(0));
        System.out.println(rotation);
        if (rotation == PivotConfig.PIVOT_EXTEND_ROTATION) {
            pivotState = "Move: Extending";
        } else if (rotation == PivotConfig.PIVOT_RETRACT_ROTATION) {
            pivotState = "Move: Retracting";
        } else {
            pivotState = "Move: Unknown";
        }
    }

    public void zero() {
        pivot.setPosition(0.0);
    }

    public double getPosition() {
        return pivot.getPosition().getValueAsDouble();
        // this is not like the previous method
        // (cri-26) where it would return the value from config,
        // This returns the actual current position of the pivot
        // Its similar but not the same as atPosition()
    }

    private boolean extended = false;

    public boolean isExtended() {
        return this.extended;
    }

    public void stop() {
        pivot.stopMotor();
        pivotState = "Stopped";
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
    @Logged
    public boolean atPosition(double target) {
        return Math.abs(getPosition() - target) <= PivotConfig.PIVOT_TOLERANCE;
    }
}
