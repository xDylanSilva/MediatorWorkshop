package com.example.components;

// Sensor de Lluvia

import com.example.mediator.Mediator;

public class RainSensor extends Sensor {
    public RainSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void checkRain(boolean isRaining) {
        detect(isRaining ? "LLUVIA_DETECTADA" : "SIN_LLUVIA");
    }
}
