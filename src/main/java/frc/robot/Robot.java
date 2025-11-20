// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import com.revrobotics.spark.*;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;;



/**
 * This is a demo program showing the use of the DifferentialDrive class. Runs the motors with
 * arcade steering.
 */
public class Robot extends TimedRobot
{
    private final SparkMax leftMotor = new SparkMax(1, MotorType.kBrushless);
    private final SparkMax rightMotor = new SparkMax(2, MotorType.kBrushless);
    private final DifferentialDrive robotDrive =
            new DifferentialDrive(leftMotor::set, rightMotor::set);
    private final XboxController controller = new XboxController(0);
    
    
    /** Called once at the beginning of the robot program. */
    public Robot()
    {
        SendableRegistry.addChild(robotDrive, leftMotor);
        SendableRegistry.addChild(robotDrive, rightMotor);
        
        SparkMaxConfig invertSparkConfig = new SparkMaxConfig();
        invertSparkConfig.inverted(true);
        // We need to invert one side of the drivetrain so that positive voltages
        // result in both sides moving forward. Depending on how your robot's
        // gearbox is constructed, you might have to invert the left side instead.
        rightMotor.configure(invertSparkConfig, null, null);
    }
    
    
    @Override
    public void teleopPeriodic()
    {
        // Drive with arcade drive.
        // That means that the Y axis drives forward
        // and backward, and the X turns left and right.
        System.out.println("==========I am moving!==========");
        robotDrive.arcadeDrive(controller.getLeftY(), controller.getRightX());
    }
}
