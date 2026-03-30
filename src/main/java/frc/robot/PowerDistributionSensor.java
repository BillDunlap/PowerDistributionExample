// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.Sendable;
import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj.PowerDistribution.ModuleType;

/** Use this class to stream data from the power distribution hub to the smart dashboard */
// TODO: supply a way to control which PDH channels to monitor and to map them
// to the name of thing they supply current to.
public class PowerDistributionSensor implements Sendable{
    private final PowerDistribution m_powerDistribution = new PowerDistribution(0, ModuleType.kRev);

    public PowerDistributionSensor(){}

    @Override
    public void initSendable(SendableBuilder builder){
        builder.addDoubleProperty("Total Current", () -> m_powerDistribution.getTotalCurrent(), null);
        builder.addDoubleProperty("Voltage", () -> m_powerDistribution.getVoltage(), null);
        builder.addDoubleArrayProperty("Channel Currents", () -> m_powerDistribution.getAllCurrents(), null);
    }
}
