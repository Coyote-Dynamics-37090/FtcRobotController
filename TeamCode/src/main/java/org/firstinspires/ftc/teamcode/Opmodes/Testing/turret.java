
package org.firstinspires.ftc.teamcode.Opmodes.Testing;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.robot.Robot;


@TeleOp(group = "Testing")
public class turret extends LinearOpMode {

    JoinedTelemetry joinedTelemetry = new JoinedTelemetry(
            PanelsTelemetry.INSTANCE.getFtcTelemetry(),
            telemetry);



    @Override
    public void runOpMode() {

        Robot robot = new Robot(hardwareMap, gamepad1,joinedTelemetry);

        Scheduler.reset();
        robot.drivetrain.init();
        robot.drivetrain.periodic().schedule();

        robot.turret.setMode(Turret.Mode.TRACK);

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        robot.follower.setPose(new Pose(0,0,0));


        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {


            if(gamepad1.dpadDownWasPressed()){
                robot.drivetrain.reHeading();
            }

            robot.drivetrain.telemetry();
            joinedTelemetry.addData("pose", robot.getRobotPose());

            Scheduler.execute();
            joinedTelemetry.update();
        }
    }}
