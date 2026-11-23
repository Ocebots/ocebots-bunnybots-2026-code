package first.robot.config;

public class PivotConfig {
    // tune type shit type shit
    public static final double PIVOT_SUPPLY_CURRENT_LIMIT = 40.0;
    public static final double PIVOT_STATOR_CURRENT_LIMIT = 50.0;

    // Planetaries 4:1 * 5:1 * (84t / 32t) = 52.5
    public static final double PIVOT_GEAR_RATIO = 52.5;

    public static final double PIVOT_MAX_CRUISE_VELOCITY = 0.50;
    public static final double PIVOT_TARGET_ACCELERATION = 1.25;
    public static final double PIVOT_P = 24.0;
    public static final double PIVOT_I = 0;
    public static final double PIVOT_D = 0.25;
    public static final double PIVOT_S = 0.25;
    public static final double PIVOT_V = 6.3; // 0.12 * 52.5
    public static final double PIVOT_A = 0.05;

    public static final double SLOW_PIVOT_P = 12.0;
    public static final double SLOW_PIVOT_I = 0;
    public static final double SLOW_PIVOT_D = 0.15;

    // tolerance of ~2.5 degrees
    public static final double PIVOT_TOLERANCE = 0.007;

    // Set
    public static final double PIVOT_EXTEND_ROTATION = 0;
    public static final double PIVOT_RETRACT_ROTATION = 0.26;
    public static final double PIVOT_RETRACT_FOR_NEUTRAL_MODE_ROTATION = 0.22;
}
