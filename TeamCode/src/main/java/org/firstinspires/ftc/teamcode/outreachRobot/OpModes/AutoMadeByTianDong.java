package org.firstinspires.ftc.teamcode.outreachRobot.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Tian Dong's auto")

public class AutoMadeByTianDong extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor frontLeft = hardwareMap.get(DcMotor.class, "fl_drive");
        DcMotor frontRight = hardwareMap.get(DcMotor.class, "fr_drive");
        DcMotor backLeft = hardwareMap.get(DcMotor.class, "bl_drive");
        DcMotor backRight = hardwareMap.get(DcMotor.class, "br_drive");
        waitForStart();
        frontLeft.setPower(0.5);
        frontRight.setPower(0.5);
        backLeft.setPower(0.5);
        backRight.setPower(0.5);
        sleep(1000);
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);
    }
}
