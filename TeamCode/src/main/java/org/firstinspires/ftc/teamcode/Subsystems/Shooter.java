package org.firstinspires.ftc.teamcode.Subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.robot.Robot;
import static com.pedropathing.ivy.commands.Commands.*;

@Configurable
public class Shooter {



    public final DcMotorEx shooterRed;
    public final DcMotorEx shooterBlack;
    //motor definitions

    public static double  kP = 0;
    public static double  kV = 0;
    public static double  kS = -0.17;
    //flywheel PID coefficients
    private double flywheelVelocity = 0;
    public static double flywheelTarget = 0;
    //flywheel target and velocity

    private double errorTolerance = 10;
    //maximum error tolerance for flywheels

    private final double SHOOTING_SPEED = 0;

    private JoinedTelemetry telemetry;


    //TODO: add modes for velocity: set, adjusting

    private Mode mode = Mode.OFF;
    private enum Mode{
        OFF,
        SET,
        TRACK
    }


    public Shooter(Robot robot, JoinedTelemetry telemetry){

        this.telemetry = telemetry;

        shooterRed = robot.hardwareMap.get(DcMotorEx.class,"shooterRed");
        shooterBlack = robot.hardwareMap.get(DcMotorEx.class,"shooterBlack");
        //initialize motors

        shooterRed.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterBlack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterRed.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterBlack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        //set motor zero power behaviors / modes
    }

    public double getErrorTolerance(){ return errorTolerance; }
    public void setErrorTolerance(double tolerance){ errorTolerance = tolerance; }
    //getters and setters for error tolerance
    public double getFlywheelVelocity(){ return flywheelVelocity; }

    //flywheel velocity getter
    public void updateFlywheelVelocity(){
        flywheelVelocity = shooterBlack.getVelocity() * (60.0/28.0);
        //convert ticks per second -> rpm
    }
    //update flywheel velocity as average velocity of both motors

    public double getFlywheelTarget(){ return  flywheelTarget; }
    public void setFlywheelTarget(double target){ flywheelTarget = target; }
    //flywheel target getters/setters

    public boolean isUpToSpeed(){
        return getFlywheelVelocity() >= getFlywheelTarget() - getErrorTolerance();
    }

    public void updatePID(){
        updateFlywheelVelocity();
        double currentVelocity =getFlywheelVelocity();

        double power = ( (kP*(flywheelTarget-currentVelocity)) + (kV*flywheelTarget) + (kS* Math.signum(flywheelTarget) ));
        shooterRed.setPower(power);
        shooterBlack.setPower(power);
    }

    public void init(){
        shooterBlack.setPower(0);
        shooterRed.setPower(0);
    }

    public void telemetry(){
        telemetry.addData("velocity",getFlywheelVelocity());
        telemetry.addData("target velo", getFlywheelTarget());
    }
    public Command periodic(){
        return infinite(() -> {
            updateFlywheelVelocity();
            switch (mode){
                case OFF:
                    shooterRed.setPower(0);
                    shooterBlack.setPower(0);
                    break;
                case SET:
                    updatePID();
                    break;
                case TRACK:
                    //TODO: add odo-based velocity adjusting
                    break;
                default: mode = Mode.OFF;
            }

        });

    }
}
