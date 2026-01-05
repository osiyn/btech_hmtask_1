package main.java.routine;

import main.java.animals.Animal;
import main.java.service.Service;
import main.java.service.CleaningService;
import main.java.service.FeedingService;
import main.java.service.MedicalService;
import main.java.staff.StaffMember;
import main.java.scheduling.Schedule;

public class CareRoutine {
    private final Animal animal;
    private final Service service;
    private final StaffMember staff;

    public CareRoutine(Animal animal, Service service, StaffMember staff) {
        this.animal = animal;
        this.service = service;
        this.staff = staff;
    }

    public void perform() {
        service.performService(animal, staff);
    }

    public Schedule getSchedule() {
        if (service instanceof FeedingService) {
            return animal.getFeedingSchedule();
        } else if (service instanceof MedicalService) {
            return animal.getMedicalSchedule();
        } else if (service instanceof CleaningService) {
            return animal.getCleaningSchedule();
        } else {
            return animal.getFeedingSchedule();
        }
    }

    public String getDescription() {
        return String.format(
            "%s for %s (%s) by %s [%s]",
            service.getClass().getSimpleName().replace("Service", ""),
            animal.getName(),
            animal.getSpecies(),
            staff.getName(),
            getSchedule().getDescription()
        );
    }
}