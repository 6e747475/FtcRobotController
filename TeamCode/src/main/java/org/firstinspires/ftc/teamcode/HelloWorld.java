package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp
public class HelloWorld extends OpMode {
    @Override
    /**
     * this is called when the driver presses init
     * idk wtf does it means but ok
     */
    public void init() {

        // hello world!
        telemetry.addData("Hello", "World");
        int teamnumber = 39123;
        double motorSpeed = 6.7;
        boolean a = true;
        telemetry.addData("Team", teamnumber);
        telemetry.addData("Motor Spewd", motorSpeed);
        telemetry.addData("a", a);


        boolean b = true;
        {
            boolean c = false;
            // c is only usable in this block
        }
    }

    /**
     * this is called repeatadly or whatever its spelled
     * while opmode is playing
     */
    public static boolean turbo = false;
    @Override
    public void loop() {
        // not intentionally left blank
        //region speed thing
        /*
        double forwardSpeed = -gamepad1.left_stick_y;
        telemetry.addData("left y", gamepad1.left_stick_y);
        if(gamepad1.a) {
            telemetry.addData("a pressed", a);
        }

         */
        //endregion abc idk
        //region turbo button!!
        /*if (gamepad1.a && !turbo) {
            turbo = true;
        }
        else if (gamepad1.a) {
            turbo = false;
        }
        double forwardSpeed = -gamepad1.left_stick_y * (turbo ? 1 : 0.5);
        telemetry.addData("forward speed", forwardSpeed);
        telemetry.addData("turbo", turbo);
         */
        //endregion turbo button
    }
}