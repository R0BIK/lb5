package ua.university.lb5.Categories;

import ua.university.lb5.ElectricalAppliance;

/**
 * Represents appliances used for entertainment purposes (e.g., TV, consoles).
 */
public class EntertainmentAppliance extends ElectricalAppliance {

    /**
     * Constructs a new EntertainmentAppliance.
     *
     * @param name       the name of the appliance
     * @param powerWatts the power consumption in Watts
     * @param emrMinMHz  the minimum EMR frequency in MHz
     * @param emrMaxMHz  the maximum EMR frequency in MHz
     */
    public EntertainmentAppliance(String name, double powerWatts, double emrMinMHz, double emrMaxMHz) {
        super(name, powerWatts, emrMinMHz, emrMaxMHz);
    }
}