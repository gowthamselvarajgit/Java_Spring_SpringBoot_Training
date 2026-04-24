package org.gowtham;

public class Laptop implements Computer {
    private String device;

    public void setDevice(String device) {  // Spring will call this
        this.device = device;
    }

    @Override
    public String deviceCaller() {
        return device;
    }
}
