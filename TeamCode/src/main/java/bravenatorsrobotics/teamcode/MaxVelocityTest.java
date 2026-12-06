package bravenatorsrobotics.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.ArrayList;

@Autonomous(name="Max Velocity Test")
public class MaxVelocityTest extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        ElapsedTime timer = new ElapsedTime();

        DcMotorEx motor = super.hardwareMap.get(DcMotorEx.class, "launcher");
        motor.setDirection(DcMotorSimple.Direction.REVERSE);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();

        double maxVelocity = Double.MIN_VALUE;
        double runningTime = 0;

        for(int i = 0; i < 10; i++) {

            if(!opModeIsActive())
                break;

            maxVelocity = Double.MIN_VALUE;

            motor.setVelocity(1025);
            timer.reset();

            int loopCounter = 0;
            double lastVelocity = 0;

            while(opModeIsActive() && timer.seconds() < 8) {

                if(loopCounter > 50) {
                    runningTime += timer.seconds();
                    break;
                }

                maxVelocity = Math.max(maxVelocity, motor.getVelocity());

                if(lastVelocity == maxVelocity) {
                    loopCounter++;
                } else {
                    loopCounter = 0;
                }

                lastVelocity = maxVelocity;

                telemetry.addData("Running Avg. Max Velocity", runningTime / i);
                telemetry.update();


            }

            motor.setPower(0.0);
            timer.reset();

            while(opModeIsActive() && timer.seconds() < 5) {}

        }




    }
}
