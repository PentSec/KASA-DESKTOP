package com.tplinkra.iot.devices.alarm;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.alarm.impl.GetAlarmStatusRequest;
import com.tplinkra.iot.devices.alarm.impl.GetAlarmStatusResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractAlarm extends Base implements Alarm {
    public static final String MODULE = "alarm";
    public static final String getAlarmStatus = "getAlarmStatus";

    public AbstractAlarm(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new AlarmRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.alarm.Alarm
    public IOTResponse<GetAlarmStatusResponse> getAlarmStatus(IOTRequest<GetAlarmStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "alarm";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals(getAlarmStatus)) {
            return getAlarmStatus(iOTRequest);
        }
        return null;
    }
}
