package com.nickfanelli.biobuzz.drive;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import roadrunner.MecanumDrive;

@Autonomous(name="New Auto")
public class NewAutonomous extends LinearOpMode {

    private static final double LAUNCHER_VELOCITY = 1400; // rpm

    private DcMotorEx intakeMotor;
    private DcMotorEx secondaryIntakeMotor;

    private DcMotorEx launcherMotor;

    private Servo doorServo;
    private Servo flowerServo;

    @Override
    public void runOpMode() throws InterruptedException {

        Pose2d initialPos = new Pose2d(-48, -63, Math.toRadians(90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPos);


        this.intakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake");
        this.intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.secondaryIntakeMotor = super.hardwareMap.get(DcMotorEx.class, "intake2");

        this.launcherMotor = super.hardwareMap.get(DcMotorEx.class, "launcher");
        this.launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.doorServo = super.hardwareMap.get(Servo.class, "door");
        this.flowerServo = super.hardwareMap.get(Servo.class, "flower");


        Action driveToLaunchPosition = drive.actionBuilder(initialPos)
                .strafeTo(new Vector2d( -3, -62))
                .build();

        Action driveToFlower = drive.actionBuilder(initialPos)
                .strafeToLinearHeading(new Vector2d(-65, -15), Math.toRadians(180))
                .build();

        Action driveIntoFlower = drive.actionBuilder(new Pose2d(new Vector2d(-65, -15), Math.toRadians(180)))
                .strafeToConstantHeading(new Vector2d(-68.5, -15))
                .build();

        Action driveToOtherSide = drive.actionBuilder(new Pose2d(new Vector2d(-68.5, -15), Math.toRadians(180)))
                .strafeToLinearHeading(new Vector2d(-40, 60), Math.toRadians(270))
                .build();

        this.flowerServo.setPosition(1.0);
        this.doorServo.setPosition(0.9); // CLOSED

        waitForStart();


        Actions.runBlocking(
                new SequentialAction(
                        new ParallelAction(
                                new InstantAction(() -> launcherMotor.setVelocity(LAUNCHER_VELOCITY)),
                                new InstantAction(() -> intakeMotor.setPower(1.0)),
                                new InstantAction(() -> secondaryIntakeMotor.setPower(1.0)),
                                driveToLaunchPosition
                        ),

                        new InstantAction(() -> this.doorServo.setPosition(0.1)), // open

                        new SleepAction(2.5),

                        // Stop all intake
                        new ParallelAction(
                                new InstantAction(() -> launcherMotor.setPower(0.0)),
                                new InstantAction(() -> intakeMotor.setPower(0.0)),
                                new InstantAction(() -> secondaryIntakeMotor.setPower(0.0)),
                                new InstantAction(() -> this.doorServo.setPosition(0.9)), // CLOSED

                                driveToFlower,

                                new SequentialAction(
                                        new SleepAction(1.0),
                                        new InstantAction(() -> flowerServo.setPosition(0.0)) // down
                                )
                        ),

                        // Drive into Flower
                        new SequentialAction(
                                new InstantAction(() -> intakeMotor.setPower(1.0)),
                                new InstantAction(() -> secondaryIntakeMotor.setPower(1.0)),

                                driveIntoFlower
                        ),

                        // Wait for Intake
                        new SleepAction(2.0),

                        // Back Up and Turn off Intake
                        new ParallelAction(
                                new InstantAction(() -> intakeMotor.setPower(0.0)),
                                new InstantAction(() -> secondaryIntakeMotor.setPower(0.0)),

                                driveToOtherSide,

                                new SequentialAction(
                                        new SleepAction(0.75),
                                        new InstantAction(() -> flowerServo.setPosition(1.0)) // up
                                )
                        )


                )
        );

        while(opModeIsActive()) {

        }


    }

}
