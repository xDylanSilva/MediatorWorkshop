package com.example.components;

import com.example.mediator.Mediator;

// Aire Acondicionado
public class AirConditioner extends Actuator {
    public AirConditioner(Mediator mediator, String id) {
        super(mediator, id);
    }

    @Override
    public void performAction(String cmd) {
       
        super.performAction(cmd); 
        
        switch (cmd.toUpperCase()) {
            case "ENCENDER":
                System.out.println(">>> AC: Bajando temperatura a 22°C.");
                break;
            case "APAGAR":
                System.out.println(">>> AC: Sistema en standby.");
                break;
            default:
                System.out.println(">>> AC: Comando '" + cmd + "' no reconocido.");
        }
    }
}
