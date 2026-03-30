package com.tplinkra.iot.devices.remotecontrol;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRemoteControl extends AbstractSmartDevice implements RemoteControl {
    public static final String MODULE = "remotecontrol";

    public AbstractRemoteControl(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new RemoteControlRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
