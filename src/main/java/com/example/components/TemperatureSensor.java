package com.example.components;
import com.example.mediator.Mediator;


// Sensor de Temperatura
public class TemperatureSensor extends Sensor {
    public TemperatureSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void checkTemperature(double temp) {
        // Formateamos el dato como String para cumplir con la firma de detect()
        detect(temp + "°C");
    }
}