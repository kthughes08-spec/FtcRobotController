package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class testbench {
    private DcMotor motor;

    public void init(HardwareMap hwMAP) {
        motor = hwMAP.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void setMotorSpeed(double speed){
        motor.setPower(speed);
    }

}
