
package com.example;

import com.example.components.AirConditioner;
import com.example.components.Awning;
import com.example.components.Curtains;
import com.example.components.LightSensor;
import com.example.components.RainSensor;
import com.example.components.TemperatureSensor;
import com.example.mediator.SmartHub;


public class Main {
    public static void main(String[] args){
        SmartHub hub = new SmartHub();

        // 1. Instanciamos los dispositivos concretos
        TemperatureSensor termometro = new TemperatureSensor(hub, "TERM-01");
        LightSensor sensorLuz = new LightSensor(hub, "LUZ-01");
        RainSensor sensorLluvia = new RainSensor(hub, "PLUV-01");

        AirConditioner aire = new AirConditioner(hub, "AC-SALA");
        Curtains cortinas = new Curtains(hub, "CORT-HAB");
        Awning toldo = new Awning(hub, "TOLDO-EXT");

        // 2. REGISTRO DE DISPOSITIVOS EN EL HUB
        hub.registerDevice(termometro);
        hub.registerDevice(sensorLuz);
        hub.registerDevice(sensorLluvia);
        hub.registerDevice(aire);
        hub.registerDevice(cortinas);
        hub.registerDevice(toldo);

        System.out.println("=== INICIO DE LA AUTOMATIZACIÓN ===\n");

        // PRUEBA REGLA 1: CALOR (> 30°C)
        // Usamos el método específico o el detect() con el formato correcto
        System.out.println("--- Escenario: Día caluroso ---");
        termometro.checkTemperature(35.5); 

        System.out.println("\n--- Escenario: Atardecer ---");
        // PRUEBA REGLA 2: NOCHE
        sensorLuz.detect("NOCHE");

        System.out.println("\n--- Escenario: Tormenta de verano ---");
        // PRUEBA REGLA 3: LLUVIA
        sensorLluvia.detect("LLUVIA_DETECTADA");

        System.out.println("\n=== FIN DE LA PRUEBA ===");
    }
}
