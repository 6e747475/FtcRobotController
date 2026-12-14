package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class OpModeABC extends OpMode {
    ProgrammingBoard board = new ProgrammingBoard();
    @Override
    public void init() {
        board.init(hardwareMap);
    }
    @Override
    public void loop() {
        double mSpeed1 = -gamepad1.left_stick_y;
        double mSpeed2 = -gamepad1.right_stick_y
        board.motorSpeed1(mSpeed1);
        board.motorSpeed2(mSpeed2);
        telemetry.addData("speed", mSpeed1);
        telemetry.addData("speed2", mSpeed2);
        if (gamepad1.a) {
            board.goServo(1.0);
        }
        else if (gamepad1.b) {
            board.goServo(0.0);
        }
    }

}
