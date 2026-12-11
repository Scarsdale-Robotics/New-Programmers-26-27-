package org.firstinspires.ftc.teamcode.TeleOps;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.DriveSubsystem;
import org.firstinspires.ftc.teamcode.HardwareRobot;

@TeleOp(name = "TeleOp 9/22")
public class HenryTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareRobot hardwareRobot = new HardwareRobot(hardwareMap);
        DriveSubsystem drive = new DriveSubsystem(hardwareRobot);
        waitForStart();
        while (opModeIsActive()){
            double strafe = gamepad1.right_stick_x;
            double turn = gamepad1.left_stick_x;
            double forward = -gamepad1.left_stick_y;
            drive.driveRobotCentric(strafe, forward, turn);
        }
    }
}
