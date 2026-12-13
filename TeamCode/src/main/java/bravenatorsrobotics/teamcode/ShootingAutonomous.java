package bravenatorsrobotics.teamcode;

import com.nickfanelli.biobuzz.AbstractAutonomous;
import com.nickfanelli.biobuzz.drive.AutonomousMecanumDrive;
import com.nickfanelli.biobuzz.drive.TurnDirection;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name="Shooting Autonomous", group="nickfanelli.teaching")
public class ShootingAutonomous extends AbstractAutonomous {

    private static final double LAUNCHER_VELOCITY = 1362; // rpm

    private AutonomousMecanumDrive drive;

    private DcMotorEx intakeMotor;
    private DcMotorEx secondaryIntakeMotor;

    private DcMotorEx launcherMotor;

    private Servo doorServo;
    private Servo flowerServo;

    @Override
    public void onInitialize() {
        this.drive = new AutonomousMecanumDrive(this);
        this.drive.initializeDrive(super.hardwareMap, false, true, false, false);

        this.intakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake");
        this.intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.secondaryIntakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake2");

        this.launcherMotor = super.hardwareMap.get(DcMotorEx.class, "launcher");
        this.launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.doorServo = super.hardwareMap.get(Servo.class, "door");
        this.flowerServo = super.hardwareMap.get(Servo.class, "flower");
    }

    @Override
    public void onWaitingForStart() {

        this.flowerServo.setPosition(1.0);
        this.doorServo.setPosition(0.9); // CLOSED

    }

    @Override
    public void onStart() {

        this.doorServo.setPosition(0.5); // CLOSED

        this.drive.driveByInches(1.0, 8); // Move off wall

        this.drive.turnByDegrees(1.0, TurnDirection.CLOCKWISE, 90);

        this.drive.driveByInches(1.0, 26); // Move to shoot location

        this.drive.turnByDegrees(1.0, TurnDirection.COUNTER_CLOCKWISE, 90); // Turn to shoot

        this.launcherMotor.setVelocity(LAUNCHER_VELOCITY); // Turn on Launcher

        this.drive.driveByInches(1.0, -10.0); // Back Up

        waitMillis(1000);

        // Turn on all intake components
        this.doorServo.setPosition(0.1); // OPEN
        this.intakeMotor.setPower(1.0);
        this.secondaryIntakeMotor.setPower(1.0);

        waitMillis(4500);

        // Turn off all intake components
        this.intakeMotor.setPower(0.0);
        this.launcherMotor.setPower(0.0);
        this.secondaryIntakeMotor.setPower(0.0);
        this.doorServo.setPosition(0.5); // CLOSED

        this.drive.driveByInches(1.0, 10.0); // Move Up

        this.drive.turnByDegrees(1.0, TurnDirection.COUNTER_CLOCKWISE, 90);

        this.drive.driveByInches(1.0, 28.0); // Drive to Park Location

        this.drive.turnByDegrees(1.0, TurnDirection.CLOCKWISE, 90);

        this.drive.driveByInches(1.0, 24); // Inches Forward

        this.drive.turnByDegrees(1.0, TurnDirection.COUNTER_CLOCKWISE, 90); // Turn to face

        this.flowerServo.setPosition(0.0); // Drop Flower Servo

        waitMillis(1000);

        // Start Intaking
        this.intakeMotor.setPower(1.0);
        this.secondaryIntakeMotor.setPower(1.0);

        this.drive.driveByInches(0.5, 18);

        waitMillis(100);

        this.drive.driveByInches(0.5, -1.0);

        waitMillis(1500);

        // Stop Intaking
        this.intakeMotor.setPower(1.0);
        this.secondaryIntakeMotor.setPower(1.0);

        this.drive.driveByInches(1.0, -10.0);

    }

    @Override
    public void onTerminate() {

    }
}
