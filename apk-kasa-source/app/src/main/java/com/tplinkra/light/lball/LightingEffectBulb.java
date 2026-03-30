package com.tplinkra.light.lball;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.LightSystemInfoResponse;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectStateRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectStateResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.StopLightingEffectExecutionRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.StopLightingEffectExecutionResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectResponse;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.light.lball.api.TPLightingEffectCommand;
import com.tplinkra.light.lball.api.TPLightingEffectUtils;
import com.tplinkra.light.lball.api.TPSmartBulbCommand;
import com.tplinkra.light.lball.api.TPSmartBulbUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffect;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class LightingEffectBulb extends SmartBulb {
    protected DeviceLightingEffectsHelper helper;
    private SDKLogger logger;

    public LightingEffectBulb(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(LightingEffectBulb.class);
        this.helper = new DeviceLightingEffectsHelper();
    }

    private LightingEffectStateMeta getLightingEffectStateMeta(j jVar) {
        if (jVar == null) {
            return null;
        }
        LightingEffectStateMeta lightingEffectStateMeta = new LightingEffectStateMeta();
        if (jVar.v("id")) {
            lightingEffectStateMeta.setId(jVar.s("id").j());
        }
        if (jVar.v(PreviewAudio.AUDIO_ENABLE)) {
            lightingEffectStateMeta.setOnOff(Integer.valueOf(jVar.s(PreviewAudio.AUDIO_ENABLE).c()));
        }
        if (jVar.v(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
            lightingEffectStateMeta.setName(jVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME).j());
        }
        if (!jVar.v("custom")) {
            return lightingEffectStateMeta;
        }
        lightingEffectStateMeta.setType(this.helper.convertCustom(Integer.valueOf(jVar.s("custom").c())));
        return lightingEffectStateMeta;
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<ExecuteLightingEffectResponse> executeLightingEffect(IOTRequest<ExecuteLightingEffectRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ExecuteLightingEffectRequest executeLightingEffectRequest = (ExecuteLightingEffectRequest) iOTRequest.getData();
            TPLightingEffectCommand tPLightingEffectCommandNewLightingEffect = TPLightingEffectUtils.newLightingEffect(LightingEffect.SetLightingEffect.class);
            DeviceLightingEffect lightingEffect = executeLightingEffectRequest.getLightingEffect();
            LightingEffect.SetLightingEffect setLightingEffect = tPLightingEffectCommandNewLightingEffect.lightingEffect.set_lighting_effect;
            TPLightingEffectUtils.convert(setLightingEffect, lightingEffect);
            if (lightingEffect.getModifySubsetBrightnessValues() != null) {
                setLightingEffect.bAdjusted = Integer.valueOf(Utils.O(lightingEffect.getModifySubsetBrightnessValues(), false) ? 1 : 0);
            }
            TPDeviceResponse tPDeviceResponseSend = TPLightingEffectUtils.getClient(iOTRequest, tPLightingEffectCommandNewLightingEffect).send();
            TPLightingEffectCommand tPLightingEffectResponse = TPLightingEffectUtils.getTPLightingEffectResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ExecuteLightingEffectResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightingEffectResponse != null ? tPLightingEffectResponse.lightingEffect.set_lighting_effect : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ExecuteLightingEffectResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb
    protected LightState getLightState(j jVar) {
        LightState lightState = super.getLightState(jVar);
        if (lightState == null) {
            return null;
        }
        j jVarU = jVar.u("lighting_effect_state");
        LightingEffectStateMeta lightingEffectStateMeta = getLightingEffectStateMeta(jVarU);
        if (lightingEffectStateMeta != null) {
            lightState.setLightingEffectState(lightingEffectStateMeta);
            if (lightingEffectStateMeta.isOn()) {
                lightState.setMode(LightMode.LIGHTING_EFFECT);
                if (jVarU.v(DefaultStatesBean.KEY_BRIGHTNESS)) {
                    lightState.setBrightness(Integer.valueOf(jVarU.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
                }
            }
        }
        return lightState;
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<GetLightingEffectStateResponse> getLightingEffectState(IOTRequest<GetLightingEffectStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightingEffectUtils.getClient(iOTRequest, TPLightingEffectUtils.newLightingEffect(LightingEffect.GetLightingEffect.class)).send();
            TPLightingEffectCommand tPLightingEffectResponse = TPLightingEffectUtils.getTPLightingEffectResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightingEffectStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightingEffectResponse != null ? tPLightingEffectResponse.lightingEffect.get_lighting_effect : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            DeviceLightingEffect deviceLightingEffectConvert = TPLightingEffectUtils.convert(tPLightingEffectResponse.lightingEffect.get_lighting_effect);
            GetLightingEffectStateResponse getLightingEffectStateResponse = new GetLightingEffectStateResponse();
            getLightingEffectStateResponse.setLightingEffect(deviceLightingEffectConvert);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightingEffectStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<GetLightingEffectUsageResponse> getLightingEffectUsage(IOTRequest<GetLightingEffectUsageRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            GetLightingEffectUsageRequest getLightingEffectUsageRequest = (GetLightingEffectUsageRequest) iOTRequest.getData();
            TPLightingEffectCommand tPLightingEffectCommandNewLightingEffect = TPLightingEffectUtils.newLightingEffect(LightingEffect.GetLightingEffectUsage.class);
            tPLightingEffectCommandNewLightingEffect.lightingEffect.get_lighting_effect_usage.f73661id = getLightingEffectUsageRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = TPLightingEffectUtils.getClient(iOTRequest, tPLightingEffectCommandNewLightingEffect).send();
            TPLightingEffectCommand tPLightingEffectResponse = TPLightingEffectUtils.getTPLightingEffectResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightingEffectUsageResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightingEffectResponse != null ? tPLightingEffectResponse.lightingEffect.get_lighting_effect_usage : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLightingEffectUsageResponse getLightingEffectUsageResponse = new GetLightingEffectUsageResponse();
            LightingEffect.GetLightingEffectUsage getLightingEffectUsage = tPLightingEffectResponse.lightingEffect.get_lighting_effect_usage;
            getLightingEffectUsageResponse.setUsed(getLightingEffectUsage.used);
            getLightingEffectUsageResponse.setUsageFlag(getLightingEffectUsage.usage_flag);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightingEffectUsageResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient((IOTRequest) iOTRequest, TPSmartBulbUtils.newSysInfoCommand(TPSmartBulbCommand.SysInfo.GetSysInfo.class), false).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            LightSystemInfoResponse lightSystemInfoResponse = new LightSystemInfoResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, lightSystemInfoResponse);
            TPSmartBulbCommand.SysInfo.GetSysInfo getSysInfo = tPSmartBulbResponse.sysInfo.get_sysinfo;
            lightSystemInfoResponse.setSoftwareVersion(getSysInfo.sw_ver);
            lightSystemInfoResponse.setHardwareVersion(getSysInfo.hw_ver);
            lightSystemInfoResponse.setModel(getSysInfo.model);
            lightSystemInfoResponse.setDeviceName(getSysInfo.description);
            lightSystemInfoResponse.setAlias(getSysInfo.alias);
            lightSystemInfoResponse.setMac(getSysInfo.mic_mac);
            lightSystemInfoResponse.setDeviceId(getSysInfo.deviceId);
            lightSystemInfoResponse.setOemId(getSysInfo.oemId);
            lightSystemInfoResponse.setHardwareId(getSysInfo.hwId);
            lightSystemInfoResponse.setRelayState(getSysInfo.relay_state);
            lightSystemInfoResponse.setIsDimmable(getSysInfo.is_dimmable);
            lightSystemInfoResponse.setIsColor(getSysInfo.is_color);
            lightSystemInfoResponse.setIsVariableColorTemp(getSysInfo.is_variable_color_temp);
            lightSystemInfoResponse.setRssi(getSysInfo.rssi);
            lightSystemInfoResponse.setActiveMode(getSysInfo.active_mode);
            lightSystemInfoResponse.setType(getSysInfo.mic_type);
            lightSystemInfoResponse.setDeviceState(getSysInfo.dev_state);
            lightSystemInfoResponse.setTerminalId(getSysInfo.tid);
            lightSystemInfoResponse.setIsSupportLightEffect(getSysInfo.LEF);
            Integer num5 = getSysInfo.lnk_on;
            if (num5 != null) {
                lightSystemInfoResponse.setLnkOn(num5);
            }
            Integer num6 = getSysInfo.fade_on_off;
            if (num6 != null) {
                lightSystemInfoResponse.setIsSupportFadeOnOff(num6);
            }
            Integer num7 = getSysInfo.re_power;
            if (num7 != null) {
                lightSystemInfoResponse.setIsSupportRePower(num7);
            }
            if (getSysInfo.light_state != null) {
                LightState lightState = new LightState();
                lightSystemInfoResponse.setLightState(lightState);
                String str2 = getSysInfo.light_state.mode;
                if (str2 != null) {
                    lightState.setMode(LightMode.fromValue(str2));
                }
                lightState.setRelayState(getSysInfo.light_state.on_off);
                lightSystemInfoResponse.setRelayState(getSysInfo.light_state.on_off);
                Integer num8 = getSysInfo.light_state.hue;
                if (num8 != null) {
                    lightState.setHue(num8);
                }
                Integer num9 = getSysInfo.light_state.saturation;
                if (num9 != null) {
                    lightState.setSaturation(num9);
                }
                Integer num10 = getSysInfo.light_state.color_temp;
                if (num10 != null) {
                    lightState.setColorTemperature(num10);
                }
                Integer num11 = getSysInfo.light_state.brightness;
                if (num11 != null) {
                    lightState.setBrightness(num11);
                }
                TPSmartBulbCommand.LightState lightState2 = getSysInfo.light_state.dft_on_state;
                if (lightState2 != null && (str = lightState2.mode) != null) {
                    lightState.setMode(LightMode.fromValue(str));
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState3 = getSysInfo.light_state.dft_on_state;
                if (lightState3 != null && (num4 = lightState3.hue) != null) {
                    lightState.setHue(num4);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState4 = getSysInfo.light_state.dft_on_state;
                if (lightState4 != null && (num3 = lightState4.saturation) != null) {
                    lightState.setSaturation(num3);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState5 = getSysInfo.light_state.dft_on_state;
                if (lightState5 != null && (num2 = lightState5.color_temp) != null) {
                    lightState.setColorTemperature(num2);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState6 = getSysInfo.light_state.dft_on_state;
                if (lightState6 != null && (num = lightState6.brightness) != null) {
                    lightState.setBrightness(num);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                if (getSysInfo.lighting_effect_state != null) {
                    LightingEffectStateMeta lightingEffectStateMeta = new LightingEffectStateMeta();
                    lightingEffectStateMeta.setId(getSysInfo.lighting_effect_state.f73273id);
                    lightingEffectStateMeta.setType(this.helper.convertCustom(getSysInfo.lighting_effect_state.custom));
                    lightingEffectStateMeta.setName(getSysInfo.lighting_effect_state.name);
                    lightingEffectStateMeta.setOnOff(getSysInfo.lighting_effect_state.enable);
                    if (lightingEffectStateMeta.isOn()) {
                        lightState.setMode(LightMode.LIGHTING_EFFECT);
                        Integer num12 = getSysInfo.lighting_effect_state.brightness;
                        if (num12 != null) {
                            lightState.setBrightness(num12);
                        }
                    }
                    lightState.setLightingEffectState(lightingEffectStateMeta);
                }
            }
            ArrayList arrayList = new ArrayList();
            lightSystemInfoResponse.setPreferredStates(arrayList);
            for (TPSmartBulbCommand.PreferredState preferredState : getSysInfo.preferred_state) {
                LightState lightState7 = new LightState();
                arrayList.add(lightState7);
                lightState7.setIndex(preferredState.index);
                lightState7.setHue(preferredState.hue);
                lightState7.setSaturation(preferredState.saturation);
                lightState7.setColorTemperature(preferredState.color_temp);
                lightState7.setBrightness(preferredState.brightness);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<StopLightingEffectExecutionResponse> stopLightingEffectExecution(IOTRequest<StopLightingEffectExecutionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPLightingEffectCommand tPLightingEffectCommandNewLightingEffect = TPLightingEffectUtils.newLightingEffect(LightingEffect.SetLightingEffect.class);
            tPLightingEffectCommandNewLightingEffect.lightingEffect.set_lighting_effect.enable = 0;
            TPDeviceResponse tPDeviceResponseSend = TPLightingEffectUtils.getClient(iOTRequest, tPLightingEffectCommandNewLightingEffect).send();
            TPLightingEffectCommand tPLightingEffectResponse = TPLightingEffectUtils.getTPLightingEffectResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StopLightingEffectExecutionResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightingEffectResponse != null ? tPLightingEffectResponse.lightingEffect.set_lighting_effect : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new StopLightingEffectExecutionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<SyncLightingEffectResponse> syncLightingEffect(IOTRequest<SyncLightingEffectRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SyncLightingEffectRequest syncLightingEffectRequest = (SyncLightingEffectRequest) iOTRequest.getData();
            TPLightingEffectCommand tPLightingEffectCommandNewLightingEffect = TPLightingEffectUtils.newLightingEffect(LightingEffect.SyncLightingEffect.class);
            DeviceLightingEffect lightingEffect = syncLightingEffectRequest.getLightingEffect();
            LightingEffect.SyncLightingEffect syncLightingEffect = tPLightingEffectCommandNewLightingEffect.lightingEffect.sync_lighting_effect;
            syncLightingEffect.old_id = syncLightingEffectRequest.getTargetEffectId();
            TPLightingEffectUtils.convert(syncLightingEffect, lightingEffect);
            TPDeviceResponse tPDeviceResponseSend = TPLightingEffectUtils.getClient(iOTRequest, tPLightingEffectCommandNewLightingEffect).send();
            TPLightingEffectCommand tPLightingEffectResponse = TPLightingEffectUtils.getTPLightingEffectResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SyncLightingEffectResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightingEffectResponse != null ? tPLightingEffectResponse.lightingEffect.sync_lighting_effect : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SyncLightingEffectResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest) {
        try {
            IOTResponse<GetLightStateResponse> lightState = super.getLightState(iOTRequest);
            if (IOTUtils.Q(lightState)) {
                LightState state = lightState.getData().getState();
                IOTResponse<GetLightingEffectStateResponse> lightingEffectState = getLightingEffectState(iOTRequest.getIotContext());
                if (IOTUtils.Q(lightingEffectState)) {
                    DeviceLightingEffect lightingEffect = lightingEffectState.getData().getLightingEffect();
                    LightingEffectStateMeta lightingEffectStateMetaConvertLightingEffectStateMeta = this.helper.convertLightingEffectStateMeta(lightingEffect);
                    lightingEffectStateMetaConvertLightingEffectStateMeta.setOnOff(lightingEffect.getOnOff());
                    if (lightingEffectStateMetaConvertLightingEffectStateMeta.isOn()) {
                        Integer numConvertOverallBrightness = this.helper.convertOverallBrightness(lightingEffect);
                        if (numConvertOverallBrightness != null) {
                            state.setBrightness(numConvertOverallBrightness);
                        }
                        state.setMode(LightMode.LIGHTING_EFFECT);
                    }
                    state.setLightingEffectState(lightingEffectStateMetaConvertLightingEffectStateMeta);
                }
            }
            return lightState;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    protected IOTResponse<GetLightingEffectStateResponse> getLightingEffectState(IOTContext iOTContext) {
        return getLightingEffectState(IOTRequest.builder().request(new GetLightingEffectStateRequest()).iotContext(iOTContext).build());
    }
}
