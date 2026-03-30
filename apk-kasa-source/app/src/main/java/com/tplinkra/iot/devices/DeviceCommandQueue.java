package com.tplinkra.iot.devices;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.service.Service;
import com.tplinkra.common.service.ServiceRegistry;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCommandQueue implements Service {
    private static volatile DeviceCommandQueue INSTANCE;
    private static final Object LOCK = new Object();
    private SDKLogger logger = SDKLogger.v(DeviceCommandQueue.class);
    private Map<String, ExecutorService> executors = new ConcurrentHashMap();

    private DeviceCommandQueue() {
        ServiceRegistry.b(this);
    }

    private ExecutorService getExecutor(String str) {
        ExecutorService executorService = this.executors.get(str);
        if (executorService != null) {
            return executorService;
        }
        ExecutorService executorServiceF = ExecutorFactory.f(str);
        this.executors.put(str, executorServiceF);
        return executorServiceF;
    }

    public static DeviceCommandQueue getInstance() {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new DeviceCommandQueue();
            }
        }
        return INSTANCE;
    }

    private void notifyError(IOTRequest iOTRequest, Exception exc) {
        if (iOTRequest.getResponseHandler() == null) {
            return;
        }
        iOTRequest.getResponseHandler().handle(iOTRequest.clone(exc));
    }

    public void insert(SmartDevice smartDevice, IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        if (iotContext == null) {
            notifyError(iOTRequest, new InvalidRequestException("iotContext is required"));
            return;
        }
        DeviceContext deviceContext = iotContext.getDeviceContext();
        if (deviceContext == null) {
            notifyError(iOTRequest, new InvalidRequestException("deviceContext is required"));
            return;
        }
        String deviceId = deviceContext.getDeviceId();
        if (Utils.h0(deviceId)) {
            notifyError(iOTRequest, new InvalidRequestException("deviceId is required"));
            return;
        }
        getExecutor("iot.device-command-queue." + deviceId).submit(new DeviceCommand(smartDevice, iOTRequest));
    }

    public void shutdown() {
        this.logger.info("Shutting down DeviceCommandQueue");
        Iterator<ExecutorService> it = this.executors.values().iterator();
        while (it.hasNext()) {
            it.next().shutdown();
        }
        this.executors.clear();
    }
}
