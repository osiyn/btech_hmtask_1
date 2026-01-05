package main.java.animals;

import main.java.scheduling.Schedule;

public abstract class Animal {
    protected String name;
    protected String species;
    protected Schedule feedingSchedule;

    public Animal(String name, String species, Schedule feedingSchedule) {
        this.name = name;
        this.species = species;
        this.feedingSchedule = feedingSchedule;
    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public Schedule getFeedingSchedule() { return feedingSchedule; }

    public abstract void makeSound();
}
