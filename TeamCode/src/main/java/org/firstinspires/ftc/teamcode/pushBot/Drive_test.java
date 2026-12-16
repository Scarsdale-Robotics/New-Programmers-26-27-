package org.firstinspires.ftc.teamcode.pushBot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Teleop.DriveSubsystem;
import org.firstinspires.ftc.teamcode.outreachRobot.HardwareRobot;

@TeleOp(name = "pushBot 12/15")
public class Drive_test extends LinearOpMode {

    public static double speed = 1;
    public double driveTheta;
    public double driveSpeed;
    public double turnVelocity;
    public double gyroAngle;

    Drive_test controller;

    public void driveFieldCentricReal(double strafe, double forward, double turn, double heading) {
        controller.driveFieldCentric(strafe, forward, turn, heading);
    }

    public void driveFieldCentric(double gyroAngle, double driveSpeed, double turnVelocity, double angle) {
        driveFieldCentric(driveTheta, this.driveSpeed, this.turnVelocity, gyroAngle);
    }

    public void driveFieldCentricPowers(double strafe, double forward, double turn, double gyroAngle) {
        controller.driveFieldCentric(strafe, forward, turn, gyroAngle);
    }


    @Override
    public void runOpMode() throws InterruptedException {

        HardwareRobot hr = new HardwareRobot(hardwareMap);

        DriveSubsystem ds = new DriveSubsystem(
                hr.leftFront,
                hr.rightFront,
                hr.leftBack,
                hr.rightBack
        );

        waitForStart();

        while (opModeIsActive()) {

            ds.driveRobotCentricReal(
                    gamepad1.left_stick_x * speed,
                    -gamepad1.left_stick_y * speed,
                    gamepad1.right_stick_x * speed
            );
        }

    }
}