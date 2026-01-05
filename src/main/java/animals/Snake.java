package main.java.animals;

import main.java.scheduling.*;

public class Snake extends Animal {
    public Snake(String name) {
        super(name, "Snake", new OnceDay(), new OnceWeek(), new OnceWeek());
    }

    @Override
    public void makeSound() {
        System.out.println("Ssssss!");
    }
}