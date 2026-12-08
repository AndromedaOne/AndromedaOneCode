// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.driveTrainCommands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.sensors.targetDetection.TargetDetectionBase;
import frc.robot.subsystems.drivetrain.DriveTrainBase;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class TurnToObject extends Command {
  private DriveTrainBase m_driveTrain;
  private TargetDetectionBase m_targetDetection;
  private double m_deltaAngle = 0;

  /** Creates a new TurnToObject. */
  public TurnToObject(DriveTrainBase driveTrain, TargetDetectionBase targetDetection) {
    m_driveTrain = driveTrain;
    m_targetDetection = targetDetection;
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_deltaAngle = 0;
    if (m_targetDetection.getTargetDetected()) {
      m_deltaAngle = m_targetDetection.getYaw();
    }
    CommandScheduler.getInstance()
        .schedule(new SequentialCommandGroup(new TurnDeltaAngle(() -> m_deltaAngle, m_driveTrain)));
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return true;
  }
}
