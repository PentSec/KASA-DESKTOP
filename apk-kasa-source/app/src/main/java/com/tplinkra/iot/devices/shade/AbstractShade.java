package com.tplinkra.iot.devices.shade;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractShade extends AbstractSmartDevice implements Shade {
    public static final String MODULE = "shade";

    public AbstractShade(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new ShadeRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
