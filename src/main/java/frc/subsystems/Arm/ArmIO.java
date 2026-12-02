package frc.robot.subsystems.Arm.ArmIO;

public interface ArmIO {
    public record ArmIOData(
        boolean isConnected,
        Angle position,
        AngularVelocity velocity,
        Voltage appliedVoltage,
        Current current,
        Temperature temperature,
        ){}
        @AutoLog
        public class ArmIOInputs{ 
            public ArmConstants constants = new ArmConstants();
            public ArmIOData inputs = new ArmIOData(
                false, 
                null, 
                null, 
                null, 
                null,
                null
            );
        }

        public static void updateInputs(ArmIOInputs inputs);

        public static void runPercentPower(double percentPower);

        public static void runVoltage(Voltage appliedVoltage);

        public static void runPosition(Angle position);
            
        public static void stop();
            
        public static void setClosedLoopSlot();

        public static void setPID(
            double kP,
            double kI,
            double kD
        );

        public static void setkS(double kS);
        
        public static void setBrakeMode();

        public static void reset();
     {

    }
}
