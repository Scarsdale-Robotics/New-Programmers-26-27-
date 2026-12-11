
package org.firstinspires.ftc.teamcode.pushBot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.Teleop.DriveSubsystem;
import org.firstinspires.ftc.teamcode.outreachRobot.HardwareRobot;
public class pushBot_Drive extends LinearOpMode {
    public static double speed = 0.75;
    HardwareRobot hr = new HardwareRobot(hardwareMap);
    DriveSubsystem ds = new DriveSubsystem(hr.leftFront, hr.rightFront, hr.leftBack, hr.rightBack);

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
            if (gamepad1.y) {
                speed = 1;
            } else if (gamepad1.b) {
                speed = 0.75;
            } else if (gamepad1.a) {
                speed = 0.5;
            }

            ds.driveRobotCentric(
                    gamepad1.left_stick_x * speed,
                    -gamepad1.left_stick_y * speed,
                    gamepad1.right_stick_x * speed
            );
            if (gamepad1.y) {
                speed = 1;
            } else if (gamepad1.b) {
                speed = 0.75;
            } else if (gamepad1.a) {
                speed = 0.5;
            }
        }
    }
}