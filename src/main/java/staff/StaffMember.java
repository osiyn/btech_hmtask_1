package main.java.staff;

public abstract class StaffMember {
    protected String name;
    protected String position;

    public String getName() { return name; }
    public String getPisotion() { return position; }

    abstract void work();
}
