package main.java.reporting;

import main.java.animals.Animal;
import java.util.List;

public class ZooReportGenerator {
    public void generateReport(List<Animal> animals) {
        System.out.println("\n=== ZOO REPORT ===");
        System.out.println("Total animals: " + animals.size());
        for (Animal animal : animals) {
            System.out.println("- " + animal.getName() + " (" + animal.getSpecies() + ")");
            System.out.println("    Feeding: " + animal.getFeedingSchedule().getDescription());
            System.out.println("    Medical: " + animal.getMedicalSchedule().getDescription());
            System.out.println("    Cleaning: " + animal.getCleaningSchedule().getDescription());
        }
        System.out.println("==================\n");
    }
}