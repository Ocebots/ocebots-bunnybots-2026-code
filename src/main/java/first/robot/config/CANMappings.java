package first.robot.config;

import com.ctre.phoenix6.CANBus;

public class CANMappings {

  public static final CANBus sim = new CANBus("sim");
  public static final CANBus mainCANBus = new CANBus("main");
  // TEMP!!!!! FIX PLZ >:(

  public static final int INTAKE_MOTOR_ID = 0;

  public static final int HOPPER_MOTOR_ID = 1;
}
