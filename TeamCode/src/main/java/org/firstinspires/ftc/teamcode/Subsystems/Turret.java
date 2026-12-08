package org.firstinspires.ftc.teamcode.Subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.Robot;
import static com.pedropathing.ivy.commands.Commands.*;

@Configurable
public class Turret {

    //TODO: add more descriptive names for servos
    private Servo lead1;
    private Servo lead2;
    private CRServo turret;
    //might be cr instead of normal?
    public AnalogInput armEncoder;

    private JoinedTelemetry telemetry;

    public double currentAngle;
    public double targetAngle;

    public static double kP = 0;
    public static double kI = 0;
    public static  double kD = 0;

    public enum Mode{
        OFF,
        TRACK,
        SET
    }
    private Mode mode = Mode.OFF;
    public Turret(Robot robot, JoinedTelemetry telemetry){

        //TODO: put in actual config names
        lead1 = robot.hardwareMap.get(Servo.class, "lead1");
        lead2 = robot.hardwareMap.get(Servo.class, "lead2");
        turret = robot.hardwareMap.get(CRServo.class, "rotate");
        armEncoder = robot.hardwareMap.get(AnalogInput.class,"placeholder");

    }


    public void init(){
        //TODO: add starting behavior
        //might make a state instead of an init function
    }


    public void telemetry(){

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
                    break;
                default: mode = Mode.OFF;
            }
        });

    }
}
