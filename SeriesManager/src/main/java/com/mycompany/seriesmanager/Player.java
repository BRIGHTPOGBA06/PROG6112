package com.mycompany.seriesmanager;

public class Player extends Person {
    private String position;

    public Player(String name, String position) {
        super(name); // call Person constructor
        this.position = position;
    }

    public String getPosition() {
        return position;
    }
}


