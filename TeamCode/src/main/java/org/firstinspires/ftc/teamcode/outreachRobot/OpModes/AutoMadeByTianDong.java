package org.firstinspires.ftc.teamcode.outreachRobot.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Tian Dong's auto")

public class AutoMadeByTianDong extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor frontLeft = hardwareMap.get(DcMotor.class, "lfw");
        DcMotor frontRight = hardwareMap.get(DcMotor.class, "rfw");
        DcMotor backLeft = hardwareMap.get(DcMotor.class, "lbw");
        DcMotor backRight = hardwareMap.get(DcMotor.class, "rbw");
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
        //moves the robot forward at half speed for 1 second
    }
}
