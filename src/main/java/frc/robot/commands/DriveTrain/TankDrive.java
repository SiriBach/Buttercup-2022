package frc.robot.commands.DriveTrain;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.DriveTrainConstants;
import frc.robot.Constants.OIConstants;
import frc.robot.subsystems.DriveTrain;

public class TankDrive extends Command {
    private final DriveTrain m_driveTrain;

    public double leftInput, rightInput, speedController;

    private XboxController controller = new XboxController(OIConstants.kControllerPort);

    public TankDrive(DriveTrain subsystem) {
        m_driveTrain = subsystem;
        addRequirements(m_driveTrain);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute() {
        speedController = (controller.getRightTriggerAxis() > OIConstants.kTriggerDeadband)
                ? 1
                : DriveTrainConstants.kSpeed;

        leftInput = -controller.getRawAxis(OIConstants.kControllerLYPort);
        rightInput = -controller.getRawAxis(OIConstants.kControllerRYPort);

        m_driveTrain.tankDrive(
                leftInput * speedController,
                rightInput * speedController);
    }

    @Override
    public void end(boolean inturrupted) {
        m_driveTrain.tankDrive(0.0, 0.0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
