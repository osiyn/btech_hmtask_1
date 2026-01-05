package main.java;

import main.java.animals.*;
import main.java.service.*;
import main.java.staff.*;
import main.java.routine.CareRoutine;
import main.java.reporting.ZooReportGenerator;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create animals
        Animal leo = new Lion("Leo");
        Animal kaa = new Snake("Kaa");

        // Create staff
        StaffMember vet = new Vet("Dr. Smith");
        StaffMember cleaner = new Cleaner("John");

        // Create routines
        CareRoutine feedLeo = new CareRoutine(leo, new FeedingService(), vet);
        CareRoutine medKaa = new CareRoutine(kaa, new MedicalService(), vet);
        CareRoutine cleanLeo = new CareRoutine(leo, new CleaningService(), cleaner);

        // Perform routines
        feedLeo.perform();
        medKaa.perform();
        cleanLeo.perform();

        System.out.println("\n--- Routine Descriptions ---");
        System.out.println(feedLeo.getDescription());
        System.out.println(medKaa.getDescription());
        System.out.println(cleanLeo.getDescription());

        // Staff work (optional)
        vet.work();
        cleaner.work();

        // Generate report
        List<Animal> animals = Arrays.asList(leo, kaa);
        ZooReportGenerator report = new ZooReportGenerator();
        report.generateReport(animals);
    }
}