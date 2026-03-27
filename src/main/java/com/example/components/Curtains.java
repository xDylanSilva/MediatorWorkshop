package com.example.components;

import com.example.mediator.Mediator;

// Cortinas
public class Curtains extends Actuator {
    public Curtains(Mediator mediator, String id) {
        super(mediator, id);
    }

    @Override
    public void performAction(String cmd) {
        super.performAction(cmd);
        
        if (cmd.equalsIgnoreCase("ABRIR")) {
            System.out.println(">>> Cortinas: Subiendo persianas...");
        } else if (cmd.equalsIgnoreCase("CERRAR")) {
            System.out.println(">>> Cortinas: Bloqueando entrada de luz.");
        }
    }
}