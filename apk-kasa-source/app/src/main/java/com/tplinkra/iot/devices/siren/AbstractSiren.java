package com.tplinkra.iot.devices.siren;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateWithDurationRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateWithDurationResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSiren extends AbstractSmartDevice implements Siren {
    public static final String MODULE = "siren";
    public static final String getSirenConfig = "getSirenConfig";
    public static final String getSirenState = "getSirenState";
    public static final String setSirenConfig = "setSirenConfig";
    public static final String setSirenState = "setSirenState";
    public static final String setStateWithDuration = "setStateWithDuration";

    public AbstractSiren(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new SirenRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    public IOTResponse<GetSirenConfigResponse> getSirenConfig(IOTRequest<GetSirenConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSirenStateResponse> getSirenState(IOTRequest<GetSirenStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "setSirenState":
                return setSirenState(iOTRequest);
            case "setSirenConfig":
                return setSirenConfig(iOTRequest);
            case "getSirenConfig":
                return getSirenConfig(iOTRequest);
            case "setStateWithDuration":
                return setStateWithDuration(iOTRequest);
            case "getSirenState":
                return getSirenState(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    public IOTResponse<SetSirenConfigResponse> setSirenConfig(IOTRequest<SetSirenConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetSirenStateResponse> setSirenState(IOTRequest<SetSirenStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetSirenStateWithDurationResponse> setStateWithDuration(IOTRequest<SetSirenStateWithDurationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
