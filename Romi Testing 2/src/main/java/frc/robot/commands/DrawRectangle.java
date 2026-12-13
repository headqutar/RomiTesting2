package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

public class DrawRectangle extends SequentialCommandGroup {

    private final Drivetrain m_drive;
    private final double m_length;
    private final double m_width;
    private final double m_speed;



    /**
    @param speed 
    @param inches
    @param drive

    */

    public DrawRectangle (double speed, double length, double width, Drivetrain drive) {
        
        m_speed = speed;
        m_length = length;
        m_width = width;
        m_drive = drive;

        addRequirements(drive);

        addCommands(
            new DriveDistance(m_speed, m_length, m_drive),
            new TurnDegrees(m_speed, 90, m_drive),
            new DriveDistance(m_speed, m_width, m_drive),
            new TurnDegrees(m_speed, 90, m_drive),
            new DriveDistance(m_speed, m_length, m_drive),
            new TurnDegrees(m_speed, 90, m_drive),
            new DriveDistance(m_speed, m_width, m_drive),
            new TurnDegrees(m_speed, 90, m_drive)


        );
    }
}
