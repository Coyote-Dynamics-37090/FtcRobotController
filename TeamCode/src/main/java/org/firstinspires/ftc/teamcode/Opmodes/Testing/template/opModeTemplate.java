
package org.firstinspires.ftc.teamcode.Opmodes.Testing.template;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.Robot;


@Disabled
//TODO: REMEMBER TO REMOVE THIS FOR ACTUAL OPMODES
public class opModeTemplate extends LinearOpMode {


    JoinedTelemetry joinedTelemetry = new JoinedTelemetry(
            PanelsTelemetry.INSTANCE.getFtcTelemetry(),
            telemetry);

    @Override
    public void runOpMode() {

        //for testing opmodes, only initiate the subsystems you want to use
        //use robot.periodic for all subsystems

        Robot robot = new Robot(hardwareMap, gamepad1, joinedTelemetry);

        //set starting pose for follower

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
            robot.follower.update();

            //add additonal telemetry here
            //robot.telemetry updates both panels and normal telemetry so don't call update
            //make sure to call joinedTelemetry,not telemetry unless changed

            robot.telemetry();
        }
    }
}