package com.tplinkra.sensor.iotrouter;

import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterContactSensor extends IOTRouterSensor {
    public IOTRouterContactSensor(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.sensor.iotrouter.IOTRouterSensor, com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_CONTACT_SENSOR;
    }

    @Override // com.tplinkra.sensor.iotrouter.IOTRouterSensor, com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR;
    }
}
