
package org.firstinspires.ftc.teamcode.Opmodes.Testing;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.Robot;


@TeleOp(group = "Testing")
public class shooter extends LinearOpMode {


    JoinedTelemetry joinedTelemetry = new JoinedTelemetry(
            PanelsTelemetry.INSTANCE.getFtcTelemetry(),
            telemetry);

    @Override
    public void runOpMode() {

        Robot robot = new Robot(hardwareMap, gamepad1, joinedTelemetry);

        Scheduler.reset();
        robot.shooter.init();
        robot.intake.init();
        robot.drivetrain.init();

        robot.shooter.periodic().schedule();
        robot.drivetrain.periodic().schedule();
        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        robot.shooter.mode = Shooter.Mode.SET;
        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            if (gamepad1.rightBumperWasPressed()) {
                robot.intake.side = Intake.switcherSide.BLACK;
                robot.intake.intakeBIn().schedule();
            }
            if (gamepad1.rightBumperWasReleased()) {
                robot.intake.intakeOff().schedule();

            }

            if (gamepad1.leftBumperWasPressed()) {
                robot.intake.side = Intake.switcherSide.RED;
                robot.intake.intakeRIn().schedule();
            }
            if (gamepad1.leftBumperWasReleased()) {
                robot.intake.intakeOff().schedule();

            }

            if(gamepad1.b){
                robot.intake.switcherMid().schedule();
                robot.intake.intakeBOut().schedule();
                robot.intake.intakeROut().schedule();
            } else if(gamepad1.bWasReleased()) {
                robot.intake.intakeOff().schedule();
            }

            if(gamepad1.dpadDownWasPressed()){
                robot.drivetrain.reHeading();
            }
            if(gamepad1.x){
                if(robot.intake.side == Intake.switcherSide.RED){
                    robot.intake.switcherRed().schedule();
                } else {
                    robot.intake.switcherBlack().schedule();
                }
            } else {
                robot.intake.switcherMid().schedule();
            }

            Scheduler.execute();
            robot.telemetry();


        }
    }
}