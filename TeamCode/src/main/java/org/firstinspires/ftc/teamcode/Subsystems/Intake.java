package org.firstinspires.ftc.teamcode.Subsystems;

import com.bylazar.telemetry.JoinedTelemetry;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.Robot;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

public class Intake {

    public final DcMotorEx intakeB;
    public final DcMotorEx intakeR;
    public final Servo ISwitcher;

    private final double INTAKE_POWER = 1;
    private final double OUTAKE_POWER = -1;

    public double SB = .22;
    public double SR = 0.71;
    public double SM = .47;

    public enum switcherSide{
        BLACK,
        RED,
        FLAT
    }
    private JoinedTelemetry telemetry;

    public switcherSide side = switcherSide.FLAT;
    //TODO: add switcher and make flat when normal intaking, one side when intake is running

    public Intake(Robot robot){
        intakeB = robot.hardwareMap.get(DcMotorEx.class,"intakeB");
        intakeR = robot.hardwareMap.get(DcMotorEx.class,"intakeR");
        ISwitcher = robot.hardwareMap.get(Servo.class,"ISwitcher");
        telemetry = robot.telemetry;
    }

    public Command intakeBIn() {
        return instant(() -> intakeB.setPower(INTAKE_POWER));
    }
    public Command intakeBOut() {
        return instant(() -> intakeB.setPower(1));
    }
    public Command intakeBOff() {
        return instant(() -> intakeB.setPower(0));
    }



    public Command intakeRIn() {
        return instant(() -> intakeR.setPower(INTAKE_POWER));
    }
    public Command intakeROut() {
        return instant(() -> intakeR.setPower(OUTAKE_POWER));
    }
    public Command intakeROff() {
        return instant(() -> intakeR.setPower(0));
    }



    public Command intakeOff() {
        return parallel(intakeROff(), intakeBOff());
    }
    public Command intakeIn() {
        return parallel(intakeRIn(), intakeBOut(),switcherMid());
    }


    public Command switcherPos(double pos){
        return instant(() -> ISwitcher.setPosition(pos));
    }


    public Command switcherBlack(){
        return instant(() -> ISwitcher.setPosition(SB));
    }
    public Command switcherRed(){
        return instant(() -> ISwitcher.setPosition(SR));
    }
    public Command switcherMid(){
        return instant(() -> ISwitcher.setPosition(SM));
    }

    public Command intakeBSide(){
        return sequential(
                intakeOff(),
                switcherBlack(),
                intakeBIn()
        );
    }

    public Command intakeRSide(){
        return sequential(
                intakeOff(),
                switcherRed(),
                intakeRIn()
        );
    }

    public Command shootIn(){
        return parallel(
                intakeRIn(),
                intakeBIn()
        );

    }


    public void init(){
        intakeB.setPower(0);
        intakeR.setPower(0);
        switcherMid().schedule();
    }

    public void telemetry(){
        telemetry.addData("switch side",side);
    }

}
