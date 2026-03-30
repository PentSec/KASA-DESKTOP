package com.tplinkra.iot.devices.dimmable;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractDimmable extends Base implements Dimmable {
    public static final String MODULE = "dimmable";
    public static final String decrementPercentage = "decrementPercentage";
    public static final String incrementPercentage = "incrementPercentage";
    public static final String setPercentage = "setPercentage";

    public AbstractDimmable(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new DimmableRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<DecrementPercentageResponse> decrementPercentage(IOTRequest<DecrementPercentageRequest> iOTRequest) {
        return notSupported(iOTRequest, decrementPercentage);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<IncrementPercentageResponse> incrementPercentage(IOTRequest<IncrementPercentageRequest> iOTRequest) {
        return notSupported(iOTRequest, incrementPercentage);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method;
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: method"));
        }
        method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "setPercentage":
                return setPercentage(iOTRequest);
            case "incrementPercentage":
                return incrementPercentage(iOTRequest);
            case "decrementPercentage":
                return decrementPercentage(iOTRequest);
            default:
                return notSupported(iOTRequest, method);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<SetPercentageResponse> setPercentage(IOTRequest<SetPercentageRequest> iOTRequest) {
        return notSupported(iOTRequest, setPercentage);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, iOTRequest.getMethod(), responseHandler);
    }
}
