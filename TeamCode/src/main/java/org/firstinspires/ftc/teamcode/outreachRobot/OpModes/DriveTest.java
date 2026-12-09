package org.firstinspires.ftc.teamcode.outreachRobot.OpModes;

import com.bylazar.ftcontrol.panels.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Teleop.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Teleop.HardwareRobot;
@Configurable
public class DriveTest extends LinearOpMode {
    public static double speed = 0.5;
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareRobot hr = new HardwareRobot(hardwareMap);
        DriveSubsystem ds = new DriveSubsystem(hr.leftFront, hr.rightFront, hr.leftBack, hr.rightBack);
        waitForStart();
        while (opModeIsActive()) {
            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;
            ds.driveRobotCentricReal(strafe*speed, forward*speed, turn*speed);
            telemetry.addData("Controller Sensitivity: ", speed);
            telemetry.addData("Forward: ", forward);
            telemetry.addData("Strafe:", strafe);
            telemetry.addData("Turn: ", turn);
            telemetry.update();
        }
    }
}
