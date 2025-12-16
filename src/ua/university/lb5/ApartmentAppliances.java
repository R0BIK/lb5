package ua.university.lb5;

import ua.university.lb5.Categories.EntertainmentAppliance;
import ua.university.lb5.Categories.HeatingAppliance;
import ua.university.lb5.Categories.KitchenAppliance;
import ua.university.lb5.Categories.LightingAppliance;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Main class to demonstrate the hierarchy and functionality of electrical appliances.
 * Performs operations such as calculating power consumption, sorting, and filtering by EMR.
 */
public class ApartmentAppliances {

    /**
     * The main entry point of the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        List<ElectricalAppliance> apartment = new ArrayList<>();

        // Initialize the apartment with various appliances
        apartment.add(new KitchenAppliance("Холодильник", 150, 0.0, 0.0));
        apartment.add(new KitchenAppliance("Мікрохвильова піч", 1200, 2400, 2450));
        apartment.add(new KitchenAppliance("Електрочайник", 2200, 0.0, 0.0));
        apartment.add(new EntertainmentAppliance("Телевізор LED", 100, 0.0, 3000.0));
        apartment.add(new EntertainmentAppliance("Ігрова консоль", 200, 2400, 2483.5));
        apartment.add(new LightingAppliance("Світлодіодна лампа", 12, 0.0, 0.0));
        apartment.add(new HeatingAppliance("Побутовий обігрівач", 1500, 0.0, 0.0));

        // 1. Plug in specific appliances into the socket
        // Targets: Fridge, Microwave, TV, Router (if present), Lamp
        plugSome(apartment, Arrays.asList(
                "Холодильник", "Мікрохвильова піч", "Телевізор LED", "Wi-Fi роутер", "Світлодіодна лампа"
        ));

        // 2. Calculate power consumption (Total and currently Plugged)
        double totalPowerAll = calculateTotalPower(apartment, false);
        double totalPowerPlugged = calculateTotalPower(apartment, true);

        System.out.println("=== Список приладів у квартирі ===");
        apartment.forEach(a -> System.out.println("  " + a));

        System.out.println("\n=== Потужності ===");
        System.out.printf("Сумарна номінальна потужність всіх приладів: %.0f W%n", totalPowerAll);
        System.out.printf("Потужність увімкнених у розетку приладів: %.0f W%n", totalPowerPlugged);

        // 3. Sort appliances by power consumption (Descending order)
        List<ElectricalAppliance> sortedDesc = new ArrayList<>(apartment);
        sortedDesc.sort(Comparator.comparingDouble(ElectricalAppliance::getPowerWatts).reversed());

        System.out.println("\n=== Прилади, від найбільшої потужності до найменшої ===");
        sortedDesc.forEach(a -> System.out.println("  " + a.getName() + " — " + (int) a.getPowerWatts() + " W"));

        // 4. Find appliances within a specific Electromagnetic Radiation (EMR) range.
        // Example: Searching for devices emitting between 2400 and 2500 MHz
        double queryMin = 2400.0;
        double queryMax = 2500.0;
        List<ElectricalAppliance> matches = findByEmrRange(apartment, queryMin, queryMax);

        System.out.println(String.format("%n=== Прилади, що перетинають EMR діапазон [%.0f, %.0f] MHz ===", queryMin, queryMax));
        if (matches.isEmpty()) {
            System.out.println("  Не знайдено приладів з перетином цього діапазону.");
        } else {
            matches.forEach(a -> System.out.println("  " + a.getName() + " — EMR: [" + a.getEmrMinMHz() + ", " + a.getEmrMaxMHz() + "] MHz"));
        }

        // Additional: Calculate current on the phase (I = P / U) for a 230V network
        double voltage = 230.0;
        double current = totalPowerPlugged / voltage; // Amperes
        System.out.printf("%nПриблизний струм у мережі при поточному навантаженні: %.2f A (за U=%.0f V)%n", current, voltage);
    }

    /**
     * Plugs in a set of appliances identified by their names.
     *
     * @param list        the list of appliances available
     * @param namesToPlug the list of names of appliances to plug in
     */
    public static void plugSome(List<ElectricalAppliance> list, List<String> namesToPlug) {
        Set<String> set = new HashSet<>(namesToPlug);

        for (var a : list) {
            if (set.contains(a.getName())) {
                a.plugIn();
            }
        }
    }

    /**
     * Calculates the total power consumption of appliances.
     *
     * @param list        the list of appliances
     * @param onlyPlugged if true, calculates power only for plugged-in appliances;
     * if false, calculates sum of all appliances regardless of state.
     * @return the total power in Watts
     */
    public static double calculateTotalPower(List<ElectricalAppliance> list, boolean onlyPlugged) {
        double sum = 0.0;

        for (var a : list) {
            if (!onlyPlugged || a.isPlugged()) {
                sum = sum + a.getPowerWatts();
            }
        }
        return sum;
    }

    /**
     * Returns a new list of appliances sorted by power in descending order.
     *
     * @param list the input list of appliances
     * @return a sorted list
     */
    public static List<ElectricalAppliance> sortByPowerDescending(List<ElectricalAppliance> list) {
        return list.stream()
                .sorted((a, b) -> Double.compare(b.getPowerWatts(), a.getPowerWatts()))
                .collect(Collectors.toList());
    }

    /**
     * Finds appliances that have an EMR range overlapping with the specified query range.
     *
     * @param list        the list of appliances to search
     * @param queryMinMHz the minimum frequency of the query range
     * @param queryMaxMHz the maximum frequency of the query range
     * @return a list of matching appliances
     */
    public static List<ElectricalAppliance> findByEmrRange(List<ElectricalAppliance> list, double queryMinMHz, double queryMaxMHz) {
        return list.stream()
                .filter(a -> a.emrOverlaps(queryMinMHz, queryMaxMHz))
                .collect(Collectors.toList());
    }
}