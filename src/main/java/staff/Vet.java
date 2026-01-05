package main.java.staff;

public class Vet extends StaffMember {
    public Vet(String name) {
        this.name = name;
        this.position = "Veterinarian";
    }

    @Override
    public void work() {
        System.out.println(name + " is performing medical check-ups.");
    }
}