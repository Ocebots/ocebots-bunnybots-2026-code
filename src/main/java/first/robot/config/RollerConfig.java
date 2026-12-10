package first.robot.config;

public class RollerConfig {
    public static final double ROLLER_SUPPLY_CURRENT_LIMIT = 35.0;
    public static final double ROLLER_STATOR_CURRENT_LIMIT = 60.0;

    public static final double ROLLER_GEAR_RATIO = 2; // 32t/16t (motor is direct drive on the 16t)

    public static final double ROLLER_MAX_CRUISE_VELOCITY = 30; // 20 rps = roller spining @ 1200rpm
    public static final double ROLLER_TARGET_ACCELERATION = 80.0;
    public static final double ROLLER_P = 0;
    public static final double ROLLER_I = 0;
    public static final double ROLLER_D = 0;
    public static final double ROLLER_S = 0;
    public static final double ROLLER_V = 0;
    public static final double ROLLER_A = 0;

    public static final double ROLLER_TOLERANCE = 1.0; // spinny spin spin

    public static final double ROLLER_SPIN_SPEED = -30;
}
