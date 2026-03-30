package com.tplinkra.iot.devices.sensor;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityRequest;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSensor extends AbstractSmartDevice implements Sensor {
    public static final String MODULE = "sensor";
    public static final String setSensitivity = "setSensitivity";

    public AbstractSensor(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new SensorRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        return !method.equals(setSensitivity) ? super.invoke(iOTRequest) : setSensitivity(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.sensor.Sensor
    public IOTResponse<SetSensitivityResponse> setSensitivity(IOTRequest<SetSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
