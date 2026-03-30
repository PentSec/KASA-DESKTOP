package com.tplinkra.iot.devices.thermostat;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractThermostat extends AbstractSmartDevice implements Thermostat {
    public static final String MODULE = "thermostat";

    public AbstractThermostat(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new ThermostatRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
