package main.java.animals;

import main.java.scheduling.*;

public class Snake extends Animal {
    public Snake(String name) {
        super(name, "Snake", new OnceDay());
    }

    @Override
    public void makeSound() {
        System.out.println("Ssssss!");
    }
}