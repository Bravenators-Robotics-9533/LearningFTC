package bravenatorsrobotics.teamcode;

import com.nickfanelli.biobuzz.AbstractTeleop;
import com.nickfanelli.biobuzz.drive.MecanumDrive;
import com.nickfanelli.biobuzz.teleopControls.MecanumDriveTeleopControl;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.nickfanelli.biobuzz.gamepad.FtcGamePad;

@TeleOp(name="BiobuzzTeleop", group="nickfanelli.teaching")
public class BiobuzzTeleop extends AbstractTeleop {

    private static final double LAUNCHER_VELOCITY = 1450; // rpm =

    private final MecanumDrive drive;

    private MecanumDriveTeleopControl mecanumDriveControl;

    private DcMotorEx intakeMotor;
    private DcMotorEx launcherMotor;
    private DcMotorEx secondaryIntakeMotor;
    private Servo doorServo;
    private Servo flowerServo;

    public BiobuzzTeleop() {
        this.drive = new MecanumDrive();
    }

    @Override
    public void onInitialize() {

        this.intakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake");
        this.intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.secondaryIntakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake2");

        this.launcherMotor = super.hardwareMap.get(DcMotorEx.class, "launcher");
        this.launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);


        this.drive.initializeDrive(super.hardwareMap, false, true, true, true);
        this.mecanumDriveControl = new MecanumDriveTeleopControl(this, this.drive);

        this.doorServo = super.hardwareMap.get(Servo.class, "door");
        this.flowerServo = super.hardwareMap.get(Servo.class, "flower");
    }

    @Override
    public void onWaitingForStart() {

        this.doorServo.setPosition(0.5);

    }

    @Override
    public void onUpdate() {

        this.mecanumDriveControl.update();

        // First
        if(gamepad2.dpad_down) {
            this.secondaryIntakeMotor.setPower(-1.0);
            this.intakeMotor.setPower(-1.0);
        } else if(!gamepad2.right_bumper) {
            this.secondaryIntakeMotor.setPower(0.0);
            this.intakeMotor.setPower(0.0);
        }

        if(this.gamepad2.a) {
            this.intakeMotor.setPower(1.0);
        } else {
            this.intakeMotor.setPower(0.0);
        }

        if(gamepad2.right_bumper) {
            this.launcherMotor.setVelocity(LAUNCHER_VELOCITY);
        } else {
            this.launcherMotor.setPower(0.0);
        }

        if(gamepad2.dpad_left) {
            this.secondaryIntakeMotor.setPower(1.0);
        } else {
            this.secondaryIntakeMotor.setPower(0.0);
        }

        this.doorServo.setPosition(gamepad1.a ? 0.25 : 0.5);
        this.flowerServo.setPosition(gamepad1.y ? 0.0 : 1.0 );



    }

    @Override
    public void onDriverGamePadEvent(int button, boolean isPressed) {

    }

    @Override
    public void onOperatorGamePadEvent(int button, boolean isPressed) {


    }

    @Override
    public void onTerminate() {

    }

}
