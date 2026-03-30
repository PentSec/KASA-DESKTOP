package com.tplinkra.iot.devices.pump;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractPump extends AbstractSmartDevice implements Pump {
    public static final String MODULE = "pump";

    public AbstractPump(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new PumpRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
