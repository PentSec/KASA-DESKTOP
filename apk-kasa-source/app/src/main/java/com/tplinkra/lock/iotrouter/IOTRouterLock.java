package com.tplinkra.lock.iotrouter;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.lock.AbstractLock;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.SetLockStateRequest;
import com.tplinkra.iot.devices.lock.impl.SetLockStateResponse;
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceResponse;
import com.tplinkra.iot.devices.router.impl.DeviceControl;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.router.iotrouter.IOTRouterDeviceHelper;
import com.tplinkra.router.iotrouter.api.IOTRouterUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterLock extends AbstractLock {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterLock.class);
    private IOTRouterDeviceHelper iotRouterDeviceHelper;

    public IOTRouterLock(MessageBroker messageBroker) {
        super(messageBroker);
        this.iotRouterDeviceHelper = new IOTRouterDeviceHelper();
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_DOOR_LOCK;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        checkRequired(iOTRequest);
        return this.iotRouterDeviceHelper.getDeviceContext(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return this.iotRouterDeviceHelper.setDeviceAlias(iOTRequest);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.lock.AbstractLock, com.tplinkra.iot.devices.lock.Lock
    public IOTResponse<SetLockStateResponse> setLockState(IOTRequest<SetLockStateRequest> iOTRequest) {
        try {
            SetLockStateRequest setLockStateRequest = (SetLockStateRequest) iOTRequest.getData();
            ControlIOTDeviceRequest controlIOTDeviceRequest = new ControlIOTDeviceRequest();
            ArrayList arrayList = new ArrayList();
            controlIOTDeviceRequest.setDeviceControls(arrayList);
            DeviceControl deviceControl = new DeviceControl();
            arrayList.add(deviceControl);
            deviceControl.setControlCategory(ControlCategory.CONTROL_DOOR_LOCK);
            deviceControl.setConfig(setLockStateRequest.getLockState().getState());
            IOTResponse<ControlIOTDeviceResponse> iOTResponseControlIOTDevice = ((Router) DeviceFactory.resolve(IOTRouterUtils.getRouterContext(iOTRequest.getIotContext()))).controlIOTDevice(iOTRequest.clone(controlIOTDeviceRequest));
            IOTUtils.a(iOTResponseControlIOTDevice);
            SetLockStateResponse setLockStateResponse = new SetLockStateResponse();
            List<IOTResponse> controlStatus = iOTResponseControlIOTDevice.getData().getControlStatus();
            if (controlStatus == null) {
                controlStatus = Collections.emptyList();
            }
            Iterator<IOTResponse> it = controlStatus.iterator();
            while (it.hasNext()) {
                if (!IOTResponseStatus.SUCCESS.equals(it.next().getStatus())) {
                    return iOTRequest.clone(IOTResponseStatus.FAILED, new SetLockStateResponse());
                }
            }
            try {
                Thread.sleep(2800L);
            } catch (InterruptedException e11) {
                logger.d(e11.getMessage(), e11);
            }
            try {
                IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                IOTUtils.a(deviceContext);
                DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                    boolean zIsDeviceControlTimeout = setLockStateRequest.getLockState() != null ? this.iotRouterDeviceHelper.isDeviceControlTimeout(deviceContext2.getDeviceState(), ControlCategory.CONTROL_ON_OFF) : false;
                    boolean zIsAnyDeviceControlInProgress = this.iotRouterDeviceHelper.isAnyDeviceControlInProgress(deviceContext2.getDeviceState());
                    if (zIsDeviceControlTimeout) {
                        return iOTRequest.clone(IOTResponseStatus.TIMEOUT, new SetLockStateResponse());
                    }
                    lockDeviceState = deviceContext2.getDeviceState() instanceof LockDeviceState ? (LockDeviceState) deviceContext2.getDeviceState() : null;
                    if (zIsAnyDeviceControlInProgress) {
                        return iOTRequest.clone(IOTResponseStatus.PROGRESS, setLockStateResponse);
                    }
                }
            } catch (Exception e12) {
                IOTUtils.I(iOTRequest, e12);
            }
            return (lockDeviceState == null || lockDeviceState.getLockState() == null || !setLockStateRequest.getLockState().getState().equals(lockDeviceState.getLockState().getState())) ? iOTRequest.clone(IOTResponseStatus.FAILED, setLockStateResponse) : iOTRequest.clone(IOTResponseStatus.SUCCESS, setLockStateResponse);
        } catch (Exception e13) {
            return IOTUtils.I(iOTRequest, e13);
        }
    }
}
