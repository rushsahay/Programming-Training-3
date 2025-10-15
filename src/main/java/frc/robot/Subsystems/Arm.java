// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkMaxConfigAccessor;

import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Arm extends SubsystemBase {
  /** Creates a new Arm. */
  private SparkMax armMotor;
  private DutyCycleEncoder armEncoder;
  private SparkMaxConfig armConfig;
  public Arm() {
    armMotor = new SparkMax(Constants.ArmConstants.HardwareConstants.armMotorID, MotorType.kBrushless);
    armConfig = new SparkMaxConfig();
    armConfig.inverted(Constants.ArmConstants.ControlConstants.armMotorInverted);
    armMotor.configure(armConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    armEncoder = new DutyCycleEncoder(Constants.ArmConstants.HardwareConstants.encoderID,1.0,Constants.ArmConstants.ControlConstants.encoderExpectedZero);
    armEncoder.setInverted(Constants.ArmConstants.ControlConstants.encoderInverted);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("Arm Encoder Value", getEncoderValue());
  }
  public double getEncoderValue(){
    return armEncoder.get();
  }
  

  public void setSpeed(double speed){
    armMotor.set(speed);
  }
  public void setVoltage(double voltage){
    armMotor.setVoltage(voltage);
  }
}
