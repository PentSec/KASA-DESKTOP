package com.tplinkra.iot.devices;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCommand implements Runnable {
    private static final SDKLogger logger = SDKLogger.v(DeviceCommand.class);
    private IOTRequest command;
    private SmartDevice device;

    public DeviceCommand(SmartDevice smartDevice, IOTRequest iOTRequest) {
        this.device = smartDevice;
        this.command = iOTRequest;
    }

    public IOTRequest getCommand() {
        return this.command;
    }

    public SmartDevice getDevice() {
        return this.device;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            IOTResponse iOTResponseInvoke = this.device.invoke(this.command);
            if (this.command.getResponseHandler() != null) {
                this.command.getResponseHandler().handle(iOTResponseInvoke);
            }
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            if (this.command.getResponseHandler() != null) {
                this.command.getResponseHandler().handle(this.command.clone(e11));
            }
        }
    }

    public void setCommand(IOTRequest iOTRequest) {
        this.command = iOTRequest;
    }

    public void setDevice(SmartDevice smartDevice) {
        this.device = smartDevice;
    }
}
