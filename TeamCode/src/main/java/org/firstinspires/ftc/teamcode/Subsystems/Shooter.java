package org.firstinspires.ftc.teamcode.Subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.robot.Robot;
import static com.pedropathing.ivy.commands.Commands.*;

import com.qualcomm.robotcore.util.Range;

@Configurable
public class Shooter {



    public final DcMotorEx shooterRight;
    public final DcMotorEx shooterLeft;
    //motor definitions



    public static double  kP = -0.000003;
    public static double  kV = -0.000193;
    public static double  kS = -0.12;
    //flywheel PID coefficients
    private double flywheelVelocity = 0;
    public static double flywheelTarget = 5200;
    //flywheel target and velocity

    private double errorTolerance = 10;
    //maximum error tolerance for flywheels

    private final double SHOOTING_SPEED = 0;

    private JoinedTelemetry telemetry;

    public Robot robot;



    //TODO: add modes for velocity: set, adjusting

    public Mode mode;
    public enum Mode{
        OFF,
        SET,
        TRACK
    }


    public Shooter(Robot robot, JoinedTelemetry telemetry){

        this.telemetry = telemetry;

        shooterRight = robot.hardwareMap.get(DcMotorEx.class,"shooterRight");
        shooterLeft = robot.hardwareMap.get(DcMotorEx.class,"shooterLeft");
        //initialize motors



        shooterRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooterLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        shooterRight.setDirection(DcMotorSimple.Direction.REVERSE);
        this.robot = robot;

        mode = Mode.OFF;
        //set motor zero power behaviors / modes
    }



    public double getErrorTolerance(){ return errorTolerance; }
    public void setErrorTolerance(double tolerance){ errorTolerance = tolerance; }
    //getters and setters for error tolerance
    public double getFlywheelVelocity(){ return flywheelVelocity; }

    public void updateFlywheelVelocity(){
        flywheelVelocity = shooterLeft.getVelocity() * (60.0/28.0);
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

        double KS = kS* Math.signum(-flywheelTarget);
        double KV = kV*-flywheelTarget;
        double KP = kP*( -flywheelTarget - currentVelocity);

        double rawPower = KS + KV + KP;

        double power = Range.clip(rawPower/robot.getVolts(),-1,1);
        shooterRight.setPower(-power);
        shooterLeft.setPower(power);
    }

    public void init(){
        shooterLeft.setPower(0);
        shooterRight.setPower(0);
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
                    shooterRight.setPower(0);
                    shooterLeft.setPower(0);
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
