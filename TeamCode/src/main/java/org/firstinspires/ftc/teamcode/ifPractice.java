package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.internal.camera.delegating.DelegatingCaptureSequence;

@TeleOp
public class ifPractice extends OpMode {

    @Override
    public void init() {

    }

    @Override
    public void loop() {
        double motorSpeed = gamepad1.left_stick_y;

        if (!gamepad1.a){
            motorSpeed *= 0.5;
        }
       /* if (leftY < 0) {
            telemetry.addData("Left Stick", "is Negative");
        } else if (leftY > 0.5) {
            telemetry.addData("Left Stick", "Greater than 50%");
        } else if (leftY > 0) {
            telemetry.addData("Left Stick", "Is greater then 0");
        }
        else{
        /*
    }
        telemetry.addData("Left Stick value",leftY);
       /* boolean aButton = gamepad1.a;

        if(aButton){
            telemetry.addData("A Button","Pressed!");
        }
        else{
            telemetry.addData("A Button","NOT Pressed!");
        }
        telemetry.addData("A Button State", aButton);*/
        telemetry.addData("Left Stick", "is Positive!");
    }

}
/*
AND && - if(leftY <0.5 &&){
OR || - if (leftY < 0 || rightY < 0){
NOT ! - if (!clawClosed){
 */