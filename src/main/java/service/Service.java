package main.java.service;

import main.java.animals.*;
import main.java.staff.*;

public interface Service {
    void performService(Animal animal, StaffMember staff);
}
