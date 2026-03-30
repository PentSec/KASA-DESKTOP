package com.tplinkra.iot.devices.monitor;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMonitor extends AbstractSmartDevice implements Monitor {
    public static final String MODULE = "monitor";

    public AbstractMonitor(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new MonitorRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
