
package org.firstinspires.ftc.teamcode.pushBot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Teleop.DriveSubsystem;
import org.firstinspires.ftc.teamcode.outreachRobot.HardwareRobot;

public class pushBot_Drive extends LinearOpMode {

    public static double speed = 0.5;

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

            if (gamepad1.right_stick_y == -1) {
                speed += 0.1;
            } else if (gamepad1.right_stick_y == 1){
                speed += 0.1;
            }

            ds.driveFieldCentricReal(
                    gamepad1.left_stick_x * speed,
                    -gamepad1.left_stick_y * speed,
                    gamepad1.right_stick_x * speed,
                    hr.pinpoint.getHeading(AngleUnit.DEGREES)
            );
        }
    }
}
