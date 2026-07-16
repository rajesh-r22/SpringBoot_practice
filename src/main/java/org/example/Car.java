package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

//    Setter dependency injection
    private Engine engine;

//    Constructor dependency injection
    private final MusicSystem musicSystem;

//    Field dependency injection
    @Autowired
    private Mood mood;

    @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Autowired
    public Car(MusicSystem musicSystem) {
        this.musicSystem = musicSystem;
    }

    public void drive(){

        engine.start();
        System.out.println("Car is running...");
        musicSystem.play();
        mood.feeling();
    }
}
