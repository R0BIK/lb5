package ua.university.lb5;

/**
 * Abstract base class representing a generic electrical appliance.
 * Implements {@link Comparable} to allow sorting based on power consumption.
 */
public abstract class ElectricalAppliance implements Comparable<ElectricalAppliance> {

    /** The name of the appliance. */
    protected String name;

    /** The power consumption in Watts. */
    protected double powerWatts;

    /** Indicates whether the appliance is currently plugged into a socket. */
    protected boolean plugged;

    /** Minimum frequency of electromagnetic radiation (EMR) in MHz. */
    protected double emrMinMHz;

    /** Maximum frequency of electromagnetic radiation (EMR) in MHz. */
    protected double emrMaxMHz;

    /**
     * Constructs a new ElectricalAppliance.
     *
     * @param name       the name of the appliance
     * @param powerWatts the power consumption in Watts
     * @param emrMinMHz  the minimum EMR frequency in MHz
     * @param emrMaxMHz  the maximum EMR frequency in MHz
     */
    public ElectricalAppliance(String name, double powerWatts, double emrMinMHz, double emrMaxMHz) {
        this.name = name;
        this.powerWatts = powerWatts;
        this.plugged = false; // Default state is unplugged
        this.emrMinMHz = emrMinMHz;
        this.emrMaxMHz = emrMaxMHz;
    }

    /**
     * Gets the name of the appliance.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the power consumption of the appliance.
     *
     * @return power in Watts
     */
    public double getPowerWatts() {
        return powerWatts;
    }

    /**
     * Checks if the appliance is plugged in.
     *
     * @return true if plugged in, false otherwise
     */
    public boolean isPlugged() {
        return plugged;
    }

    /**
     * Connects the appliance to the power source.
     */
    public void plugIn() {
        this.plugged = true;
    }

    /**
     * Disconnects the appliance from the power source.
     */
    public void unplug() {
        this.plugged = false;
    }

    /**
     * Gets the minimum EMR frequency.
     *
     * @return frequency in MHz
     */
    public double getEmrMinMHz() {
        return emrMinMHz;
    }

    /**
     * Gets the maximum EMR frequency.
     *
     * @return frequency in MHz
     */
    public double getEmrMaxMHz() {
        return emrMaxMHz;
    }

    /**
     * Checks if the appliance's EMR frequency range overlaps with a specified query range.
     *
     * @param queryMinMHz the minimum frequency of the query range
     * @param queryMaxMHz the maximum frequency of the query range
     * @return true if the ranges overlap, false otherwise
     */
    public boolean emrOverlaps(double queryMinMHz, double queryMaxMHz) {
        // Ranges overlap if max(start1, start2) <= min(end1, end2)
        double left = Math.max(this.emrMinMHz, queryMinMHz);
        double right = Math.min(this.emrMaxMHz, queryMaxMHz);
        return left <= right;
    }

    /**
     * Compares this appliance with another based on power consumption.
     *
     * @param other the other appliance to compare to
     * @return a negative integer, zero, or a positive integer as this object
     * is less than, equal to, or greater than the specified object.
     */
    @Override
    public int compareTo(ElectricalAppliance other) {
        // Sort ascending by power
        return Double.compare(this.powerWatts, other.powerWatts);
    }

    /**
     * Returns a string representation of the appliance.
     *
     * @return string containing name, power, state, and EMR range
     */
    @Override
    public String toString() {
        return String.format("%s (%.0f W) %s EMR: [%.2f, %.2f] MHz",
                name, powerWatts, plugged ? "[plugged]" : "[unplugged]", emrMinMHz, emrMaxMHz);
    }
}