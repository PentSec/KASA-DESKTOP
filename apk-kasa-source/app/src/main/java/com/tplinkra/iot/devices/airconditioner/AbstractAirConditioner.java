package com.tplinkra.iot.devices.airconditioner;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractAirConditioner extends AbstractSmartDevice implements AirConditioner {
    public static final String MODULE = "airconditioner";

    public AbstractAirConditioner(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new AirConditionerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
