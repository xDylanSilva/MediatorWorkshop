
package com.example.mediator;

import com.example.components.Device;

public interface Mediator {
    void send(String message, Device sender);
    void registerDevice(Device device);
}
