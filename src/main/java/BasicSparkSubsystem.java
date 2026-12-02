import com.revrobotics.PersistMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

public class BasicSparkSubsystem {
    //Constants that are normally stored in seperate Constants class.
    public final int sparkID = 0;
    private final boolean inverted = true;
    private final int currentLimit = 60;
 
    private final double slot0Kp = 0.1;
    private final double slot0Ki = 0.1;
    private final double slot0Kd = 0.1;

    private final double slot0Ks = 0.1;

    private final double slot0Kp = 0.1;
    private final double slot0Ki = 0.0;
    private final double slot0Kd = 0.0;

    private final double slot0Ks = 0.1;
    private final double slot0Kv = 0.1;

    //Actual Motoe Pragramming Objects
    private SparkMax motor;
    private SparkMaxConfig config;

    private SparkClosedLoopController controller;
    private ClosedLoopSlot closedLoopSlot = ClosedLoopSlot.kSlot0;

    private boolean isBrakeMode = true;

    public BasicSparkSubsystem() {

        motor = new SparkMax(sparkID, MotorType.kBrushless);

        controller = motor.getClosedLoopController();

        //General Config
        config 
            .inverted(inverted);
            .idleMode(IdleMode.kBrake);
            .smartCurrentLimit(currentLimit);
            .voltageCompensation(nominalVoltage:12);
        config.encoder
            .positionConversionFactor(factor:360);
            .velocityConversionFactor(360/60);
         
        config.closedLoop
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder);
            .pid(
                slot0Kp,
                slot0Ki,
                slot0Kd,
                ClosedLoopSlot.kSlot0
            );    
            .pid(
                slot1Kp,
                slot1Ki,
                slot1Kd,
                ClosedLoopSlot.kSlot1
            );

        config.closedLoop.feedForward
        .kS(slot0Ks, closedLoopSlot.kSlot0);
        .kS(slot1Ks, closedLoopSlot.kSlot1);
        .kV(slot1Kv, closedLoopSlot.kSlot1);

        config.signals
            .appliedOutputPeriodMs(periodMs:20);
            .outputCurrentPeriodMs(periodMs:100);
            .busVoltagePeriodMs(periodMs:100);
            .faultsAlwaysOn(enabled:true);
            .faultsPeriodMs(periodMs:100);
            .iAccumulationAlwaysOn(enabled:true);
            .primaryEncoderPositonAlwaysOn(enabled:true);
            .primaryEncoderPositionPeriodMs(periodMs:20);
            .primaryEncoderVelocityAlwaysOn(enabled:true);
            .primaryEncoderVelocityPeriodMs(periodMs:20);
            .warningsAlwaysOn(enabled:true);
            .warningsPeriodMs(periodMs:100);

        motor.clearFaults();
        
        motor.configure(config,ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    public BasicSparkSubsystem() {

        motor.configure(config,ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }
    
    public void runPercentOutput(double percentOutput) {
        motor.set(percentOutput);
    }

    public void runVoltage(double voltageVolts) {
        motor.setVoltage(voltageVolts);
    }

    public void runPosition(double position) {
        setPIDSlot(ClosedLoopStlot.kSlot0);

    }

    public void ruVelocity(double velocity) {
        setPIDSlot(ClosedLoopSlot.kSlot1);

    } 

    public void stop() {
        motor.stopMotor();
    }

    public void setPIDSlot(ClosedLoopSlot slot) {
        closedLoopSlot = slot;
    }

    public void setBrakeMode(boolean brake) {
        if(isBrake != brake) {
            SparkMaxConfig configuration = new SparkMaxConfig();
            configuration.idleMode(brake ? SparkMaxConfig.IdleMode.kBrake : SparkMaxConfig.IdleMode.kCoast);

            motor.comnfigure(configuration, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);

            isBrakeMode = brake;
        }
    }

    public void reset() {
        motor.clearFaults();
        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
    }


    } 
}
