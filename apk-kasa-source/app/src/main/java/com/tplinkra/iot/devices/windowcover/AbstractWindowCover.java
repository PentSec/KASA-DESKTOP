package com.tplinkra.iot.devices.windowcover;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractWindowCover extends AbstractSmartDevice implements WindowCover {
    public static final String MODULE = "windowcover";

    public AbstractWindowCover(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new WindowCoverRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
