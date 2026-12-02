
public class ArmConstants {
    public static final int canID = 7;
    public static final double gearRatio = 2.0;
    public static final boolean motorInverted = true;
    public static final int currentLimit = 35;
    public static final int voltageComp = 12;
    public static final double kP = 0.1;
    public static final double kI = 0.0;
    public static final double kD = 0.02;
    public static final double kS = 0.1;
    public static final double absEncoder0Off = 0.1;
    public static final boolean absEncoderInv = false;
    public static final double absEncoderPosConvFactor = Units.rotationsToDegrees(360)/gearRatio;
    public static final double absEncoderVeloConvFactor = Units.rotationsPerMinuteToDegreesPerSecond(360/60)/gearRatio;
}
