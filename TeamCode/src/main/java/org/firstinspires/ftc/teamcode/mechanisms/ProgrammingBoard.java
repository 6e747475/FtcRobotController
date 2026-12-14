package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


public class ProgrammingBoard {
    private DcMotor motor1;
    private DcMotor motor2;
    private Servo servo;

    public void init(HardwareMap hwMap) {
        motor1 = hwMap.get(DcMotor.class, "motor1");
        motor2 = hwMap.get(DcMotor.class, "motor2");
        motor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor2.setDirection(DcMotorSimple.Direction.REVERSE);
        servo = hwMap.get(Servo.class, "servo");
    }

    public void motorSpeed1(double speed) {
        motor1.setPower(speed);
    }
    public void motorSpeed2(double speed) {
        motor2.setPower(speed);
    }
    public void goServo(double figurecampos) {
        servo.setPosition(figurecampos);
    }
}
