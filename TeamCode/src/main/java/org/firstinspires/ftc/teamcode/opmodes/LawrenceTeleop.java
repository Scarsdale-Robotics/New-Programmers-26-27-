package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.HardwareRobot;
import org.firstinspires.ftc.teamcode.Teleop.DriveSubsystem;

@TeleOp(name = "Lawrence's TeleOp")
public class LawrenceTeleop extends LinearOpMode{
    @Override
    public void runOpMode() throws InterruptedException {
        //Initialization code.
        HardwareRobot robot = new HardwareRobot(hardwareMap);
        DriveSubsystem drive = new DriveSubsystem(
                robot.leftFront,
                robot.rightFront,
                robot.leftBack,
                robot.rightBack
        );
        waitForStart();
        while (opModeIsActive()) {
            //Anything in here loops until stop is pressed
//
//            //Set full power to the right
//            drive.driveRobotCentric(1, 0, 0);
//            //half power backward
//            drive.driveRobotCentric(0, -0.5, 0);
//            //quarter power turning clockwise
//            drive.driveRobotCentric(0, 0, 0.25);
//            //full power to backward left
//            drive.driveRobotCentric(-1, -1, 0);
//            //auto-clamped to 1
//            drive.driveRobotCentric(2, 0, 0);
            //gamepad1.(function) has many different options that return integers
            //example for joystick moving robot:
            //Note: stick y-axis is inverted
            drive.driveRobotCentric(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);
            //robot.s.setDirection("");
        }
    }
}