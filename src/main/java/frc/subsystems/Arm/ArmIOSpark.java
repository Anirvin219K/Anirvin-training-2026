public class ArmIOSpark implements ArmIO {
    private final int sparkID = 7;
    private final boolean inverted = true;
    private final int currentLimit = 35;
    private final double slot7Kp = 0.1;
    private final double slot7Ki = 0.0;
    private final double slot7Kd = 0.02;
    private final double slot7Ks = 0.1;

    private final SparkMax motor;
    private final RelativeEncoder encoder;
    private final SparkClosedLoopController controller;
    
    public ArmIOSpark(int sparkID, boolean inverted, int currentLimit) {
        motor = new SparkMax(sparkID, MotorType.kBrushless);
        encoder = motor.getEncoder();
        controller = motor.getClosedLoopController();
        SparkMaxConfig config = new SparkMaxConfig();

        config 
            .inverted(inverted)
            .idleMode(IdleMode,kBrake)
            .smartCurrentLimit(currentLimit)
            .voltageCompensation(12.0);
        config.encoder
            .positionConversionFactor(360) 
            .velocityConversionFactor(360/60)   

    }
}