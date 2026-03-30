package com.tplinkra.iot;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.service.ServiceRegistry;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.exceptions.UnsupportedCapabilityException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Base implements com.tplinkra.common.service.Service {
    private static final SDKLogger logger = SDKLogger.v(Base.class);
    protected MessageBroker messageBroker;

    public Base(MessageBroker messageBroker) {
        this(messageBroker, true);
    }

    protected boolean checkRequired(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        if (iOTRequest.getData() != null) {
            return true;
        }
        responseHandler.handle(iOTRequest.clone(new InvalidRequestException("IOTRequest.data is required")));
        return false;
    }

    public abstract String getModule();

    public abstract IOTResponse invoke(IOTRequest iOTRequest);

    public abstract void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler);

    protected boolean isValidRequest(IOTRequest iOTRequest) {
        return !Utils.h0(iOTRequest.getMethod());
    }

    protected void notSupported(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, iOTRequest.getMethod(), responseHandler);
    }

    public Base(MessageBroker messageBroker, boolean z11) {
        this.messageBroker = messageBroker;
        if (z11) {
            ServiceRegistry.b(this);
        }
    }

    protected void notSupported(IOTRequest iOTRequest, String str, ResponseHandler responseHandler) {
        UnsupportedCapabilityException unsupportedCapabilityException = new UnsupportedCapabilityException("Capability: " + str + " is not supported by " + getClass().getCanonicalName());
        logger.b(iOTRequest.getRequestId(), Utils.A(unsupportedCapabilityException));
        responseHandler.handle(iOTRequest.clone(unsupportedCapabilityException));
    }

    protected void checkRequired(IOTRequest iOTRequest, boolean z11) {
        if (iOTRequest != null) {
            if (iOTRequest.getData() != null) {
                if (z11 && IOTUtils.S(iOTRequest)) {
                    throw new UnsupportedCapabilityException("request is not supported for a parent device");
                }
                return;
            }
            throw new InvalidRequestException("data is required");
        }
        throw new InvalidRequestException("Invalid request");
    }

    protected boolean isValidRequest(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        if (!Utils.h0(iOTRequest.getMethod())) {
            return true;
        }
        responseHandler.handle(iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: method")));
        return false;
    }

    protected IOTResponse notSupported(IOTRequest iOTRequest) {
        return notSupported(iOTRequest, iOTRequest.getMethod());
    }

    protected IOTResponse notSupported(IOTRequest iOTRequest, String str) {
        UnsupportedCapabilityException unsupportedCapabilityException = new UnsupportedCapabilityException("Capability: " + str + " is not supported by " + getClass().getCanonicalName());
        logger.b(iOTRequest.getRequestId(), Utils.A(unsupportedCapabilityException));
        return iOTRequest.clone(unsupportedCapabilityException);
    }

    protected void checkRequired(IOTRequest iOTRequest) {
        checkRequired(iOTRequest, false);
    }

    public void shutdown() {
    }
}
