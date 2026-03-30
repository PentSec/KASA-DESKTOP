package com.tplinkra.iot.devices.smartplug.impl;

/* JADX INFO: loaded from: classes7.dex */
public class GetRealTimePowerConsumptionResponse extends SmartPlugResponse {
    private Double current;
    private Double power;
    private Double total;
    private Double voltage;

    public Double getCurrent() {
        return this.current;
    }

    public Double getPower() {
        return this.power;
    }

    public Double getTotal() {
        return this.total;
    }

    public Double getVoltage() {
        return this.voltage;
    }

    public void setCurrent(Double d11) {
        this.current = d11;
    }

    public void setPower(Double d11) {
        this.power = d11;
    }

    public void setTotal(Double d11) {
        this.total = d11;
    }

    public void setVoltage(Double d11) {
        this.voltage = d11;
    }
}
