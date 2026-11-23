package first.robot.config;

public class IntakeConfig {
    public static final double INTAKE_STATOR_CURRENT_LIMIT = 40;
    public static final double INTAKE_SUPPLY_CURRENT_LIMIT = 35;
    public static final double INTAKE_GEAR_RATIO = 2; // I think? the cad is missing a belt sprocket what ever thingy

    // Set
    public static final double INTAKE_INTAKE_SPEED = 2;

    public static final double INTAKE_OUTTAKE_SPEED = 1;

    public static final double INTAKE_CURRENT_LIMIT_STOP =
            39; // Toggle stow right before cutoff this needs tuning but i tink it will work :D
}
