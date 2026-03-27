package com.example.components;

// Sensor de Luz

import com.example.mediator.Mediator;

public class LightSensor extends Sensor {
    public LightSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void checkLight(boolean isDark) {
        detect(isDark ? "OSCURO" : "ILUMINADO");
    }
}