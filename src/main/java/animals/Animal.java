package main.java.animals;

import main.java.scheduling.Schedule;

public abstract class Animal {
    protected String name;
    protected String species;
    protected Schedule feedingSchedule;
    protected Schedule medicalSchedule;
    protected Schedule cleaningSchedule;

    public Animal(String name, String species, Schedule feedingSchedule, Schedule medicalSchedule, Schedule cleaninSchedule) {
        this.name = name;
        this.species = species;
        this.feedingSchedule = feedingSchedule;
        this.medicalSchedule = medicalSchedule;
        this.cleaningSchedule = cleaninSchedule;
    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public Schedule getFeedingSchedule() { return feedingSchedule; }
    public Schedule getMedicalSchedule() { return medicalSchedule; }
    public Schedule getCleaningSchedule() { return cleaningSchedule; }

    public abstract void makeSound();
}
