// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Commands;

import javax.print.attribute.SetOfIntegerSyntax;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.Constants.ArmConstants;
import frc.robot.Subsystems.Arm;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ArmMove extends Command {
  /** Creates a new ArmMove. */
  private Arm arm;
  private PIDController PID;
  private ArmFeedforward FF;
  private double PIDVoltage;
  private double FFVoltage;
  private double inputVoltage;
  private double setpoint;
  public ArmMove(Arm arm, double setpoint) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.arm = arm;
    this.setpoint = setpoint;
    PID = new PIDController(Constants.ArmConstants.ControlConstants.kP, 
    Constants.ArmConstants.ControlConstants.kI, 
    Constants.ArmConstants.ControlConstants.kD);

    FF = new ArmFeedforward(Constants.ArmConstants.ControlConstants.kS,
    Constants.ArmConstants.ControlConstants.kG, 
    Constants.ArmConstants.ControlConstants.kV,
    Constants.ArmConstants.ControlConstants.kA);
    addRequirements(arm);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    PIDVoltage = PID.calculate(arm.getEncoderValue(),setpoint);
    FFVoltage = FF.calculate((setpoint
                          + ArmConstants.ControlConstants.COMOffset
                          - .25)
                      * Math.PI
                      * 2, 2.0);
    inputVoltage = PIDVoltage+FFVoltage;
    arm.setVoltage(inputVoltage);

    SmartDashboard.putNumber("Arm PID Voltage", PIDVoltage);
    SmartDashboard.putNumber("Arm FF Voltage", FFVoltage);
    SmartDashboard.putNumber("Arm Input Voltage", inputVoltage);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
