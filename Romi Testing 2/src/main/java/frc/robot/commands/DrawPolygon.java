package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

public class DrawPolygon extends SequentialCommandGroup{
    
    private final Drivetrain m_drive;
    private final double m_length;
    private final int m_sideNumber;
    private final double m_speed;

    /**
     * @param drivetrain the drivetrain you wish to use
     * @param length a double value for the length of each side
     * @param sidenumber an integer value for the number of sides you want. 360 / sidenumber = degrees per angle
     * @param speed a double value for the speed at which the robot will move
     */

    public DrawPolygon(double length, int sideNumber, double speed, Drivetrain drive) {
        m_drive = drive;
        m_length = length;
        m_sideNumber = sideNumber;
        m_speed = speed;

        addRequirements(drive);

        for (int i = 0; i <= m_sideNumber; i++) {
            addCommands(
                new DriveDistance(m_speed, m_length, m_drive),
                new TurnDegrees(m_speed, 360 / m_sideNumber, m_drive)
            );
        }

    }


}
