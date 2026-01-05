package main.java.service;

import main.java.animals.Animal;
import main.java.staff.StaffMember;

public class CleaningService implements Service {
    @Override
    public void performService(Animal animal, StaffMember staff) {
        System.out.println(String.format("Cleaning enclosures by %s for %s", staff.getName(), animal.getName()));
    }
}
