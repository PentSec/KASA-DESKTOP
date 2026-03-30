package com.tplinkra.sensor.iotrouter;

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
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceResponse;
import com.tplinkra.iot.devices.router.impl.DeviceControl;
import com.tplinkra.iot.devices.sensor.AbstractSensor;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityRequest;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.router.iotrouter.IOTRouterDeviceHelper;
import com.tplinkra.router.iotrouter.api.IOTRouterUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterSensor extends AbstractSensor {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterSensor.class);
    private IOTRouterDeviceHelper iotRouterDeviceHelper;

    public IOTRouterSensor(MessageBroker messageBroker) {
        super(messageBroker);
        this.iotRouterDeviceHelper = new IOTRouterDeviceHelper();
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_SENSOR;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        checkRequired(iOTRequest);
        return this.iotRouterDeviceHelper.getDeviceContext(iOTRequest);
    }

    public String getDeviceType() {
        return DeviceRegistry.IOTROUTER_DEVICE_SENSOR;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        checkRequired(iOTRequest);
        return this.iotRouterDeviceHelper.setDeviceAlias(iOTRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.sensor.AbstractSensor, com.tplinkra.iot.devices.sensor.Sensor
    public IOTResponse<SetSensitivityResponse> setSensitivity(IOTRequest<SetSensitivityRequest> iOTRequest) {
        try {
            SetSensitivityRequest setSensitivityRequest = (SetSensitivityRequest) iOTRequest.getData();
            ControlIOTDeviceRequest controlIOTDeviceRequest = new ControlIOTDeviceRequest();
            ArrayList arrayList = new ArrayList();
            controlIOTDeviceRequest.setDeviceControls(arrayList);
            DeviceControl deviceControl = new DeviceControl();
            arrayList.add(deviceControl);
            deviceControl.setControlCategory(ControlCategory.CONTROL_TP_SENSITIVITY);
            deviceControl.setConfig(setSensitivityRequest.getSensitivity());
            IOTRequest<REQ> iOTRequestClone = iOTRequest.clone(controlIOTDeviceRequest);
            IOTResponse<ControlIOTDeviceResponse> iOTResponseControlIOTDevice = ((Router) DeviceFactory.resolve(IOTRouterUtils.getRouterContext(iOTRequest.getIotContext()))).controlIOTDevice(iOTRequestClone);
            IOTUtils.a(iOTResponseControlIOTDevice);
            SetSensitivityResponse setSensitivityResponse = new SetSensitivityResponse();
            List<IOTResponse> controlStatus = iOTResponseControlIOTDevice.getData().getControlStatus();
            if (controlStatus == null) {
                controlStatus = Collections.emptyList();
            }
            Iterator<IOTResponse> it = controlStatus.iterator();
            while (it.hasNext()) {
                if (!IOTResponseStatus.SUCCESS.equals(it.next().getStatus())) {
                    return iOTRequest.clone(IOTResponseStatus.FAILED, new SetSensitivityResponse());
                }
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e11) {
                logger.c(iOTRequestClone.getRequestId(), e11.getMessage(), e11);
            }
            try {
                IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                IOTUtils.a(deviceContext);
                DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                    boolean zIsDeviceControlTimeout = setSensitivityRequest.getSensitivity() != null ? this.iotRouterDeviceHelper.isDeviceControlTimeout(deviceContext2.getDeviceState(), ControlCategory.CONTROL_TP_SENSITIVITY) : false;
                    boolean zIsAnyDeviceControlInProgress = this.iotRouterDeviceHelper.isAnyDeviceControlInProgress(deviceContext2.getDeviceState());
                    if (zIsDeviceControlTimeout) {
                        return iOTRequest.clone(IOTResponseStatus.TIMEOUT, new SetSensitivityResponse());
                    }
                    if (zIsAnyDeviceControlInProgress) {
                        return iOTRequest.clone(IOTResponseStatus.PROGRESS, setSensitivityResponse);
                    }
                }
            } catch (Exception e12) {
                IOTUtils.I(iOTRequest, e12);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setSensitivityResponse);
        } catch (Exception e13) {
            return IOTUtils.I(iOTRequest, e13);
        }
    }
}
