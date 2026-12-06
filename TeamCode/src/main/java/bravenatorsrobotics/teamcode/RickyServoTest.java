package bravenatorsrobotics.teamcode;

import com.nickfanelli.biobuzz.AbstractTeleop;
import com.qualcomm.robotcore.hardware.Servo;

public class RickyServoTest extends AbstractTeleop {
    private Servo doorServo;
    @Override
    public void onInitialize() {
        this.doorServo = super.hardwareMap.get(Servo.class, "door");
    }

    @Override
    public void onWaitingForStart() {

    }

    private int position = 0;

    @Override
    public void onUpdate() {

        if(position == 0) {

        } else if(position == 1) {

        }

        // Each time A is pressed add to the position variable
        // position++;

        // if position > 5 -> set the position back to 0

        this.doorServo.setPosition(gamepad1.a ? 0.25 : 0.9);
        this.doorServo.setPosition(gamepad1.a ? 0. : 0.9);
        this.doorServo.setPosition(gamepad1.a ? 0.25 : 0.9);
    }

    @Override
    public void onTerminate() {

    }

    @Override
    public void onDriverGamePadEvent(int button, boolean isPressed) {

    }

    @Override
    public void onOperatorGamePadEvent(int button, boolean isPressed) {

    }
}
