
package com.example.mediator;

import java.util.ArrayList;
import java.util.List;

import com.example.components.AirConditioner;
import com.example.components.Awning;
import com.example.components.Curtains;
import com.example.components.Device;

public class SmartHub implements Mediator {
    private final List<Device> devices = new ArrayList<>();

    @Override
    public void registerDevice(Device device) {
        if (!devices.contains(device)) {
            devices.add(device);
        }
    }

    @Override
    public void send(String message, Device sender) {
        System.out.println("[SmartHub] Mensaje recibido de " + sender.getId() + " -> " + message);

        if (message.startsWith("SENSOR:")) {
            String[] parts = message.split(":");
            if (parts.length >= 3) {
                String data = parts[2];
                handleSensorAutomation(data); 
            }
        } 
        else if (message.startsWith("CMD:") || message.startsWith("STATUS_REQUEST:")) {
            // Reenvío directo a los dispositivos pertinentes
            for (Device d : devices) {
                if (d != sender) {
                d.receive(message);
                }
            }
        }
    }

    
    private void handleSensorAutomation(String data) {
    
    // 1. REGLA DE CALOR: 
    if (data.contains("°C")) {
            // Limpiamos el string para obtener solo el número
            double temp = Double.parseDouble(data.replace("°C", "").trim());
            if (temp > 30.0) {
                System.out.println("[SmartHub] Lógica: Calor detectado (" + temp + "°C).");
                broadcastToSpecificType("CMD:ENCENDER", AirConditioner.class);
            }
            System.err.println("[SmartHub] Error al procesar temperatura.");
        }
    // 2. REGLA DE NOCHE: Noche detectada 
    else if (data.equals("NOCHE")) {
        System.out.println("[SmartHub] Lógica: Es de noche. Cerrando cortinas.");
        broadcastToSpecificType("CMD:CERRAR", Curtains.class);
    }

    // 3. REGLA DE LLUVIA: Lluvia detectada
    else if (data.equals("LLUVIA_DETECTADA")) {
        System.out.println("[SmartHub] Lógica: Lluvia detectada. Abriendo toldo.");
        broadcastToSpecificType("CMD:ABRIR", Awning.class);
    }
}

    // Método auxiliar para no enviar comandos a quien no corresponde
    private void broadcastToSpecificType(String command, Class<?> targetClass) {
         for (Device d : devices) {
            if (targetClass.isInstance(d)) {
              d.receive(command);
            }
        }
    }
}
