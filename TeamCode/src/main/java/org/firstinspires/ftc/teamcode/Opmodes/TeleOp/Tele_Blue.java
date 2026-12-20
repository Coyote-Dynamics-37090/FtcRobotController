
package org.firstinspires.ftc.teamcode.Opmodes.TeleOp;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.util.Alliance;


@TeleOp
public class Tele_Blue extends LinearOpMode {

    JoinedTelemetry joinedTelemetry = new JoinedTelemetry(
            PanelsTelemetry.INSTANCE.getFtcTelemetry(),
            telemetry);



    @Override
    public void runOpMode() {

        Robot robot = new Robot(hardwareMap, gamepad1,joinedTelemetry);

        Alliance.Alliance = Alliance.alliance.BLUE;

        Scheduler.reset();
        robot.init();
        robot.drivetrain.setDriveState(Drivetrain.DriveState.MANUAL);
        robot.periodic();

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();




        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {






            if(gamepad1.bWasPressed()){
                robot.intake.intakeIn().schedule();
            }
            if(gamepad1.bWasReleased()){
                robot.intake.intakeOff().schedule();
            }



            if(gamepad1.rightBumperWasPressed()){
                robot.intake.shootIn().schedule();
            }
            if(gamepad1.rightBumperWasReleased()){
                robot.intake.intakeOff().schedule();
            }


            if(gamepad1.dpadDownWasPressed()){
                robot.drivetrain.reHeading();
            }

            Scheduler.execute();
            telemetry.update();
        }
    }}
