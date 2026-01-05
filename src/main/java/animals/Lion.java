package main.java.animals;

import main.java.scheduling.*;

public class Lion extends Animal {
    public Lion(String name) {
        super(name, "Lion", new TwiceDay(), new TwiceWeek(), new OnceDay());
    }

    @Override
    public void makeSound() {
        System.out.println("Roar!");
    }
}