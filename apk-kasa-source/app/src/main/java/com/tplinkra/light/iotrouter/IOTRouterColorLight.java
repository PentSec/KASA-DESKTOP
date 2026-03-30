package com.tplinkra.light.iotrouter;

import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class IOTRouterColorLight extends IOTRouterLight {
    public IOTRouterColorLight(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.light.iotrouter.IOTRouterLight, com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_COLORED_DIMMABLE_LIGHT;
    }

    @Override // com.tplinkra.light.iotrouter.IOTRouterLight, com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT;
    }
}
