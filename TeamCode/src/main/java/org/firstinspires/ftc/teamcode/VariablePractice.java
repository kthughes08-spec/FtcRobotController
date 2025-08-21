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

        telemetry. addData("team Number", teamNumber);
        telemetry. addData("motor speed", motorSpeed);
        telemetry. addData("claw closed", clawClosed);
    }

    @Override
    public void loop() {
        
    }
}
