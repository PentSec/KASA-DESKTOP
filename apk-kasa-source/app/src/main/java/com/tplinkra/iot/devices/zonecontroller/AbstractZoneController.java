package com.tplinkra.iot.devices.zonecontroller;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractZoneController extends AbstractSmartDevice implements ZoneController {
    public static final String MODULE = "zonecontroller";

    public AbstractZoneController(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new ZoneControllerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }
}
