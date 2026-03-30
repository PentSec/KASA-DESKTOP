package com.tplinkra.light.lball;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.DeletePresetRequest;
import com.tplinkra.iot.devices.common.DeletePresetResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightStateGroup;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.light.impl.ApplyPresetRequest;
import com.tplinkra.iot.devices.light.impl.ApplyPresetResponse;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsRequest;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsResponse;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.LightSystemInfoResponse;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.SetLightRelayStateResponse;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectStateResponse;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.light.lball.api.TPLightStripCommand;
import com.tplinkra.light.lball.api.TPLightStripUtils;
import com.tplinkra.light.lball.api.TPSmartBulbCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffectData;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class LightStrip extends LightingEffectBulb {
    private SDKLogger logger;

    class a implements Comparator<LightState> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LightState lightState, LightState lightState2) {
            return lightState.getIndex().intValue() - lightState2.getIndex().intValue();
        }
    }

    public LightStrip(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(LightStrip.class);
    }

    private List<LightState> convert(List<List<Integer>> list, Integer num, String str) {
        return this.helper.convertGroups(list, num, str);
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<ApplyPresetResponse> applyPreset(IOTRequest<ApplyPresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ApplyPresetRequest applyPresetRequest = (ApplyPresetRequest) iOTRequest.getData();
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.ApplyPreset.class);
            tPLightStripCommandNewLightStrip.lightStrip.apply_preset.index = applyPresetRequest.getIndex();
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ApplyPresetResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.apply_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ApplyPresetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeletePresetResponse> deletePreset(IOTRequest<DeletePresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeletePresetRequest deletePresetRequest = (DeletePresetRequest) iOTRequest.getData();
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.DeletePreset.class);
            tPLightStripCommandNewLightStrip.lightStrip.delete_preset.index = deletePresetRequest.getIndex();
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeletePresetResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.delete_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeletePresetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.GetDefaultBehavior.class)).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDefaultBehaviorResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.get_default_behavior : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDefaultBehaviorResponse getDefaultBehaviorResponse = new GetDefaultBehaviorResponse();
            TPLightStripCommand.LightStrip.GetDefaultBehavior getDefaultBehavior = tPLightStripResponse.lightStrip.get_default_behavior;
            if (getDefaultBehavior.hard_on != null) {
                LightState lightState = new LightState();
                getDefaultBehaviorResponse.setHardOn(lightState);
                String str = getDefaultBehavior.hard_on.mode;
                if (str != null) {
                    lightState.setMode(LightMode.fromValue(str));
                }
                lightState.setIndex(getDefaultBehavior.hard_on.index);
                lightState.setHue(getDefaultBehavior.hard_on.hue);
                lightState.setSaturation(getDefaultBehavior.hard_on.saturation);
                lightState.setColorTemperature(getDefaultBehavior.hard_on.color_temp);
                lightState.setBrightness(getDefaultBehavior.hard_on.brightness);
            }
            if (getDefaultBehavior.soft_on != null) {
                LightState lightState2 = new LightState();
                getDefaultBehaviorResponse.setSoftOn(lightState2);
                String str2 = getDefaultBehavior.soft_on.mode;
                if (str2 != null) {
                    lightState2.setMode(LightMode.fromValue(str2));
                }
                lightState2.setIndex(getDefaultBehavior.soft_on.index);
                lightState2.setHue(getDefaultBehavior.soft_on.hue);
                lightState2.setSaturation(getDefaultBehavior.soft_on.saturation);
                lightState2.setColorTemperature(getDefaultBehavior.soft_on.color_temp);
                lightState2.setBrightness(getDefaultBehavior.soft_on.brightness);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDefaultBehaviorResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightDetailsResponse> getLightDetails(IOTRequest<GetLightDetailsRequest> iOTRequest) {
        TPLightStripCommand.LightStrip.GetLightDetails getLightDetails;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.GetLightDetails.class)).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightDetailsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.get_light_details : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLightDetailsResponse getLightDetailsResponse = new GetLightDetailsResponse();
            if (tPLightStripResponse != null && (getLightDetails = tPLightStripResponse.lightStrip.get_light_details) != null) {
                getLightDetailsResponse.setColorRendringIndex(getLightDetails.color_rendering_index);
                getLightDetailsResponse.setIncandescentEquivalent(getLightDetails.incandescent_equivalent);
                getLightDetailsResponse.setLampBeamAngel(getLightDetails.lamp_beam_angle);
                getLightDetailsResponse.setMaxLumens(getLightDetails.max_lumens);
                getLightDetailsResponse.setMaxVoltage(getLightDetails.max_voltage);
                getLightDetailsResponse.setMinVoltage(getLightDetails.min_voltage);
                getLightDetailsResponse.setWattage(getLightDetails.wattage);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightDetailsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.LightingEffectBulb, com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest) {
        TPLightStripCommand.LightStrip lightStrip;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.GetLightState.class)).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.get_light_state : null);
            IOTResponse iOTResponse = iOTResponseCheckError;
            if (iOTResponseCheckError == null) {
                GetLightStateResponse getLightStateResponse = new GetLightStateResponse();
                LightState lightState = new LightState();
                getLightStateResponse.setState(lightState);
                LightStateGroup lightStateGroup = new LightStateGroup();
                getLightStateResponse.setLightStateGroup(lightStateGroup);
                if (tPLightStripResponse != null && (lightStrip = tPLightStripResponse.lightStrip) != null) {
                    TPLightStripCommand.LightStrip.GetLightState getLightState = lightStrip.get_light_state;
                    Integer numValueOf = Integer.valueOf(Utils.J(getLightState.on_off, 0));
                    lightStateGroup.setRelayState(numValueOf);
                    String value = TextUtils.a(getLightState.mode) ? LightMode.NORMAL.getValue() : getLightState.mode;
                    lightStateGroup.setMode(value);
                    lightStateGroup.setLength(getLightState.length);
                    lightStateGroup.setTransition(getLightState.transition);
                    TPLightStripCommand.LightState lightState2 = getLightState.dft_on_state;
                    List<LightState> listConvert = lightState2 != null ? convert(lightState2.groups, numValueOf, value) : convert(getLightState.groups, numValueOf, value);
                    lightStateGroup.setLightStates(listConvert);
                    if (!listConvert.isEmpty()) {
                        LightState lightState3 = listConvert.get(0);
                        lightState.merge(lightState3);
                        lightState.setStartIndex(lightState3.getStartIndex());
                        lightState.setEndIndex(lightState3.getEndIndex());
                    }
                }
                IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightStateResponse);
                IOTResponse<GetLightingEffectStateResponse> lightingEffectState = getLightingEffectState(iOTRequest.getIotContext());
                iOTResponse = iOTResponseClone;
                if (IOTUtils.Q(lightingEffectState)) {
                    DeviceLightingEffect lightingEffect = lightingEffectState.getData().getLightingEffect();
                    LightingEffectStateMeta lightingEffectStateMetaConvertLightingEffectStateMeta = this.helper.convertLightingEffectStateMeta(lightingEffect);
                    lightingEffectStateMetaConvertLightingEffectStateMeta.setOnOff(lightingEffect.getOnOff());
                    if (lightingEffectStateMetaConvertLightingEffectStateMeta.isOn()) {
                        Integer numConvertOverallBrightness = this.helper.convertOverallBrightness(lightingEffect);
                        if (numConvertOverallBrightness != null) {
                            lightState.setBrightness(numConvertOverallBrightness);
                        }
                        lightState.setMode(LightMode.LIGHTING_EFFECT);
                    }
                    lightState.setLightingEffectState(lightingEffectStateMetaConvertLightingEffectStateMeta);
                    iOTResponse = iOTResponseClone;
                }
            }
            return iOTResponse;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPreferredStateResponse> getPreferredState(IOTRequest<GetPreferredStateRequest> iOTRequest) {
        TPLightStripCommand.LightStrip lightStrip;
        TPLightStripCommand.LightStrip.GetAllPresets getAllPresets;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.GetAllPresets.class)).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPreferredStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.get_all_presets : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            GetPreferredStateResponse getPreferredStateResponse = new GetPreferredStateResponse();
            getPreferredStateResponse.setPreferredStates(arrayList);
            getPreferredStateResponse.setLightingEffectPresets(arrayList2);
            if (tPLightStripResponse != null && (lightStrip = tPLightStripResponse.lightStrip) != null && (getAllPresets = lightStrip.get_all_presets) != null) {
                for (TPLightStripCommand.Preset preset : getAllPresets.preferred_state) {
                    try {
                        LightState lightState = new LightState();
                        lightState.setIndex(preset.index);
                        if (preset.mode.intValue() == TPLightStripCommand.PresetMode.LIGHTING_EFFECT) {
                            DeviceLightingEffect deviceLightingEffectConvert = TPLightStripUtils.convert(preset);
                            deviceLightingEffectConvert.setIndex(preset.index);
                            arrayList2.add(deviceLightingEffectConvert);
                            lightState.setMode(LightMode.LIGHTING_EFFECT);
                            lightState.setLightingEffectState(this.helper.convertLightingEffectStateMeta(deviceLightingEffectConvert));
                            lightState.setBrightness(this.helper.convertOverallBrightness(deviceLightingEffectConvert));
                        } else {
                            lightState.setMode(LightMode.NORMAL);
                            lightState.setColorTemperature(preset.color_temp);
                            lightState.setHue(preset.hue);
                            lightState.setSaturation(preset.saturation);
                            lightState.setBrightness(preset.brightness);
                        }
                        arrayList.add(lightState);
                    } catch (Exception e11) {
                        this.logger.n(e11.getMessage(), e11);
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPreferredStateResponse);
        } catch (Exception e12) {
            return IOTUtils.I(iOTRequest, e12);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb
    protected List<LightState> getPreferredStates(j jVar) {
        e eVarT = jVar.t("preferred_state");
        if (eVarT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVarT.size(); i11++) {
            j jVarF = eVarT.s(i11).f();
            LightState lightState = new LightState();
            lightState.setIndex(Integer.valueOf(jVarF.s(FirebaseAnalytics.Param.INDEX).c()));
            if (jVarF.s(RtspHeaders.Values.MODE).c() == TPLightStripCommand.PresetMode.LIGHTING_EFFECT) {
                try {
                    DeviceLightingEffect deviceLightingEffectConvert = TPLightStripUtils.convert(TPLightStripUtils.getPresetResponse(jVarF.toString()));
                    lightState.setLightingEffectState(this.helper.convertLightingEffectStateMeta(deviceLightingEffectConvert));
                    lightState.setMode(LightMode.LIGHTING_EFFECT);
                    lightState.setBrightness(this.helper.convertOverallBrightness(deviceLightingEffectConvert));
                } catch (Exception e11) {
                    this.logger.n(e11.getMessage(), e11);
                }
            } else {
                lightState.setHue(Integer.valueOf(jVarF.s("hue").c()));
                lightState.setSaturation(Integer.valueOf(jVarF.s("saturation").c()));
                lightState.setColorTemperature(Integer.valueOf(jVarF.s("color_temp").c()));
                lightState.setBrightness(Integer.valueOf(jVarF.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
                lightState.setMode(LightMode.NORMAL);
            }
            arrayList.add(lightState);
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    @Override // com.tplinkra.light.lball.LightingEffectBulb, com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient((IOTRequest) iOTRequest, TPLightStripUtils.newSysInfoCommand(TPLightStripCommand.SysInfo.GetSysInfo.class), false).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            LightSystemInfoResponse lightSystemInfoResponse = new LightSystemInfoResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, lightSystemInfoResponse);
            TPLightStripCommand.SysInfo.GetSysInfo getSysInfo = tPLightStripResponse.sysInfo.get_sysinfo;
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
            lightSystemInfoResponse.setLength(getSysInfo.length);
            Integer num5 = getSysInfo.lnk_on;
            if (num5 != null) {
                lightSystemInfoResponse.setLnkOn(num5);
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
                Integer num6 = getSysInfo.light_state.hue;
                if (num6 != null) {
                    lightState.setHue(num6);
                }
                Integer num7 = getSysInfo.light_state.saturation;
                if (num7 != null) {
                    lightState.setSaturation(num7);
                }
                Integer num8 = getSysInfo.light_state.color_temp;
                if (num8 != null) {
                    lightState.setColorTemperature(num8);
                }
                Integer num9 = getSysInfo.light_state.brightness;
                if (num9 != null) {
                    lightState.setBrightness(num9);
                }
                TPLightStripCommand.LightState lightState2 = getSysInfo.light_state.dft_on_state;
                if (lightState2 != null && (str = lightState2.mode) != null) {
                    lightState.setMode(LightMode.fromValue(str));
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPLightStripCommand.LightState lightState3 = getSysInfo.light_state.dft_on_state;
                if (lightState3 != null && (num4 = lightState3.hue) != null) {
                    lightState.setHue(num4);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPLightStripCommand.LightState lightState4 = getSysInfo.light_state.dft_on_state;
                if (lightState4 != null && (num3 = lightState4.saturation) != null) {
                    lightState.setSaturation(num3);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPLightStripCommand.LightState lightState5 = getSysInfo.light_state.dft_on_state;
                if (lightState5 != null && (num2 = lightState5.color_temp) != null) {
                    lightState.setColorTemperature(num2);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPLightStripCommand.LightState lightState6 = getSysInfo.light_state.dft_on_state;
                if (lightState6 != null && (num = lightState6.brightness) != null) {
                    lightState.setBrightness(num);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                if (getSysInfo.lighting_effect_state != null) {
                    LightingEffectStateMeta lightingEffectStateMeta = new LightingEffectStateMeta();
                    lightingEffectStateMeta.setId(getSysInfo.lighting_effect_state.f73269id);
                    lightingEffectStateMeta.setType(this.helper.convertCustom(getSysInfo.lighting_effect_state.custom));
                    lightingEffectStateMeta.setName(getSysInfo.lighting_effect_state.name);
                    lightingEffectStateMeta.setOnOff(getSysInfo.lighting_effect_state.enable);
                    if (lightingEffectStateMeta.isOn()) {
                        lightState.setMode(LightMode.LIGHTING_EFFECT);
                        Integer num10 = getSysInfo.lighting_effect_state.brightness;
                        if (num10 != null) {
                            lightState.setBrightness(num10);
                        }
                    }
                    lightState.setLightingEffectState(lightingEffectStateMeta);
                }
            }
            ArrayList arrayList = new ArrayList();
            lightSystemInfoResponse.setPreferredStates(arrayList);
            for (TPLightStripCommand.Preset preset : getSysInfo.preferred_state) {
                LightState lightState7 = new LightState();
                arrayList.add(lightState7);
                lightState7.setIndex(preset.index);
                Integer num11 = preset.mode;
                if (num11 == null || num11.intValue() != TPLightStripCommand.PresetMode.LIGHTING_EFFECT) {
                    lightState7.setHue(preset.hue);
                    lightState7.setSaturation(preset.saturation);
                    lightState7.setColorTemperature(preset.color_temp);
                    lightState7.setBrightness(preset.brightness);
                    lightState7.setMode(LightMode.NORMAL);
                } else {
                    DeviceLightingEffect deviceLightingEffectConvert = TPLightStripUtils.convert(preset);
                    lightState7.setMode(LightMode.LIGHTING_EFFECT);
                    lightState7.setLightingEffectState(this.helper.convertLightingEffectStateMeta(deviceLightingEffectConvert));
                    lightState7.setBrightness(this.helper.convertOverallBrightness(deviceLightingEffectConvert));
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb
    public void populateBaseRule(TPSmartBulbCommand.Schedule.BaseRule baseRule, Schedule schedule) {
        super.populateBaseRule(baseRule, schedule);
        DeviceLightingEffect lightingEffect = schedule.getLightingEffect();
        if (lightingEffect != null) {
            baseRule.s_light.effect = new LightingEffectData();
            TPSmartBulbCommand.LightState lightState = baseRule.s_light;
            lightState.effect = TPLightStripUtils.convert(lightState.effect, lightingEffect);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb
    protected Schedule populateSchedule(TPSmartBulbCommand.Rule rule) {
        LightingEffectData lightingEffectData;
        Schedule schedulePopulateSchedule = super.populateSchedule(rule);
        TPSmartBulbCommand.LightState lightState = rule.s_light;
        if (lightState != null && (lightingEffectData = lightState.effect) != null) {
            schedulePopulateSchedule.setLightingEffect(TPLightStripUtils.convert(lightingEffectData));
        }
        return schedulePopulateSchedule;
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetDefaultBehaviorResponse> setDefaultBehavior(IOTRequest<SetDefaultBehaviorRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.SetDefaultBehavior.class);
            TPLightStripCommand.LightStrip.SetDefaultBehavior setDefaultBehavior = tPLightStripCommandNewLightStrip.lightStrip.set_default_behavior;
            if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn() != null) {
                setDefaultBehavior.soft_on = new TPLightStripCommand.PreferredState();
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getMode() != null) {
                    setDefaultBehavior.soft_on.mode = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getMode().getValue();
                }
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getIndex() != null) {
                    setDefaultBehavior.soft_on.index = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getIndex();
                }
            }
            if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn() != null) {
                setDefaultBehavior.hard_on = new TPLightStripCommand.PreferredState();
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getMode() != null) {
                    setDefaultBehavior.hard_on.mode = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getMode().getValue();
                }
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getIndex() != null) {
                    setDefaultBehavior.hard_on.index = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getIndex();
                }
            }
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDefaultBehaviorResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.set_default_behavior : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDefaultBehaviorResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.AddPreset.class);
            SetPreferredStateRequest setPreferredStateRequest = (SetPreferredStateRequest) iOTRequest.getData();
            if (setPreferredStateRequest.getLightState() != null) {
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.mode = Integer.valueOf(TPLightStripCommand.PresetMode.LIGHT_STATE);
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.index = setPreferredStateRequest.getLightState().getIndex();
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.hue = setPreferredStateRequest.getLightState().getHue();
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.saturation = setPreferredStateRequest.getLightState().getSaturation();
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.color_temp = setPreferredStateRequest.getLightState().getColorTemperature();
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.brightness = setPreferredStateRequest.getLightState().getBrightness();
            } else if (setPreferredStateRequest.getLightingEffect() != null) {
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.mode = Integer.valueOf(TPLightStripCommand.PresetMode.LIGHTING_EFFECT);
                tPLightStripCommandNewLightStrip.lightStrip.add_preset.index = setPreferredStateRequest.getLightingEffect().getIndex();
                TPLightStripUtils.convert(tPLightStripCommandNewLightStrip.lightStrip.add_preset, setPreferredStateRequest.getLightingEffect());
            }
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPreferredStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.add_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPreferredStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.SetLightState.class);
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.on_off = ((SetRelayStateRequest) iOTRequest.getData()).getState();
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRelayStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.set_light_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetLightRelayStateResponse setLightRelayStateResponse = new SetLightRelayStateResponse();
            TPLightStripCommand.LightStrip lightStrip = tPLightStripResponse.lightStrip;
            if (lightStrip != null) {
                TPLightStripCommand.LightStrip.SetLightState setLightState = lightStrip.set_light_state;
                Integer numValueOf = Integer.valueOf(Utils.J(setLightState.on_off, 0));
                String value = TextUtils.a(setLightState.mode) ? LightMode.NORMAL.getValue() : setLightState.mode;
                LightState lightState = new LightState();
                setLightRelayStateResponse.setLightState(lightState);
                TPLightStripCommand.LightState lightState2 = setLightState.dft_on_state;
                List<LightState> listConvert = lightState2 != null ? convert(lightState2.groups, numValueOf, value) : convert(setLightState.groups, numValueOf, value);
                if (!listConvert.isEmpty()) {
                    LightState lightState3 = listConvert.get(0);
                    lightState.merge(lightState3);
                    lightState.setStartIndex(lightState3.getStartIndex());
                    lightState.setEndIndex(lightState3.getEndIndex());
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setLightRelayStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.light.lball.SmartBulb, com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<TransitionLightStateResponse> transitionLightState(IOTRequest<TransitionLightStateRequest> iOTRequest) {
        try {
            TPLightStripCommand tPLightStripCommandNewLightStrip = TPLightStripUtils.newLightStrip(TPLightStripCommand.LightStrip.SetLightState.class);
            TransitionLightStateRequest transitionLightStateRequest = (TransitionLightStateRequest) iOTRequest.getData();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.saturation = transitionLightStateRequest.getSaturation();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.color_temp = transitionLightStateRequest.getColorTemperature();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.brightness = transitionLightStateRequest.getBrightness();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.on_off = transitionLightStateRequest.getRelayState();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.hue = transitionLightStateRequest.getHue();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.transition = transitionLightStateRequest.getTransitionPeriod();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.sIdx = transitionLightStateRequest.getStartIndex();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.eIdx = transitionLightStateRequest.getEndIndex();
            tPLightStripCommandNewLightStrip.lightStrip.set_light_state.ignore_default = transitionLightStateRequest.getIgnoreDefault();
            if (!Utils.h0(transitionLightStateRequest.getHex())) {
                float[] fArrA = ColorUtils.a(transitionLightStateRequest.getHex());
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.hue = Integer.valueOf(Float.valueOf(fArrA[0] * 360.0f).intValue());
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.saturation = Integer.valueOf(Float.valueOf(fArrA[1] * 100.0f).intValue());
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.brightness = Integer.valueOf(Float.valueOf(fArrA[2] * 100.0f).intValue());
            }
            LightStateGroup lightStateGroup = transitionLightStateRequest.getLightStateGroup();
            if (lightStateGroup != null) {
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.on_off = lightStateGroup.getRelayState();
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.transition = lightStateGroup.getTransition();
                tPLightStripCommandNewLightStrip.lightStrip.set_light_state.groups = this.helper.convertGroups(lightStateGroup);
            }
            TPDeviceResponse tPDeviceResponseSend = TPLightStripUtils.getClient(iOTRequest, tPLightStripCommandNewLightStrip).send();
            TPLightStripCommand tPLightStripResponse = TPLightStripUtils.getTPLightStripResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<TransitionLightStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPLightStripResponse != null ? tPLightStripResponse.lightStrip.set_light_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TransitionLightStateResponse transitionLightStateResponse = new TransitionLightStateResponse();
            TPLightStripCommand.LightStrip lightStrip = tPLightStripResponse.lightStrip;
            if (lightStrip != null) {
                TPLightStripCommand.LightStrip.SetLightState setLightState = lightStrip.set_light_state;
                LightStateGroup lightStateGroup2 = new LightStateGroup();
                transitionLightStateResponse.setLightStateGroup(lightStateGroup2);
                Integer numValueOf = Integer.valueOf(Utils.J(setLightState.on_off, 0));
                String value = TextUtils.a(setLightState.mode) ? LightMode.NORMAL.getValue() : setLightState.mode;
                lightStateGroup2.setRelayState(numValueOf);
                lightStateGroup2.setMode(value);
                LightState lightState = new LightState();
                transitionLightStateResponse.setLightState(lightState);
                TPLightStripCommand.LightState lightState2 = setLightState.dft_on_state;
                List<LightState> listConvert = lightState2 != null ? convert(lightState2.groups, numValueOf, value) : convert(setLightState.groups, numValueOf, value);
                lightStateGroup2.setLightStates(listConvert);
                if (!listConvert.isEmpty()) {
                    LightState lightState3 = listConvert.get(0);
                    lightState.merge(lightState3);
                    lightState.setStartIndex(lightState3.getStartIndex());
                    lightState.setEndIndex(lightState3.getEndIndex());
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, transitionLightStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
