package com.example.components;

import com.example.mediator.Mediator;

// Toldo
public class Awning extends Actuator {
    public Awning(Mediator mediator, String id) {
        super(mediator, id);
    }

    @Override
    public void performAction(String cmd) {
        super.performAction(cmd);
        
        if (cmd.equalsIgnoreCase("EXTENDER")) {
            System.out.println(">>> Toldo: Protegiendo área exterior.");
        } else if (cmd.equalsIgnoreCase("RECOGER")) {
            System.out.println(">>> Toldo: Toldo guardado.");
        }
    }
}