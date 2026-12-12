package org.firstinspires.ftc.teamcode.Subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.util.Alliance;

import static com.pedropathing.ivy.commands.Commands.*;

@Configurable
public class Turret {

    //TODO: add more descriptive names for servos

    private final double TICK_PER_REV = 8192 * 10;
    private double errorTol = 10;
    private Servo hood1;
    private Servo hood2;
    private CRServo turret;
    //might be cr instead of normal?

    private JoinedTelemetry telemetry;



    public double currentAngle;
    public double trackAngle;

    public static double kP = 0;
    public static double kI = 0;
    public static double kD = 0;
    public static double kV = 0;
    public static double kS = 0;
    public double lastTime = 0;
    public double lastError = 0;
    public double currentTime = 0;
    public boolean isFirstLoop;



    public double  offsetAngle = 0;

    public Robot robot;
    public ElapsedTime timer;

    public static Mode mode;

    public enum Mode{
        OFF,
        TRACK,
        SET
    }


    public Turret(Robot robot, JoinedTelemetry telemetry){

        this.telemetry = telemetry;
        this.robot = robot;

        //TODO: put in actual config names
        hood1 = robot.hardwareMap.get(Servo.class, "lead1");
        hood2 = robot.hardwareMap.get(Servo.class, "lead2");
        turret = robot.hardwareMap.get(CRServo.class, "rotate");


        timer = new ElapsedTime();
        timer.reset();
        trackAngle = 0;
        currentAngle = 0;
        isFirstLoop = true;

        mode = Mode.OFF;

    }




    public void init(){
        //TODO: add starting behavior
        //might make a state change instead of an actually handling that here
    }


    public void moveLeft(){
        offsetAngle += 0.04;
    }
    public void moveRight(){
        offsetAngle -= 0.04;
    }

    
    public void setMode(Mode mode){
        Turret.mode = mode;
    }

    //HAVE TO USE ENCODER MOTOR OBJECT FOR EXTERNAL ENCODER
    public double getRawAngle(){
        return robot.intake.intakeB.getCurrentPosition() / TICK_PER_REV/ (2 * Math.PI);
    }

    public double getAngle(){
        return getRawAngle() + offsetAngle;
    }


    public void telemetry(){

    }



    public void updateTrackAngle(){
        double deltaX = (Alliance.Alliance == Alliance.alliance.RED ?
                (Alliance.left ? Alliance.redLeft.x(): Alliance.redRight.x()):
                (Alliance.left ? Alliance.blueLeft.x(): Alliance.blueRight.x())) - robot.getRobotX();

        double deltaY = (Alliance.Alliance == Alliance.alliance.RED ?
                (Alliance.left ? Alliance.redLeft.y(): Alliance.redRight.y()):
                (Alliance.left ? Alliance.blueLeft.y(): Alliance.blueRight.y())) - robot.getRobotY();

        double fieldAngle = Math.atan2(deltaY,deltaX);
        trackAngle = AngleUnit.normalizeRadians(fieldAngle - robot.getRobotHeading());

    }

    public void updatePID(){
        double dt = timer.seconds();
        timer.reset();
        currentAngle = getAngle();
        double error = trackAngle - currentAngle;

        double derivative = 0;
        if(!isFirstLoop && dt != 0){
            derivative = robot.intake.intakeB.getVelocity(AngleUnit.RADIANS)/dt;
        }

        double P = kP * error;
        double D = kD * derivative;//TODO

        double angularFF = -kV * robot.follower.velocity().omega;
        double staticFF = kS * Math.signum(error);

        double power = P + D + angularFF + staticFF;
        turret.setPower(power);



    }


    public Command periodic(){
        return infinite(() -> {

            switch (mode){
                case OFF:
                    turret.setPower(0);
                    break;
                case SET:
                    break;
                case TRACK:
                    updateTrackAngle();

                    break;
                default: mode = Mode.OFF;
            }
        });

    }
}
