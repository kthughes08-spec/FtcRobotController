package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariablePractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 28026;
        double motorSpeed =0.75;
        boolean clawClosed = true;
        String name = "Luna Techs";
        int motorAngle = 90;

        telemetry. addData("team Number", teamNumber);
        telemetry. addData("motor speed", motorSpeed);
        telemetry. addData("claw closed", clawClosed);
        telemetry. addData("Name", name);
        telemetry. addData("motor angle", motorAngle);    }

    @Override
    public void loop() {

    }
}
