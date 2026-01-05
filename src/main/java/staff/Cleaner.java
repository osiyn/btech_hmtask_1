package main.java.staff;

public class Cleaner extends StaffMember {
    public Cleaner(String name) {
        this.name = name;
        this.position = "Cleaner";
    }

    @Override
    public void work() {
        System.out.println(name + " is cleaning enclosures.");
    }
}
