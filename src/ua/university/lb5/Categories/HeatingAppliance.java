package ua.university.lb5.Categories;

import ua.university.lb5.ElectricalAppliance;

/**
 * Represents appliances used for heating purposes.
 */
public class HeatingAppliance extends ElectricalAppliance {

    /**
     * Constructs a new HeatingAppliance.
     *
     * @param name       the name of the appliance
     * @param powerWatts the power consumption in Watts
     * @param emrMinMHz  the minimum EMR frequency in MHz
     * @param emrMaxMHz  the maximum EMR frequency in MHz
     */
    public HeatingAppliance(String name, double powerWatts, double emrMinMHz, double emrMaxMHz) {
        super(name, powerWatts, emrMinMHz, emrMaxMHz);
    }
}