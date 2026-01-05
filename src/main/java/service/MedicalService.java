package main.java.service;

import main.java.animals.Animal;
import main.java.staff.StaffMember;

public class MedicalService implements Service {
    @Override
    public void performService(Animal animal, StaffMember staff) {
        System.out.println(String.format("Get medicine for %s by %s", animal.getName(), staff.getName()));
    }
}
