package com.tplinkra.light.iotrouter;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetBrightnessResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceResponse;
import com.tplinkra.iot.devices.router.impl.DeviceControl;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.router.iotrouter.IOTRouterDeviceHelper;
import com.tplinkra.tpcommon.tprouter.TPRouterUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterLight extends AbstractLight {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterLight.class);
    private IOTRouterDeviceHelper iotRouterDeviceHelper;

    public IOTRouterLight(MessageBroker messageBroker) {
        super(messageBroker);
        this.iotRouterDeviceHelper = new IOTRouterDeviceHelper();
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_LIGHT_BULB;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        checkRequired(iOTRequest);
        return this.iotRouterDeviceHelper.getDeviceContext(iOTRequest);
    }

    public String getDeviceType() {
        return DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT;
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest) {
        LightDeviceState lightDeviceState;
        try {
            checkRequired(iOTRequest);
            IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
            IOTUtils.a(deviceContext);
            DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
            if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                boolean zIsAnyDeviceControlTimeout = this.iotRouterDeviceHelper.isAnyDeviceControlTimeout(deviceContext2.getDeviceState());
                boolean zIsAnyDeviceControlInProgress = this.iotRouterDeviceHelper.isAnyDeviceControlInProgress(deviceContext2.getDeviceState());
                if (zIsAnyDeviceControlTimeout) {
                    return iOTRequest.clone(IOTResponseStatus.TIMEOUT, new GetLightStateResponse());
                }
                if (zIsAnyDeviceControlInProgress) {
                    GetLightStateResponse getLightStateResponse = new GetLightStateResponse();
                    if ((deviceContext2.getDeviceState() instanceof LightDeviceState) && (lightDeviceState = (LightDeviceState) deviceContext2.getDeviceState()) != null) {
                        getLightStateResponse.setState(lightDeviceState.getLightState());
                    }
                    return iOTRequest.clone(IOTResponseStatus.PROGRESS, getLightStateResponse);
                }
            }
            GetLightStateResponse getLightStateResponse2 = new GetLightStateResponse();
            LightState lightState = new LightState();
            getLightStateResponse2.setState(lightState);
            if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                try {
                    LightState lightState2 = ((LightDeviceState) deviceContext2.getDeviceState()).getLightState();
                    lightState.setMode(lightState2.getMode());
                    lightState.setColorTemperature(lightState2.getColorTemperature());
                    lightState.setHue(lightState2.getHue());
                    lightState.setSaturation(lightState2.getSaturation());
                    lightState.setBrightness(lightState2.getBrightness());
                    lightState.setRelayState(lightState2.getRelayState());
                } catch (ClassCastException e11) {
                    return IOTUtils.I(iOTRequest, e11);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightStateResponse2);
        } catch (Exception e12) {
            return IOTUtils.I(iOTRequest, e12);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetBrightnessRequest setBrightnessRequest = (SetBrightnessRequest) iOTRequest.getData();
            if (setBrightnessRequest.getBrightness() != null) {
                Integer brightness = setBrightnessRequest.getBrightness();
                if (brightness.intValue() <= 0) {
                    brightness = 0;
                }
                TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
                transitionLightStateRequest.setBrightness(brightness);
                transitionLightStateRequest.setTransitionPeriod(setBrightnessRequest.getTransitionPeriod());
                transitionLightStateRequest.setIgnoreDefault(setBrightnessRequest.getIgnoreDefault());
                IOTResponse iOTResponseTransitionLightState = transitionLightState(iOTRequest.clone(transitionLightStateRequest));
                IOTResponseStatus status = iOTResponseTransitionLightState.getStatus();
                IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
                if (status != iOTResponseStatus) {
                    return iOTResponseTransitionLightState;
                }
                TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponseTransitionLightState.getData();
                SetBrightnessResponse setBrightnessResponse = new SetBrightnessResponse();
                setBrightnessResponse.setLightState(transitionLightStateResponse.getLightState());
                return iOTRequest.clone(iOTResponseStatus, setBrightnessResponse);
            }
            if (setBrightnessRequest.getDelta() == null) {
                return iOTRequest.clone(new InvalidRequestException("Invalid request: either brightness or delta percentage is required"));
            }
            IOTResponse lightState = getLightState(iOTRequest.clone(new GetLightStateRequest()));
            IOTResponseStatus status2 = lightState.getStatus();
            IOTResponseStatus iOTResponseStatus2 = IOTResponseStatus.SUCCESS;
            if (status2 != iOTResponseStatus2) {
                return lightState;
            }
            Integer numValueOf = Integer.valueOf(((GetLightStateResponse) lightState.getData()).getState().getBrightness().intValue() + setBrightnessRequest.getDelta().intValue());
            int i11 = 1;
            if (numValueOf.intValue() <= 0) {
                numValueOf = 0;
                i11 = 0;
            }
            TransitionLightStateRequest transitionLightStateRequest2 = new TransitionLightStateRequest();
            transitionLightStateRequest2.setRelayState(i11);
            transitionLightStateRequest2.setBrightness(numValueOf);
            transitionLightStateRequest2.setTransitionPeriod(setBrightnessRequest.getTransitionPeriod());
            IOTResponse iOTResponseTransitionLightState2 = transitionLightState(iOTRequest.clone(transitionLightStateRequest2));
            if (iOTResponseTransitionLightState2.getStatus() != iOTResponseStatus2) {
                return iOTResponseTransitionLightState2;
            }
            TransitionLightStateResponse transitionLightStateResponse2 = (TransitionLightStateResponse) iOTResponseTransitionLightState2.getData();
            SetBrightnessResponse setBrightnessResponse2 = new SetBrightnessResponse();
            setBrightnessResponse2.setLightState(transitionLightStateResponse2.getLightState());
            return iOTRequest.clone(iOTResponseStatus2, setBrightnessResponse2);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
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
    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ControlIOTDeviceRequest controlIOTDeviceRequest = new ControlIOTDeviceRequest();
            ArrayList arrayList = new ArrayList();
            controlIOTDeviceRequest.setDeviceControls(arrayList);
            DeviceControl deviceControl = new DeviceControl();
            arrayList.add(deviceControl);
            deviceControl.setControlCategory(ControlCategory.CONTROL_ON_OFF);
            if (((SetRelayStateRequest) iOTRequest.getData()).getState().intValue() == 1) {
                deviceControl.setConfig(1);
            } else {
                deviceControl.setConfig(0);
            }
            ((Router) DeviceFactory.resolve(iOTRequest.getIotContext().getDeviceContext().getParentDeviceContext())).controlIOTDevice(iOTRequest.clone(controlIOTDeviceRequest));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetRelayStateResponse());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<TransitionLightStateResponse> transitionLightState(IOTRequest<TransitionLightStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TransitionLightStateRequest transitionLightStateRequest = (TransitionLightStateRequest) iOTRequest.getData();
            ControlIOTDeviceRequest controlIOTDeviceRequest = new ControlIOTDeviceRequest();
            List<DeviceControl> listA = TPRouterUtils.a(transitionLightStateRequest);
            if (transitionLightStateRequest.getRelayState() == null) {
                Iterator<DeviceControl> it = listA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (ControlCategory.CONTROL_ON_OFF.equals(it.next().getControlCategory())) {
                        it.remove();
                        break;
                    }
                }
            }
            controlIOTDeviceRequest.setDeviceControls(listA);
            IOTResponse<ControlIOTDeviceResponse> iOTResponseControlIOTDevice = ((Router) DeviceFactory.resolve(iOTRequest.getIotContext().getDeviceContext().getParentDeviceContext())).controlIOTDevice(iOTRequest.clone(controlIOTDeviceRequest));
            IOTUtils.a(iOTResponseControlIOTDevice);
            List<IOTResponse> controlStatus = iOTResponseControlIOTDevice.getData().getControlStatus();
            if (controlStatus == null) {
                controlStatus = Collections.emptyList();
            }
            Iterator<IOTResponse> it2 = controlStatus.iterator();
            while (it2.hasNext()) {
                if (!IOTResponseStatus.SUCCESS.equals(it2.next().getStatus())) {
                    return iOTRequest.clone(IOTResponseStatus.FAILED, new TransitionLightStateResponse());
                }
            }
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e11) {
                logger.d(e11.getMessage(), e11);
            }
            try {
                IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                IOTUtils.a(deviceContext);
                DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                    boolean zIsDeviceControlTimeout = transitionLightStateRequest.getRelayState() != null ? this.iotRouterDeviceHelper.isDeviceControlTimeout(deviceContext2.getDeviceState(), ControlCategory.CONTROL_ON_OFF) : transitionLightStateRequest.getBrightness() != null ? this.iotRouterDeviceHelper.isDeviceControlTimeout(deviceContext2.getDeviceState(), ControlCategory.CONTROL_LEVEL) : false;
                    boolean zIsAnyDeviceControlInProgress = this.iotRouterDeviceHelper.isAnyDeviceControlInProgress(deviceContext2.getDeviceState());
                    if (zIsDeviceControlTimeout) {
                        return iOTRequest.clone(IOTResponseStatus.TIMEOUT, new TransitionLightStateResponse());
                    }
                    lightDeviceState = deviceContext2.getDeviceState() instanceof LightDeviceState ? (LightDeviceState) deviceContext2.getDeviceState() : null;
                    if (zIsAnyDeviceControlInProgress) {
                        TransitionLightStateResponse transitionLightStateResponse = new TransitionLightStateResponse();
                        if (lightDeviceState != null) {
                            transitionLightStateResponse.setLightState(lightDeviceState.getLightState());
                        }
                        return iOTRequest.clone(IOTResponseStatus.PROGRESS, transitionLightStateResponse);
                    }
                }
            } catch (Exception e12) {
                IOTUtils.I(iOTRequest, e12);
            }
            TransitionLightStateResponse transitionLightStateResponse2 = new TransitionLightStateResponse();
            LightState lightState = new LightState();
            transitionLightStateResponse2.setLightState(lightState);
            if (lightDeviceState == null || lightDeviceState.getLightState() == null) {
                lightState.setColorTemperature(transitionLightStateRequest.getColorTemperature());
                lightState.setHue(transitionLightStateRequest.getHue());
                lightState.setSaturation(transitionLightStateRequest.getSaturation());
                lightState.setBrightness(transitionLightStateRequest.getBrightness());
                lightState.setRelayState(transitionLightStateRequest.getRelayState());
            } else {
                LightState lightState2 = lightDeviceState.getLightState();
                lightState.setColorTemperature(lightState2.getColorTemperature());
                lightState.setHue(lightState2.getHue());
                lightState.setSaturation(lightState2.getSaturation());
                lightState.setBrightness(lightState2.getBrightness());
                lightState.setRelayState(lightState2.getRelayState());
            }
            lightState.setMode(TextUtils.a(transitionLightStateRequest.getMode()) ? LightMode.NORMAL : LightMode.fromValue(transitionLightStateRequest.getMode()));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, transitionLightStateResponse2);
        } catch (Exception e13) {
            return IOTUtils.I(iOTRequest, e13);
        }
    }
}
