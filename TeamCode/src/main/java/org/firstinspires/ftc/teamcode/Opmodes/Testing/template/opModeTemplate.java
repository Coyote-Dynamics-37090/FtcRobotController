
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
public class opModeTemplate extends LinearOpMode {


    JoinedTelemetry joinedTelemetry = new JoinedTelemetry(
            PanelsTelemetry.INSTANCE.getFtcTelemetry(),
            telemetry);

    @Override
    public void runOpMode() {

        Robot robot = new Robot(hardwareMap, gamepad1, joinedTelemetry);

        Scheduler.reset();
        //initiate any subsystems

        //schedule any periodic functions
        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        //additional setup here:


        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {


            Scheduler.execute();
            robot.telemetry();
        }
    }
}