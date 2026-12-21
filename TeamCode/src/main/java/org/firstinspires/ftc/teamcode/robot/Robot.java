package org.firstinspires.ftc.teamcode.robot;

import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.pedro.Constants;

//if not using all subsystems(e.g. testing opmode for only one subsystem)
// individually call each init, periodic and telemetry

public class Robot {

    public final HardwareMap hardwareMap;
    public final Gamepad gamepad;
    public final JoinedTelemetry telemetry;
    public Drivetrain drivetrain;
    public Intake intake;
    public Shooter shooter;
    public Follower follower;
    public Turret turret;
    public final Robot robot;
    public VoltageSensor voltageSensor;
    //declare subsystems

    public Robot(HardwareMap hardwareMap, Gamepad gamepad, JoinedTelemetry telemetry){
        this.hardwareMap = hardwareMap;
        this.gamepad = gamepad;
        this.telemetry = telemetry;

        robot = this;

        follower = Constants.create(hardwareMap);
        // pass in hardware map and gamepad from opmode
        drivetrain = new Drivetrain(this, gamepad, telemetry);
        intake = new Intake(this);
        shooter = new Shooter(this,telemetry);
        turret = new Turret(this,telemetry);
        //initialize subsystems

        voltageSensor = hardwareMap.voltageSensor.iterator().next();

    }

    //init states for all subsystems
    public void init(){
        drivetrain.init();
        intake.init();
        shooter.init();
    }


    public Pose getRobotPose(){
        return follower.pose();
    }

    public double getRobotX(){
        return follower.pose().x();
    }

    public double getRobotY(){
        return follower.pose().y();
    }
    public double getRobotHeading(){
        return follower.pose().heading();
    }


    public double getVolts(){
        return voltageSensor.getVoltage();
    }
    //lowk not a very good name but I don't care
    //schedules all subsystem periodic functions
    public void periodic(){
        drivetrain.periodic().schedule();
        turret.periodic().schedule();
        shooter.periodic().schedule();
    }

    //this one is actually stuff that need to update every loop
    public void update(){
        follower.update();
        telemetry();
    }

    //telemetry for all necessary subsystems
    // placed in update so it auto updates
    public void telemetry(){
        shooter.telemetry();
        drivetrain.telemetry();
        telemetry.update();
    }
}
