package com.tplinkra.light.lball;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.color.HSB;
import com.tplinkra.common.color.RGB;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.devices.common.AccountSyncResponse;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateTimerResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteTimerRequest;
import com.tplinkra.iot.devices.common.DeleteTimerResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceCommonConstant;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.DiscoveryRequest;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsResponse;
import com.tplinkra.iot.devices.common.FadeOnOffState;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.GetLinkieOnRequest;
import com.tplinkra.iot.devices.common.GetLinkieOnResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoRequest;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.RePowerState;
import com.tplinkra.iot.devices.common.RebootRequest;
import com.tplinkra.iot.devices.common.RebootResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ResetResponse;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetBrightnessResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetLinkieOnRequest;
import com.tplinkra.iot.devices.common.SetLinkieOnResponse;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.SetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.Stat;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateTimerResponse;
import com.tplinkra.iot.devices.dimmable.Dimmable;
import com.tplinkra.iot.devices.dimmable.VariationType;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageResponse;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.devices.light.impl.CreateLightTimerRequest;
import com.tplinkra.iot.devices.light.impl.CreateLightTimerResponse;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffRequest;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffResponse;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsRequest;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsResponse;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.GetLightTimersRequest;
import com.tplinkra.iot.devices.light.impl.GetLightTimersResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionMonthlyStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.light.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.LightSystemInfoResponse;
import com.tplinkra.iot.devices.light.impl.SetColorRequest;
import com.tplinkra.iot.devices.light.impl.SetColorResponse;
import com.tplinkra.iot.devices.light.impl.SetColorTemperatureRequest;
import com.tplinkra.iot.devices.light.impl.SetColorTemperatureResponse;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.SetFadeOnOffRequest;
import com.tplinkra.iot.devices.light.impl.SetFadeOnOffResponse;
import com.tplinkra.iot.devices.light.impl.SetLightRelayStateResponse;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.light.impl.UpdateLightTimerRequest;
import com.tplinkra.iot.devices.light.impl.UpdateLightTimerResponse;
import com.tplinkra.iot.devices.light.model.LightTimer;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.light.lball.api.TPSmartBulbCommand;
import com.tplinkra.light.lball.api.TPSmartBulbUtils;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.Reboot;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.Reset;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.SetDevAlias;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.SetDevLocation;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.Weave;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.methods.Disable;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.methods.GetInfo;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.methods.SetTicket;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes7.dex */
public class SmartBulb extends AbstractLight implements Dimmable {
    private static SDKLogger logger = SDKLogger.v(SmartBulb.class);

    class a implements Comparator<LightState> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LightState lightState, LightState lightState2) {
            return lightState.getIndex().intValue() - lightState2.getIndex().intValue();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73267a;

        static {
            int[] iArr = new int[VariationType.values().length];
            f73267a = iArr;
            try {
                iArr[VariationType.brightness.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73267a[VariationType.colorTemperature.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SmartBulb(MessageBroker messageBroker) {
        super(messageBroker);
    }

    private IOTResponse<DecrementPercentageResponse> decrementBrightness(LightState lightState, IOTRequest<DecrementPercentageRequest> iOTRequest) {
        DecrementPercentageRequest decrementPercentageRequest = (DecrementPercentageRequest) iOTRequest.getData();
        Integer numValueOf = Integer.valueOf(Integer.valueOf(Utils.J(lightState.getBrightness(), 0)).intValue() - (decrementPercentageRequest.getDeltaPercentage() != null ? Integer.valueOf(decrementPercentageRequest.getDeltaPercentage().intValue()) : 25).intValue());
        if (lightState.getRelayState().intValue() != 1) {
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DecrementPercentageResponse());
        }
        SetPercentageRequest setPercentageRequest = new SetPercentageRequest();
        setPercentageRequest.setPercentage(Double.valueOf(numValueOf.doubleValue()));
        IOTResponse percentage = setPercentage(iOTRequest.clone(setPercentageRequest));
        if (percentage.getStatus() != IOTResponseStatus.SUCCESS) {
            return iOTRequest.clone(percentage.getException());
        }
        percentage.setData(new DecrementPercentageResponse());
        return percentage;
    }

    private IOTResponse<DecrementPercentageResponse> decrementColorTemperature(LightState lightState, IOTRequest<DecrementPercentageRequest> iOTRequest) {
        Integer numValueOf = Integer.valueOf(Utils.J(lightState.getColorTemperature(), 0));
        Integer numDecrementColorTemperature = TPSmartBulbUtils.decrementColorTemperature(IOTUtils.t(iOTRequest), numValueOf);
        if (lightState.getRelayState().intValue() != 0 && numValueOf.equals(numDecrementColorTemperature)) {
            DecrementPercentageResponse decrementPercentageResponse = new DecrementPercentageResponse();
            decrementPercentageResponse.setValue(numValueOf);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, decrementPercentageResponse);
        }
        SetColorTemperatureRequest setColorTemperatureRequest = new SetColorTemperatureRequest();
        setColorTemperatureRequest.setTemperature(numDecrementColorTemperature);
        IOTResponse<SetColorTemperatureResponse> colorTemperature = setColorTemperature(iOTRequest.clone(setColorTemperatureRequest));
        IOTResponseStatus status = colorTemperature.getStatus();
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
        if (status != iOTResponseStatus) {
            return iOTRequest.clone(colorTemperature.getException());
        }
        SetColorTemperatureResponse data = colorTemperature.getData();
        DecrementPercentageResponse decrementPercentageResponse2 = new DecrementPercentageResponse();
        decrementPercentageResponse2.setValue(data.getLightState().getColorTemperature());
        return iOTRequest.clone(iOTResponseStatus, decrementPercentageResponse2);
    }

    private DeviceState getDeviceState(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        LightDeviceState lightDeviceState = new LightDeviceState();
        lightDeviceState.setDeviceState(jVarU.s("dev_state").j());
        String strJ = jVarU.s("active_mode").j();
        lightDeviceState.setActiveMode(strJ);
        lightDeviceState.setUpdating(Boolean.valueOf(strJ.equalsIgnoreCase("upgrading")));
        lightDeviceState.setIsDimmable(Integer.valueOf(jVarU.s("is_dimmable").c()));
        lightDeviceState.setIsColor(Integer.valueOf(jVarU.s("is_color").c()));
        lightDeviceState.setIsVariableColorTemp(Integer.valueOf(jVarU.s("is_variable_color_temp").c()));
        if (jVarU.v(Name.LENGTH)) {
            lightDeviceState.setLength(Integer.valueOf(jVarU.s(Name.LENGTH).c()));
        }
        if (jVarU.v("LEF")) {
            lightDeviceState.setIsSupportLightEffect(Integer.valueOf(jVarU.s("LEF").c()));
        }
        if (jVarU.v("fade_on_off")) {
            lightDeviceState.setIsSupportFadeOnOff(Integer.valueOf(jVarU.s("fade_on_off").c()));
        }
        if (jVarU.v("re_power")) {
            lightDeviceState.setIsSupportRePower(Integer.valueOf(jVarU.s("re_power").c()));
        }
        lightDeviceState.setLightState(getLightState(jVarU));
        lightDeviceState.setPreferredState(getPreferredStates(jVarU));
        return lightDeviceState;
    }

    private IOTResponse<IncrementPercentageResponse> incrementBrightness(LightState lightState, IOTRequest<IncrementPercentageRequest> iOTRequest) {
        IncrementPercentageRequest incrementPercentageRequest = (IncrementPercentageRequest) iOTRequest.getData();
        Integer numValueOf = Integer.valueOf(Utils.J(lightState.getBrightness(), 0));
        Integer numValueOf2 = Integer.valueOf(incrementPercentageRequest.getDeltaPercentage().intValue());
        Integer numValueOf3 = Integer.valueOf(numValueOf.intValue() + numValueOf2.intValue());
        SetPercentageRequest setPercentageRequest = new SetPercentageRequest();
        if (lightState.getRelayState().intValue() == 0) {
            setPercentageRequest.setPercentage(Double.valueOf(numValueOf2.doubleValue()));
        } else {
            setPercentageRequest.setPercentage(Double.valueOf(numValueOf3.doubleValue()));
        }
        IOTResponse<SetPercentageResponse> percentage = setPercentage(iOTRequest.clone(setPercentageRequest));
        IOTResponseStatus status = percentage.getStatus();
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
        return status == iOTResponseStatus ? iOTRequest.clone(iOTResponseStatus, new IncrementPercentageResponse()) : iOTRequest.clone(percentage.getException());
    }

    private IOTResponse<IncrementPercentageResponse> incrementColorTemperature(LightState lightState, IOTRequest<IncrementPercentageRequest> iOTRequest) {
        Integer numValueOf = Integer.valueOf(Utils.J(lightState.getColorTemperature(), 0));
        Integer numIncrementColorTemperature = TPSmartBulbUtils.incrementColorTemperature(IOTUtils.t(iOTRequest), numValueOf);
        if (lightState.getRelayState().intValue() != 0 && numValueOf.equals(numIncrementColorTemperature)) {
            IncrementPercentageResponse incrementPercentageResponse = new IncrementPercentageResponse();
            incrementPercentageResponse.setValue(numValueOf);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, incrementPercentageResponse);
        }
        SetColorTemperatureRequest setColorTemperatureRequest = new SetColorTemperatureRequest();
        setColorTemperatureRequest.setTemperature(numIncrementColorTemperature);
        IOTResponse<SetColorTemperatureResponse> colorTemperature = setColorTemperature(iOTRequest.clone(setColorTemperatureRequest));
        IOTResponseStatus status = colorTemperature.getStatus();
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
        if (status != iOTResponseStatus) {
            return iOTRequest.clone(colorTemperature.getException());
        }
        SetColorTemperatureResponse data = colorTemperature.getData();
        IncrementPercentageResponse incrementPercentageResponse2 = new IncrementPercentageResponse();
        incrementPercentageResponse2.setValue(data.getLightState().getColorTemperature());
        return iOTRequest.clone(iOTResponseStatus, incrementPercentageResponse2);
    }

    private void populateCountDownBaseRule(TPSmartBulbCommand.CountDown.BaseRuleMethod baseRuleMethod, LightTimer lightTimer) {
        baseRuleMethod.f73270id = lightTimer.getId();
        baseRuleMethod.name = lightTimer.getName();
        baseRuleMethod.enable = Integer.valueOf(lightTimer.getEnable().booleanValue() ? 1 : 0);
        baseRuleMethod.act = Integer.valueOf(lightTimer.getAction().getValue());
        baseRuleMethod.delay = lightTimer.getDelay();
        if (lightTimer.getLightState() != null) {
            baseRuleMethod.light = new TPSmartBulbCommand.LightState();
            if (lightTimer.getLightState().getMode() != null) {
                baseRuleMethod.light.mode = lightTimer.getLightState().getMode().getValue();
            }
            baseRuleMethod.light.on_off = lightTimer.getLightState().getRelayState();
            baseRuleMethod.light.hue = lightTimer.getLightState().getHue();
            baseRuleMethod.light.saturation = lightTimer.getLightState().getSaturation();
            baseRuleMethod.light.color_temp = lightTimer.getLightState().getColorTemperature();
            baseRuleMethod.light.brightness = lightTimer.getLightState().getBrightness();
            baseRuleMethod.light.transition_period = lightTimer.getLightState().getTransitionPeriod();
        }
    }

    private LightTimer populateRule(TPSmartBulbCommand.CountDown.Rule rule) {
        LightTimer lightTimer = new LightTimer();
        lightTimer.setId(rule.f73272id);
        lightTimer.setName(rule.name);
        lightTimer.setDelay(rule.delay);
        lightTimer.setEnable(Boolean.valueOf(rule.enable.intValue() == 1));
        lightTimer.setRemain(rule.remain);
        Integer num = rule.act;
        if (num != null) {
            lightTimer.setAction(Action.fromValue(num.intValue()));
        }
        if (rule.light != null) {
            LightState lightState = new LightState();
            lightTimer.setLightState(lightState);
            String str = rule.light.mode;
            if (str != null) {
                lightState.setMode(LightMode.fromValue(str));
            }
            lightState.setRelayState(rule.light.on_off);
            lightState.setHue(rule.light.hue);
            lightState.setSaturation(rule.light.saturation);
            lightState.setColorTemperature(rule.light.color_temp);
            lightState.setBrightness(rule.light.brightness);
            lightState.setTransitionPeriod(rule.light.transition_period);
        }
        return lightTimer;
    }

    private void writeLegacyDeviceURL(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.LegacySetServerURL.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            tPSmartBulbCommandNewCloudCommand.cloud.set_server_url.server = IOTUtils.y(deviceServer);
            if (deviceServer.contains("devs-beta")) {
                tPSmartBulbCommandNewCloudCommand.cloud.set_sefserver_url = new TPSmartBulbCommand.Cloud.LegacySetServerURL();
                tPSmartBulbCommandNewCloudCommand.cloud.set_sefserver_url.server = "deventry-beta.tplinkcloud.com";
            }
            TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCloudCommand).send();
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.AccountSync.class);
            if (((AccountSyncRequest) iOTRequest.getData()).getNewKlap() == null || !((AccountSyncRequest) iOTRequest.getData()).getNewKlap().booleanValue()) {
                tPSmartBulbCommandNewCloudCommand.cloud.account_sync.username_md5 = ((AccountSyncRequest) iOTRequest.getData()).getUsernameMd5();
                tPSmartBulbCommandNewCloudCommand.cloud.account_sync.pwd_md5 = ((AccountSyncRequest) iOTRequest.getData()).getPasswordMd5();
            } else {
                tPSmartBulbCommandNewCloudCommand.cloud.account_sync.username_sha1 = ((AccountSyncRequest) iOTRequest.getData()).getUsernameSha1();
                tPSmartBulbCommandNewCloudCommand.cloud.account_sync.pwd_sha1 = ((AccountSyncRequest) iOTRequest.getData()).getPasswordSha1();
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCloudCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AccountSyncResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.account_sync : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AccountSyncResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.Bind.class);
            tPSmartBulbCommandNewCloudCommand.cloud.bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            tPSmartBulbCommandNewCloudCommand.cloud.bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCloudCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponse;
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            if (schedule == null) {
                return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: schedule"));
            }
            populateBaseRule(tPSmartBulbCommandNewScheduleCommand.schedule.add_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
                String str = tPSmartBulbResponse.schedule.add_rule.f73275id;
                if (str != null) {
                    createScheduledEventResponse.setId(str);
                }
                String str2 = tPSmartBulbResponse.schedule.add_rule.conflict_id;
                iOTResponse = iOTResponseClone;
                if (str2 != null) {
                    createScheduledEventResponse.setConflictId(str2);
                    iOTResponse = iOTResponseClone;
                }
            } else {
                iOTResponseCheckError.setData(createScheduledEventResponse);
                iOTResponse = iOTResponseCheckError;
            }
            return iOTResponse;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<CreateLightTimerResponse> createTimer(IOTRequest<CreateLightTimerRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        try {
            checkRequired(iOTRequest);
            CreateLightTimerRequest createLightTimerRequest = (CreateLightTimerRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewCountDownCommand = TPSmartBulbUtils.newCountDownCommand(TPSmartBulbCommand.CountDown.AddRule.class);
            LightTimer timer = createLightTimerRequest.getTimer();
            if (timer == null) {
                throw new InvalidRequestException("data.timers is required");
            }
            if (tPSmartBulbCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(tPSmartBulbCommandNewCountDownCommand.count_down.add_rule, timer);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCountDownCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.count_down.add_rule : null);
            CreateTimerResponse createTimerResponse = new CreateTimerResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createTimerResponse);
            } else {
                iOTResponseCheckError.setData(createTimerResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            if (tPSmartBulbResponse != null) {
                String str = tPSmartBulbResponse.count_down.add_rule.f73270id;
                if (str != null) {
                    createTimerResponse.setId(str);
                }
                String str2 = tPSmartBulbResponse.count_down.add_rule.conflict_id;
                if (str2 != null) {
                    createTimerResponse.setConflictId(str2);
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<DecrementPercentageResponse> decrementPercentage(IOTRequest<DecrementPercentageRequest> iOTRequest) {
        VariationType facet = ((DecrementPercentageRequest) iOTRequest.getData()).getFacet();
        IOTResponse systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
        if (systemInfo.getStatus() != IOTResponseStatus.SUCCESS) {
            return systemInfo;
        }
        LightState lightState = ((LightSystemInfoResponse) systemInfo.getData()).getLightState();
        int i11 = b.f73267a[facet.ordinal()];
        return i11 != 1 ? i11 != 2 ? iOTRequest.clone(new InvalidRequestException("Facet not supported")) : decrementColorTemperature(lightState, iOTRequest) : decrementBrightness(lightState, iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.DeleteAllRules.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.delete_all_rules : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newCountDownCommand(TPSmartBulbCommand.CountDown.DeleteAllRules.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllTimersResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.count_down.delete_all_rules : null);
            DeleteAllTimersResponse deleteAllTimersResponse = new DeleteAllTimersResponse();
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, deleteAllTimersResponse);
            }
            iOTResponseCheckError.setData(deleteAllTimersResponse);
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.DeleteRule.class);
            tPSmartBulbCommandNewScheduleCommand.schedule.delete_rule.f73276id = deleteScheduledEventRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteTimerResponse> deleteTimer(IOTRequest<DeleteTimerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteTimerRequest deleteTimerRequest = (DeleteTimerRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewCountDownCommand = TPSmartBulbUtils.newCountDownCommand(TPSmartBulbCommand.CountDown.DeleteRule.class);
            if (tPSmartBulbCommandNewCountDownCommand != null) {
                tPSmartBulbCommandNewCountDownCommand.count_down.delete_rule.f73271id = deleteTimerRequest.getId();
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCountDownCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteTimerResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.count_down.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteTimerResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<DisableThirdPartyIntegrationResponse> disableThirdPartyIntegration(IOTRequest<DisableThirdPartyIntegrationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newWeaveCommand(Disable.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DisableThirdPartyIntegrationResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.weave.disable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DisableThirdPartyIntegrationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<EnableThirdPartyIntegrationResponse> enableThirdPartyIntegration(IOTRequest<EnableThirdPartyIntegrationRequest> iOTRequest) {
        Weave weave;
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewWeaveCommand = TPSmartBulbUtils.newWeaveCommand(SetTicket.class);
            tPSmartBulbCommandNewWeaveCommand.weave.set_ticket.ticket = ((EnableThirdPartyIntegrationRequest) iOTRequest.getData()).getTicket();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewWeaveCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EnableThirdPartyIntegrationResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.weave.set_ticket : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            EnableThirdPartyIntegrationResponse enableThirdPartyIntegrationResponse = new EnableThirdPartyIntegrationResponse();
            if (tPSmartBulbResponse != null && (weave = tPSmartBulbResponse.weave) != null) {
                enableThirdPartyIntegrationResponse.setStatus(weave.set_ticket.status);
                enableThirdPartyIntegrationResponse.setErrorCode(tPSmartBulbResponse.weave.set_ticket.error_code);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, enableThirdPartyIntegrationResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newEmeterCommand(TPSmartBulbCommand.Emeter.EraseEmeterStat.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ErasePowerConsumptionStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.emeter.erase_emeter_stat : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ErasePowerConsumptionStatsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.EraseRuntimeStat.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EraseRuntimeStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.erase_runtime_stat : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EraseRuntimeStatsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.GetInfo.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            TPSmartBulbCommand.Cloud cloud = tPSmartBulbResponse.cloud;
            if (cloud != null) {
                TPSmartBulbCommand.Cloud.GetInfo getInfo = cloud.get_info;
                getCloudInfoResponse.setCertificationStatus(getInfo.illegalType);
                getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fwDIPage);
                getCloudInfoResponse.setFwNotifyType(getInfo.fwNotifyType);
                getCloudInfoResponse.setIsBinded(Boolean.valueOf(getInfo.binded.intValue() == 1));
                getCloudInfoResponse.setIsCloudConnectionActive(Boolean.valueOf(getInfo.cld_connection.intValue() == 1));
                getCloudInfoResponse.setServer(getInfo.server);
                getCloudInfoResponse.setStopConnect(getInfo.stopConnect);
                getCloudInfoResponse.setTcspInfo(getInfo.tcspInfo);
                getCloudInfoResponse.setTcspStatus(getInfo.tcspStatus);
                getCloudInfoResponse.setUsername(getInfo.username);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.GetDefaultBehavior.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDefaultBehaviorResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.get_default_behavior : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDefaultBehaviorResponse getDefaultBehaviorResponse = new GetDefaultBehaviorResponse();
            TPSmartBulbCommand.LightingService.GetDefaultBehavior getDefaultBehavior = tPSmartBulbResponse.lightingservice.get_default_behavior;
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
            String str3 = getDefaultBehavior.re_power_type;
            if (str3 != null) {
                getDefaultBehaviorResponse.setRePowerState(RePowerState.fromValue(str3));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDefaultBehaviorResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_LIGHT_BULB;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        deviceContext.setDeviceState(getDeviceState(jVarS0));
        return deviceContext;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.SMARTBULB";
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetFadeOnOffResponse> getFadeOnOff(IOTRequest<GetFadeOnOffRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.GetFadeOnOff.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetFadeOnOffResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.get_fade_on_off_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetFadeOnOffResponse getFadeOnOffResponse = new GetFadeOnOffResponse();
            TPSmartBulbCommand.LightingService.GetFadeOnOff getFadeOnOff = tPSmartBulbResponse.lightingservice.get_fade_on_off_info;
            if (getFadeOnOff.on_state != null) {
                FadeOnOffState fadeOnOffState = new FadeOnOffState();
                getFadeOnOffResponse.setFadeOn(fadeOnOffState);
                fadeOnOffState.setEnable(getFadeOnOff.on_state.enable);
                fadeOnOffState.setDuration(getFadeOnOff.on_state.duration);
                fadeOnOffState.setMaxDuration(getFadeOnOff.on_state.max_duration);
            }
            if (getFadeOnOff.off_state != null) {
                FadeOnOffState fadeOnOffState2 = new FadeOnOffState();
                getFadeOnOffResponse.setFadeOff(fadeOnOffState2);
                fadeOnOffState2.setEnable(getFadeOnOff.off_state.enable);
                fadeOnOffState2.setDuration(getFadeOnOff.off_state.duration);
                fadeOnOffState2.setMaxDuration(getFadeOnOff.off_state.max_duration);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getFadeOnOffResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetFirmwareListResponse> getFirmwareList(IOTRequest<GetFirmwareListRequest> iOTRequest) {
        List<j> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.GetIntlFwList.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetFirmwareListResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.get_intl_fw_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetFirmwareListResponse getFirmwareListResponse = new GetFirmwareListResponse();
            ArrayList arrayList = new ArrayList();
            getFirmwareListResponse.setFwList(arrayList);
            TPSmartBulbCommand.Cloud.GetIntlFwList getIntlFwList = tPSmartBulbResponse.cloud.get_intl_fw_list;
            if (getIntlFwList != null && (list = getIntlFwList.fw_list) != null) {
                for (j jVar : list) {
                    Firmware firmware = new Firmware();
                    arrayList.add(firmware);
                    if (jVar.v(DeviceCommonConstant.KEY_FW_TYPE)) {
                        firmware.setFwType(Integer.valueOf(jVar.s(DeviceCommonConstant.KEY_FW_TYPE).c()));
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_VER)) {
                        firmware.setFwVersion(jVar.s(DeviceCommonConstant.KEY_FW_VER).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_DATE)) {
                        firmware.setFwReleaseDate(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_DATE).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_URL)) {
                        firmware.setFwUrl(jVar.s(DeviceCommonConstant.KEY_FW_URL).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_LOG)) {
                        firmware.setFwReleaseLog(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_LOG).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_LOG_URL)) {
                        firmware.setFwReleaseLogUrl(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_LOG_URL).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_LOCATION)) {
                        firmware.setFwLocation(Integer.valueOf(jVar.s(DeviceCommonConstant.KEY_FW_LOCATION).c()));
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getFirmwareListResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightDetailsResponse> getLightDetails(IOTRequest<GetLightDetailsRequest> iOTRequest) {
        TPSmartBulbCommand.LightingService lightingService;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.GetLightDetails.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightDetailsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.get_light_details : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLightDetailsResponse getLightDetailsResponse = new GetLightDetailsResponse();
            if (tPSmartBulbResponse != null && (lightingService = tPSmartBulbResponse.lightingservice) != null) {
                TPSmartBulbCommand.LightingService.GetLightDetails getLightDetails = lightingService.get_light_details;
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

    protected LightState getLightState(j jVar) {
        j jVarU = jVar.u("light_state");
        if (jVarU == null) {
            return null;
        }
        LightState lightState = new LightState();
        lightState.setRelayState(Integer.valueOf(jVarU.s("on_off").c()));
        if (lightState.getRelayState().intValue() != 1) {
            jVarU = jVarU.s("dft_on_state").f();
        }
        lightState.setMode(LightMode.fromValue(jVarU.s(RtspHeaders.Values.MODE).j()));
        lightState.setHue(Integer.valueOf(jVarU.s("hue").c()));
        lightState.setSaturation(Integer.valueOf(jVarU.s("saturation").c()));
        lightState.setColorTemperature(Integer.valueOf(jVarU.s("color_temp").c()));
        lightState.setBrightness(Integer.valueOf(jVarU.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
        return lightState;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetLinkieOnResponse> getLinkieOn(IOTRequest<GetLinkieOnRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetLinkieOn.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLinkieOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_lnk_on : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.System.GetLinkieOn getLinkieOn = tPSmartPlugResponse.system.get_lnk_on;
            GetLinkieOnResponse getLinkieOnResponse = new GetLinkieOnResponse();
            getLinkieOnResponse.setLnkOn(getLinkieOn.lnk_on);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLinkieOnResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        TPSmartBulbCommand.Schedule.GetNextAction getNextAction;
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.GetNextAction.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetNextScheduledEventResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.get_next_action : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetNextScheduledEventResponse getNextScheduledEventResponse = new GetNextScheduledEventResponse();
            if (tPSmartBulbResponse != null && (getNextAction = tPSmartBulbResponse.schedule.get_next_action) != null) {
                int iIntValue = getNextAction.err_code.intValue();
                if (iIntValue != 0) {
                    return iOTRequest.clone(iIntValue, tPSmartBulbResponse.schedule.get_next_action.err_msg);
                }
                TPSmartBulbCommand.Schedule.GetNextAction getNextAction2 = tPSmartBulbResponse.schedule.get_next_action;
                NextAction nextAction = new NextAction();
                nextAction.setId(getNextAction2.f73277id);
                nextAction.setScheduleTime(getNextAction2.schd_time);
                nextAction.setType(getNextAction2.type);
                nextAction.setAction(getNextAction2.action);
                if (getNextAction2.light != null) {
                    LightState lightState = new LightState();
                    String str = getNextAction2.light.mode;
                    if (str != null) {
                        lightState.setMode(LightMode.fromValue(str));
                    }
                    lightState.setRelayState(getNextAction2.light.on_off);
                    lightState.setHue(getNextAction2.light.hue);
                    lightState.setSaturation(getNextAction2.light.saturation);
                    lightState.setColorTemperature(getNextAction2.light.color_temp);
                    lightState.setBrightness(getNextAction2.light.brightness);
                    lightState.setTransitionPeriod(getNextAction2.light.transition_period);
                    nextAction.setData(lightState);
                }
                getNextScheduledEventResponse.setNextScheduledEvent(nextAction);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNextScheduledEventResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPowerConsumptionDailyStatsResponse> getPowerConsumptionDailyStats(IOTRequest<GetPowerConsumptionDailyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewEmeterCommand = TPSmartBulbUtils.newEmeterCommand(TPSmartBulbCommand.Emeter.GetDayStat.class);
            tPSmartBulbCommandNewEmeterCommand.emeter.get_daystat.year = ((GetPowerConsumptionDailyStatsRequest) iOTRequest.getData()).getYear();
            tPSmartBulbCommandNewEmeterCommand.emeter.get_daystat.month = ((GetPowerConsumptionDailyStatsRequest) iOTRequest.getData()).getMonth();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewEmeterCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerConsumptionDailyStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.emeter.get_daystat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerConsumptionDailyStatsResponse getPowerConsumptionDailyStatsResponse = new GetPowerConsumptionDailyStatsResponse();
            TPSmartBulbCommand.Emeter emeter = tPSmartBulbResponse.emeter;
            if (emeter != null) {
                TPSmartBulbCommand.Emeter.GetDayStat getDayStat = emeter.get_daystat;
                ArrayList arrayList = new ArrayList();
                getPowerConsumptionDailyStatsResponse.setStats(arrayList);
                List<j> list = getDayStat.day_list;
                if (list != null) {
                    for (j jVar : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        if (jVar.v("year")) {
                            stat.setYear(Integer.valueOf(jVar.s("year").c()));
                        }
                        if (jVar.v("month")) {
                            stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                        }
                        if (jVar.v("day")) {
                            stat.setDay(Integer.valueOf(jVar.s("day").c()));
                        }
                        if (jVar.v("energy_wh")) {
                            stat.setStat(Double.valueOf(jVar.s("energy_wh").b()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerConsumptionDailyStatsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPowerConsumptionMonthlyStatsResponse> getPowerConsumptionMonthlyStats(IOTRequest<GetPowerConsumptionMonthlyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewEmeterCommand = TPSmartBulbUtils.newEmeterCommand(TPSmartBulbCommand.Emeter.GetMonthStat.class);
            tPSmartBulbCommandNewEmeterCommand.emeter.get_monthstat.year = ((GetPowerConsumptionMonthlyStatsRequest) iOTRequest.getData()).getYear();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewEmeterCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerConsumptionMonthlyStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.emeter.get_monthstat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerConsumptionMonthlyStatsResponse getPowerConsumptionMonthlyStatsResponse = new GetPowerConsumptionMonthlyStatsResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerConsumptionMonthlyStatsResponse);
            TPSmartBulbCommand.Emeter.GetMonthStat getMonthStat = tPSmartBulbResponse.emeter.get_monthstat;
            ArrayList arrayList = new ArrayList();
            getPowerConsumptionMonthlyStatsResponse.setStats(arrayList);
            if (getMonthStat.month_list != null) {
                for (int i11 = 0; i11 < getMonthStat.month_list.size(); i11++) {
                    Stat stat = new Stat();
                    arrayList.add(stat);
                    j jVar = getMonthStat.month_list.get(i11);
                    stat.setYear(Utils.U(jVar, "year"));
                    stat.setMonth(Utils.U(jVar, "month"));
                    stat.setStat(Utils.T(jVar, "energy_wh"));
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPreferredStateResponse> getPreferredState(IOTRequest<GetPreferredStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.GetPreferredState.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPreferredStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.get_preferred_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPreferredStateResponse getPreferredStateResponse = new GetPreferredStateResponse();
            TPSmartBulbCommand.LightingService.GetPreferredState getPreferredState = tPSmartBulbResponse.lightingservice.get_preferred_state;
            ArrayList arrayList = new ArrayList();
            getPreferredStateResponse.setPreferredStates(arrayList);
            for (TPSmartBulbCommand.PreferredState preferredState : getPreferredState.states) {
                LightState lightState = new LightState();
                arrayList.add(lightState);
                lightState.setIndex(preferredState.index);
                lightState.setHue(preferredState.hue);
                lightState.setSaturation(preferredState.saturation);
                lightState.setColorTemperature(preferredState.color_temp);
                lightState.setBrightness(preferredState.brightness);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPreferredStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    protected List<LightState> getPreferredStates(j jVar) {
        e eVarT = jVar.t("preferred_state");
        if (eVarT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVarT.size(); i11++) {
            LightState lightState = new LightState();
            j jVarF = eVarT.s(i11).f();
            lightState.setIndex(Integer.valueOf(jVarF.s(FirebaseAnalytics.Param.INDEX).c()));
            lightState.setHue(Integer.valueOf(jVarF.s("hue").c()));
            lightState.setSaturation(Integer.valueOf(jVarF.s("saturation").c()));
            lightState.setColorTemperature(Integer.valueOf(jVarF.s("color_temp").c()));
            lightState.setBrightness(Integer.valueOf(jVarF.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
            arrayList.add(lightState);
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRealTimePowerConsumptionResponse> getRealTimePowerConsumption(IOTRequest<GetRealTimePowerConsumptionRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newEmeterCommand(TPSmartBulbCommand.Emeter.GetRealTime.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRealTimePowerConsumptionResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.emeter.get_realtime : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRealTimePowerConsumptionResponse getRealTimePowerConsumptionResponse = new GetRealTimePowerConsumptionResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getRealTimePowerConsumptionResponse);
            getRealTimePowerConsumptionResponse.setPower(Double.valueOf(tPSmartBulbResponse.emeter.get_realtime.power_mw.doubleValue() / 1000.0d));
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.GetDayStat.class);
            tPSmartBulbCommandNewScheduleCommand.schedule.get_daystat.year = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getYear();
            tPSmartBulbCommandNewScheduleCommand.schedule.get_daystat.month = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getMonth();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRuntimeDailyStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.get_daystat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRuntimeDailyStatsResponse getRuntimeDailyStatsResponse = new GetRuntimeDailyStatsResponse();
            TPSmartBulbCommand.Schedule schedule = tPSmartBulbResponse.schedule;
            if (schedule != null) {
                TPSmartBulbCommand.Schedule.GetDayStat getDayStat = schedule.get_daystat;
                ArrayList arrayList = new ArrayList();
                getRuntimeDailyStatsResponse.setStats(arrayList);
                List<j> list = getDayStat.day_list;
                if (list != null) {
                    for (j jVar : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        if (jVar.v("year")) {
                            stat.setYear(Integer.valueOf(jVar.s("year").c()));
                        }
                        if (jVar.v("month")) {
                            stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                        }
                        if (jVar.v("day")) {
                            stat.setDay(Integer.valueOf(jVar.s("day").c()));
                        }
                        if (jVar.v("time")) {
                            stat.setStat(Double.valueOf(jVar.s("time").b()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getRuntimeDailyStatsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRuntimeMonthlyStatsResponse> getRuntimeMonthlyStats(IOTRequest<GetRuntimeMonthlyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.GetMonthStat.class);
            tPSmartBulbCommandNewScheduleCommand.schedule.get_monthstat.year = ((GetRuntimeMonthlyStatsRequest) iOTRequest.getData()).getYear();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRuntimeMonthlyStatsResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.get_monthstat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRuntimeMonthlyStatsResponse getRuntimeMonthlyStatsResponse = new GetRuntimeMonthlyStatsResponse();
            TPSmartBulbCommand.Schedule schedule = tPSmartBulbResponse.schedule;
            if (schedule != null) {
                TPSmartBulbCommand.Schedule.GetMonthStat getMonthStat = schedule.get_monthstat;
                ArrayList arrayList = new ArrayList();
                getRuntimeMonthlyStatsResponse.setStats(arrayList);
                List<j> list = getMonthStat.month_list;
                if (list != null) {
                    for (j jVar : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        if (jVar.v("year")) {
                            stat.setYear(Integer.valueOf(jVar.s("year").c()));
                        }
                        if (jVar.v("month")) {
                            stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                        }
                        if (jVar.v("time")) {
                            stat.setStat(Double.valueOf(jVar.s("time").b()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getRuntimeMonthlyStatsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.GetRules.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            TPSmartBulbCommand.Schedule schedule = tPSmartBulbResponse.schedule;
            if (schedule != null) {
                TPSmartBulbCommand.Schedule.GetRules getRules = schedule.get_rules;
                ArrayList arrayList = new ArrayList();
                Iterator<TPSmartBulbCommand.Rule> it = getRules.rule_list.iterator();
                while (it.hasNext()) {
                    arrayList.add(populateSchedule(it.next()));
                }
                getScheduleResponse.setScheduleList(arrayList);
                getScheduleResponse.setEnable(Boolean.valueOf(Utils.J(tPSmartBulbResponse.schedule.get_rules.enable, 0) > 0));
                getScheduleResponse.setVersion(tPSmartBulbResponse.schedule.get_rules.version);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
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

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetThirdPartyIntegrationInfoResponse> getThirdPartyIntegrationInfo(IOTRequest<GetThirdPartyIntegrationInfoRequest> iOTRequest) {
        Weave weave;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newWeaveCommand(GetInfo.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetThirdPartyIntegrationInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.weave.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetThirdPartyIntegrationInfoResponse getThirdPartyIntegrationInfoResponse = new GetThirdPartyIntegrationInfoResponse();
            if (tPSmartBulbResponse != null && (weave = tPSmartBulbResponse.weave) != null) {
                getThirdPartyIntegrationInfoResponse.setDeamonRunning(weave.get_info.daemon_running);
                getThirdPartyIntegrationInfoResponse.setRegistration(tPSmartBulbResponse.weave.get_info.registration);
                getThirdPartyIntegrationInfoResponse.setRegistrationStatus(tPSmartBulbResponse.weave.get_info.reg_status);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getThirdPartyIntegrationInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newTimeSettingCommand(TPSmartBulbCommand.TimeSetting.GetTime.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.timeSetting.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            TPSmartBulbCommand.TimeSetting timeSetting = tPSmartBulbResponse.timeSetting;
            if (timeSetting != null) {
                TPSmartBulbCommand.TimeSetting.GetTime getTime = timeSetting.get_time;
                getTimeResponse.setYear(getTime.year);
                getTimeResponse.setMonth(getTime.month);
                getTimeResponse.setDay(getTime.mday);
                getTimeResponse.setHour(getTime.hour);
                getTimeResponse.setMinutes(getTime.min);
                getTimeResponse.setSeconds(getTime.sec);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newTimeSettingCommand(TPSmartBulbCommand.TimeSetting.GetTimeZone.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.timeSetting.get_timezone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            TPSmartBulbCommand.TimeSetting timeSetting = tPSmartBulbResponse.timeSetting;
            if (timeSetting != null) {
                Integer num = timeSetting.get_timezone.index;
                TimeZone timeZoneFromId = num != null ? TimeZone.fromId(num.intValue()) : null;
                if (timeZoneFromId != null) {
                    String strResolveStandardIdFromTimeZone = TimeZone.resolveStandardIdFromTimeZone(timeZoneFromId);
                    getTimeZoneResponse.setTimezoneId(strResolveStandardIdFromTimeZone);
                    if (Utils.k0(strResolveStandardIdFromTimeZone)) {
                        getTimeZoneResponse.setUtcOffset(TimeZone.getOffsetFromStandardId(strResolveStandardIdFromTimeZone));
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightTimersResponse> getTimers(IOTRequest<GetLightTimersRequest> iOTRequest) {
        TPSmartBulbCommand.CountDown countDown;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newCountDownCommand(TPSmartBulbCommand.CountDown.GetRules.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightTimersResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.count_down.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLightTimersResponse getLightTimersResponse = new GetLightTimersResponse();
            if (tPSmartBulbResponse != null && (countDown = tPSmartBulbResponse.count_down) != null) {
                TPSmartBulbCommand.CountDown.GetRules getRules = countDown.get_rules;
                ArrayList arrayList = new ArrayList();
                List<TPSmartBulbCommand.CountDown.Rule> list = getRules.rule_list;
                if (list != null) {
                    Iterator<TPSmartBulbCommand.CountDown.Rule> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(populateRule(it.next()));
                    }
                }
                getLightTimersResponse.setTimers(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightTimersResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newSoftAPOnboardingCommand(TPSmartBulbCommand.SoftAPOnboarding.GetStaInfo.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetWiFiInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.softAPOnboarding.get_stainfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetWiFiInfoResponse getWiFiInfoResponse = new GetWiFiInfoResponse();
            ArrayList arrayList = new ArrayList();
            getWiFiInfoResponse.setWifiInfoList(arrayList);
            TPSmartBulbCommand.SoftAPOnboarding.GetStaInfo getStaInfo = tPSmartBulbResponse.softAPOnboarding.get_stainfo;
            if (getStaInfo != null) {
                AccessPoint accessPoint = new AccessPoint();
                accessPoint.setSsid(getStaInfo.ssid);
                Integer num = getStaInfo.key_type;
                if (num != null) {
                    accessPoint.setKeyType(AccessPointKeyType.fromId(num));
                }
                Integer num2 = getStaInfo.rssi;
                if (num2 != null) {
                    accessPoint.setRssi(num2);
                } else {
                    IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                    IOTUtils.a(deviceContext);
                    DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                    accessPoint.setMacAddress(deviceContext2.getDeviceAddress());
                    accessPoint.setRssi(deviceContext2.getRSSI());
                }
                arrayList.add(accessPoint);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getWiFiInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<IncrementPercentageResponse> incrementPercentage(IOTRequest<IncrementPercentageRequest> iOTRequest) {
        IOTResponse systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
        if (systemInfo.getStatus() != IOTResponseStatus.SUCCESS) {
            return systemInfo;
        }
        LightState lightState = ((LightSystemInfoResponse) systemInfo.getData()).getLightState();
        int i11 = b.f73267a[((IncrementPercentageRequest) iOTRequest.getData()).getFacet().ordinal()];
        return i11 != 1 ? i11 != 2 ? iOTRequest.clone(new InvalidRequestException("Facet not supported")) : incrementColorTemperature(lightState, iOTRequest) : incrementBrightness(lightState, iOTRequest);
    }

    public void populateBaseRule(TPSmartBulbCommand.Schedule.BaseRule baseRule, Schedule schedule) {
        baseRule.f73275id = schedule.getId();
        baseRule.name = schedule.getName();
        baseRule.enable = Integer.valueOf(schedule.getEnabled().booleanValue() ? 1 : 0);
        baseRule.stime_opt = Integer.valueOf(schedule.getTimeOption().getValue());
        baseRule.eoffset = schedule.getEoffset();
        baseRule.soffset = schedule.getSoffset();
        baseRule.smin = schedule.getMin();
        baseRule.sact = Integer.valueOf(schedule.getAction().getValue());
        baseRule.etime_opt = Integer.valueOf(Schedule.TimeOption.NONE.getValue());
        baseRule.emin = 0;
        baseRule.eact = Integer.valueOf(Action.NONE.getValue());
        baseRule.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
        baseRule.year = schedule.getYear();
        baseRule.month = schedule.getMonth();
        baseRule.day = schedule.getDay();
        baseRule.wday = schedule.getWday();
        baseRule.remain = schedule.getRemain();
        if (schedule.getLightState() != null) {
            baseRule.s_light = new TPSmartBulbCommand.LightState();
            if (schedule.getLightState().getMode() != null) {
                baseRule.s_light.mode = schedule.getLightState().getMode().getValue();
            }
            baseRule.s_light.on_off = schedule.getLightState().getRelayState();
            baseRule.s_light.hue = schedule.getLightState().getHue();
            baseRule.s_light.saturation = schedule.getLightState().getSaturation();
            baseRule.s_light.color_temp = schedule.getLightState().getColorTemperature();
            baseRule.s_light.brightness = schedule.getLightState().getBrightness();
            baseRule.s_light.transition_period = schedule.getLightState().getTransitionPeriod();
        }
    }

    protected Schedule populateSchedule(TPSmartBulbCommand.Rule rule) {
        Schedule schedule = new Schedule();
        schedule.setId(rule.f73274id);
        schedule.setName(rule.name);
        schedule.setEnabled(Boolean.valueOf(rule.enable.intValue() == 1));
        schedule.setRepeating(Boolean.valueOf(rule.repeat.intValue() == 1));
        schedule.setMin(rule.smin);
        schedule.setSoffset(rule.soffset);
        Integer num = rule.stime_opt;
        if (num != null) {
            schedule.setTimeOption(Schedule.TimeOption.fromValue(num.intValue()));
        }
        Integer num2 = rule.sact;
        if (num2 != null) {
            schedule.setAction(Action.fromValue(num2.intValue()));
        }
        schedule.setYear(rule.year);
        schedule.setMonth(rule.month);
        schedule.setDay(rule.day);
        List<Integer> list = rule.wday;
        if (list != null) {
            schedule.setWday(list);
        }
        if (rule.s_light != null) {
            LightState lightState = new LightState();
            schedule.setLightState(lightState);
            String str = rule.s_light.mode;
            if (str != null) {
                lightState.setMode(LightMode.fromValue(str));
            }
            lightState.setRelayState(rule.s_light.on_off);
            lightState.setHue(rule.s_light.hue);
            lightState.setSaturation(rule.s_light.saturation);
            lightState.setColorTemperature(rule.s_light.color_temp);
            lightState.setBrightness(rule.s_light.brightness);
            lightState.setTransitionPeriod(rule.s_light.transition_period);
        }
        return schedule;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<RebootResponse> reboot(IOTRequest<RebootRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewSystemCommand = TPSmartBulbUtils.newSystemCommand(Reboot.class);
            tPSmartBulbCommandNewSystemCommand.system.reboot.delay = Integer.valueOf(((RebootRequest) iOTRequest.getData()).getDelay());
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSystemCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<RebootResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.reboot : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RebootResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewSystemCommand = TPSmartBulbUtils.newSystemCommand(Reset.class);
            tPSmartBulbCommandNewSystemCommand.system.reset.no_reboot = ((ResetRequest) iOTRequest.getData()).getNoReboot();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSystemCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.reset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewSoftAPOnboardingCommand = TPSmartBulbUtils.newSoftAPOnboardingCommand(TPSmartBulbCommand.SoftAPOnboarding.GetScanInfo.class);
            tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.get_scaninfo.refresh = ((ScanWiFiRequest) iOTRequest.getData()).getRefresh();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSoftAPOnboardingCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ScanWiFiResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.softAPOnboarding.get_scaninfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
            TPSmartBulbCommand.SoftAPOnboarding softAPOnboarding = tPSmartBulbResponse.softAPOnboarding;
            if (softAPOnboarding != null) {
                TPSmartBulbCommand.SoftAPOnboarding.GetScanInfo getScanInfo = softAPOnboarding.get_scaninfo;
                ArrayList arrayList = new ArrayList();
                scanWiFiResponse.setAccessPoints(arrayList);
                if (getScanInfo != null) {
                    Integer num = getScanInfo.wpa3_support;
                    if (num == null) {
                        scanWiFiResponse.setWpa3Support(null);
                    } else {
                        int iIntValue = num.intValue();
                        boolean z11 = true;
                        if (iIntValue != 1) {
                            z11 = false;
                        }
                        scanWiFiResponse.setWpa3Support(Boolean.valueOf(z11));
                    }
                    List<j> list = getScanInfo.ap_list;
                    if (list != null) {
                        for (j jVar : list) {
                            AccessPoint accessPoint = new AccessPoint();
                            if (jVar.v("ssid")) {
                                accessPoint.setSsid(jVar.s("ssid").j());
                            }
                            if (jVar.v("bssid")) {
                                accessPoint.setBssid(jVar.s("bssid").j());
                            }
                            if (jVar.v("key_type")) {
                                accessPoint.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(jVar.s("key_type").c())));
                            }
                            if (jVar.v("cipher_type")) {
                                accessPoint.setCipherType(AccessPointCipherType.fromId(Integer.valueOf(jVar.s("cipher_type").c())));
                            }
                            if (jVar.v("channel")) {
                                accessPoint.setChannel(Integer.valueOf(jVar.s("channel").c()));
                            }
                            if (jVar.v("rssi")) {
                                accessPoint.setRssi(Integer.valueOf(jVar.s("rssi").c()));
                            }
                            arrayList.add(accessPoint);
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, scanWiFiResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest) {
        try {
            SetBrightnessRequest setBrightnessRequest = (SetBrightnessRequest) iOTRequest.getData();
            if (setBrightnessRequest.getBrightness() != null) {
                int i11 = 1;
                Integer numValueOf = Integer.valueOf(Math.min(100, setBrightnessRequest.getBrightness().intValue()));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = 0;
                    i11 = 0;
                }
                TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
                transitionLightStateRequest.setRelayState(i11);
                transitionLightStateRequest.setBrightness(numValueOf);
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
            LightState state = ((GetLightStateResponse) lightState.getData()).getState();
            Integer brightness = state.getBrightness();
            Integer delta = setBrightnessRequest.getDelta();
            if (state.getRelayState().intValue() == 0 && delta.intValue() <= 0) {
                SetBrightnessResponse setBrightnessResponse2 = new SetBrightnessResponse();
                setBrightnessResponse2.setLightState(state);
                return iOTRequest.clone(iOTResponseStatus2, setBrightnessResponse2);
            }
            Integer numValueOf2 = Integer.valueOf(Math.min(100, Integer.valueOf(brightness.intValue() + delta.intValue()).intValue()));
            int i12 = 1;
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = 0;
                i12 = 0;
            }
            TransitionLightStateRequest transitionLightStateRequest2 = new TransitionLightStateRequest();
            transitionLightStateRequest2.setRelayState(i12);
            transitionLightStateRequest2.setBrightness(numValueOf2);
            transitionLightStateRequest2.setTransitionPeriod(setBrightnessRequest.getTransitionPeriod());
            transitionLightStateRequest2.setIgnoreDefault(setBrightnessRequest.getIgnoreDefault());
            IOTResponse iOTResponseTransitionLightState2 = transitionLightState(iOTRequest.clone(transitionLightStateRequest2));
            if (iOTResponseTransitionLightState2.getStatus() != iOTResponseStatus2) {
                return iOTResponseTransitionLightState2;
            }
            TransitionLightStateResponse transitionLightStateResponse2 = (TransitionLightStateResponse) iOTResponseTransitionLightState2.getData();
            SetBrightnessResponse setBrightnessResponse3 = new SetBrightnessResponse();
            setBrightnessResponse3.setLightState(transitionLightStateResponse2.getLightState());
            return iOTRequest.clone(iOTResponseStatus2, setBrightnessResponse3);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetColorResponse> setColor(IOTRequest<SetColorRequest> iOTRequest) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        try {
            SetColorRequest setColorRequest = (SetColorRequest) iOTRequest.getData();
            TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
            HSB hsb = setColorRequest.getHSB();
            if (hsb == null) {
                RGB rgb = setColorRequest.getRGB();
                if (rgb == null) {
                    if (Utils.h0(setColorRequest.getHex())) {
                        throw new InvalidRequestException("Mandatory Parameters missing : hsb,rgb,hex one of them is required");
                    }
                    rgb = ColorUtils.b(setColorRequest.getHex());
                }
                float[] fArrE = ColorUtils.e(rgb);
                iIntValue = new Float(fArrE[0] * 360.0f).intValue();
                iIntValue2 = new Float(fArrE[1] * 100.0f).intValue();
                iIntValue3 = new Float(fArrE[2] * 100.0f).intValue();
            } else {
                if (hsb.getHue() == null || hsb.getSaturation() == null) {
                    iIntValue = 0;
                    iIntValue2 = 0;
                } else {
                    iIntValue = hsb.getHue().intValue();
                    iIntValue2 = hsb.getSaturation().intValue();
                }
                iIntValue3 = hsb.getBrightness() != null ? hsb.getBrightness().intValue() : -1;
            }
            if (iIntValue3 != -1) {
                transitionLightStateRequest.setBrightness(Integer.valueOf(iIntValue3));
            }
            transitionLightStateRequest.setRelayState(1);
            transitionLightStateRequest.setIgnoreDefault(1);
            transitionLightStateRequest.setHue(Integer.valueOf(iIntValue));
            transitionLightStateRequest.setSaturation(Integer.valueOf(iIntValue2));
            transitionLightStateRequest.setColorTemperature(0);
            transitionLightStateRequest.setTransitionPeriod(setColorRequest.getTransitionPeriod());
            IOTResponse iOTResponseTransitionLightState = transitionLightState(iOTRequest.clone(transitionLightStateRequest));
            IOTResponseStatus status = iOTResponseTransitionLightState.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status != iOTResponseStatus) {
                return iOTResponseTransitionLightState;
            }
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponseTransitionLightState.getData();
            SetColorResponse setColorResponse = new SetColorResponse();
            setColorResponse.setLightState(transitionLightStateResponse.getLightState());
            return iOTRequest.clone(iOTResponseStatus, setColorResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetColorTemperatureResponse> setColorTemperature(IOTRequest<SetColorTemperatureRequest> iOTRequest) {
        SetColorTemperatureRequest setColorTemperatureRequest = (SetColorTemperatureRequest) iOTRequest.getData();
        Integer[] temperatureRange = TPSmartBulbUtils.getTemperatureRange(IOTUtils.t(iOTRequest));
        Integer temperature = setColorTemperatureRequest.getTemperature();
        if (temperature.intValue() < temperatureRange[0].intValue()) {
            temperature = temperatureRange[0];
        }
        if (temperature.intValue() > temperatureRange[1].intValue()) {
            temperature = temperatureRange[1];
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setColorTemperature(temperature);
        transitionLightStateRequest.setTransitionPeriod(setColorTemperatureRequest.getTransitionPeriod());
        transitionLightStateRequest.setRelayState(1);
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setHue(0);
        transitionLightStateRequest.setSaturation(0);
        IOTResponse iOTResponseTransitionLightState = transitionLightState(iOTRequest.clone(transitionLightStateRequest));
        IOTResponseStatus status = iOTResponseTransitionLightState.getStatus();
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
        if (status != iOTResponseStatus) {
            return iOTResponseTransitionLightState;
        }
        TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponseTransitionLightState.getData();
        SetColorTemperatureResponse setColorTemperatureResponse = new SetColorTemperatureResponse();
        setColorTemperatureResponse.setLightState(transitionLightStateResponse.getLightState());
        return iOTRequest.clone(iOTResponseStatus, setColorTemperatureResponse);
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetDefaultBehaviorResponse> setDefaultBehavior(IOTRequest<SetDefaultBehaviorRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewLightingServiceCommand = TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.SetDefaultBehavior.class);
            TPSmartBulbCommand.LightingService.SetDefaultBehavior setDefaultBehavior = tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_default_behavior;
            if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn() != null) {
                setDefaultBehavior.soft_on = new TPSmartBulbCommand.PreferredState();
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getMode() != null) {
                    setDefaultBehavior.soft_on.mode = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getMode().getValue();
                }
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getIndex() != null) {
                    setDefaultBehavior.soft_on.index = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getSoftOn().getIndex();
                }
            }
            if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn() != null) {
                setDefaultBehavior.hard_on = new TPSmartBulbCommand.PreferredState();
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getMode() != null) {
                    setDefaultBehavior.hard_on.mode = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getMode().getValue();
                }
                if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getIndex() != null) {
                    setDefaultBehavior.hard_on.index = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getHardOn().getIndex();
                }
            }
            if (((SetDefaultBehaviorRequest) iOTRequest.getData()).getRePowerState() != null) {
                setDefaultBehavior.re_power_type = ((SetDefaultBehaviorRequest) iOTRequest.getData()).getRePowerState().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewLightingServiceCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDefaultBehaviorResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.set_default_behavior : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDefaultBehaviorResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewSystemCommand = TPSmartBulbUtils.newSystemCommand(SetDevAlias.class);
            tPSmartBulbCommandNewSystemCommand.system.set_dev_alias.alias = ((SetDeviceAliasRequest) iOTRequest.getData()).getAlias();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSystemCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceAliasResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.set_dev_alias : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewSystemCommand = TPSmartBulbUtils.newSystemCommand(SetDevLocation.class);
            Double latitude = ((SetDeviceLocationRequest) iOTRequest.getData()).getLatitude();
            Double longitude = ((SetDeviceLocationRequest) iOTRequest.getData()).getLongitude();
            Double dValueOf = Double.valueOf(latitude.doubleValue() * 10000.0d);
            Double dValueOf2 = Double.valueOf(longitude.doubleValue() * 10000.0d);
            tPSmartBulbCommandNewSystemCommand.system.set_dev_location.latitude_i = Integer.valueOf(dValueOf.intValue());
            tPSmartBulbCommandNewSystemCommand.system.set_dev_location.longitude_i = Integer.valueOf(dValueOf2.intValue());
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSystemCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceLocationResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.set_dev_location : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceLocationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.SetServerURL.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            tPSmartBulbCommandNewCloudCommand.cloud.set_n_server_url = new TPSmartBulbCommand.Cloud.SetServerURL();
            tPSmartBulbCommandNewCloudCommand.cloud.set_n_server_url.server = deviceServer;
            if (deviceServer.contains("devs-beta")) {
                tPSmartBulbCommandNewCloudCommand.cloud.set_n_sefserver_url = new TPSmartBulbCommand.Cloud.SetServerURL();
                tPSmartBulbCommandNewCloudCommand.cloud.set_n_sefserver_url.server = "n-deventry-beta.tplinkcloud.com";
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCloudCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            writeLegacyDeviceURL(iOTRequest);
            IOTResponse<SetDeviceServerResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.set_server_url : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetFadeOnOffResponse> setFadeOnOff(IOTRequest<SetFadeOnOffRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewLightingServiceCommand = TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.SetFadeOnOff.class);
            TPSmartBulbCommand.LightingService.SetFadeOnOff setFadeOnOff = tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_fade_on_off_info;
            if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOn() != null) {
                setFadeOnOff.on_state = new FadeOnOffState();
                if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOn().getEnable() != null) {
                    setFadeOnOff.on_state.enable = ((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOn().getEnable();
                }
                if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOn().getDuration() != null) {
                    setFadeOnOff.on_state.duration = ((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOn().getDuration();
                }
            }
            if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOff() != null) {
                setFadeOnOff.off_state = new FadeOnOffState();
                if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOff().getEnable() != null) {
                    setFadeOnOff.off_state.enable = ((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOff().getEnable();
                }
                if (((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOff().getDuration() != null) {
                    setFadeOnOff.off_state.duration = ((SetFadeOnOffRequest) iOTRequest.getData()).getFadeOff().getDuration();
                }
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewLightingServiceCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetFadeOnOffResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.set_fade_on_off_info : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetFadeOnOffResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetLinkieOnResponse> setLinkieOn(IOTRequest<SetLinkieOnRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetLinkieOn.class);
            tPSmartPlugCommandNewSystemCommand.system.set_lnk_on.lnk_on = ((SetLinkieOnRequest) iOTRequest.getData()).getLnkOn();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLinkieOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_lnk_on : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLinkieOnResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmable.Dimmable
    public IOTResponse<SetPercentageResponse> setPercentage(IOTRequest<SetPercentageRequest> iOTRequest) {
        SetPercentageRequest setPercentageRequest = (SetPercentageRequest) iOTRequest.getData();
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        if (setPercentageRequest.getPercentage().doubleValue() <= 0.0d) {
            transitionLightStateRequest.setRelayState(0);
        } else {
            transitionLightStateRequest.setBrightness(Integer.valueOf(setPercentageRequest.getPercentage().doubleValue() > 100.0d ? 100 : setPercentageRequest.getPercentage().intValue()));
            transitionLightStateRequest.setRelayState(1);
            transitionLightStateRequest.setIgnoreDefault(1);
        }
        return transitionLightState(iOTRequest.clone(transitionLightStateRequest));
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            SetPreferredStateRequest setPreferredStateRequest = (SetPreferredStateRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewLightingServiceCommand = TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.SetPreferredState.class);
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_preferred_state.index = setPreferredStateRequest.getLightState().getIndex();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_preferred_state.hue = setPreferredStateRequest.getLightState().getHue();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_preferred_state.saturation = setPreferredStateRequest.getLightState().getSaturation();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_preferred_state.color_temp = setPreferredStateRequest.getLightState().getColorTemperature();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.set_preferred_state.brightness = setPreferredStateRequest.getLightState().getBrightness();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewLightingServiceCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPreferredStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.set_preferred_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPreferredStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand tPSmartBulbCommandNewLightingServiceCommand = TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.TransitionLightState.class);
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.on_off = ((SetRelayStateRequest) iOTRequest.getData()).getState();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.transition_period = ((SetRelayStateRequest) iOTRequest.getData()).getTransitionPeriod();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewLightingServiceCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRelayStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.transition_light_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetLightRelayStateResponse setLightRelayStateResponse = new SetLightRelayStateResponse();
            TPSmartBulbCommand.LightingService lightingService = tPSmartBulbResponse.lightingservice;
            if (lightingService != null) {
                TPSmartBulbCommand.LightingService.TransitionLightState transitionLightState = lightingService.transition_light_state;
                LightState lightState = new LightState();
                setLightRelayStateResponse.setLightState(lightState);
                TPSmartBulbCommand.LightState lightState2 = transitionLightState.dft_on_state;
                if (lightState2 != null) {
                    lightState.setColorTemperature(lightState2.color_temp);
                    lightState.setHue(transitionLightState.dft_on_state.hue);
                    lightState.setSaturation(transitionLightState.dft_on_state.saturation);
                    lightState.setBrightness(transitionLightState.dft_on_state.brightness);
                    String str = transitionLightState.dft_on_state.mode;
                    if (str != null) {
                        lightState.setMode(LightMode.fromValue(str));
                    }
                } else {
                    lightState.setColorTemperature(transitionLightState.color_temp);
                    lightState.setHue(transitionLightState.hue);
                    lightState.setSaturation(transitionLightState.saturation);
                    lightState.setBrightness(transitionLightState.brightness);
                    String str2 = transitionLightState.mode;
                    if (str2 != null) {
                        lightState.setMode(LightMode.fromValue(str2));
                    }
                }
                lightState.setRelayState(transitionLightState.on_off);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setLightRelayStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.SetOverallEnable.class);
            tPSmartBulbCommandNewScheduleCommand.schedule.set_overall_enable.enable = ((SetScheduleRequest) iOTRequest.getData()).getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetScheduleResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.set_overall_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetScheduleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            IOTUtils.b(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            TPSmartBulbCommand tPSmartBulbCommandNewTimeSettingCommand = TPSmartBulbUtils.newTimeSettingCommand(TPSmartBulbCommand.TimeSetting.SetTimeZone.class);
            Calendar calendar = Calendar.getInstance();
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.year = Integer.valueOf(calendar.get(1));
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.month = Integer.valueOf(calendar.get(2) + 1);
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.mday = Integer.valueOf(calendar.get(5));
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.hour = Integer.valueOf(calendar.get(11));
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.min = Integer.valueOf(calendar.get(12));
            tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.sec = Integer.valueOf(calendar.get(13));
            TimeZone timeZoneResolveFromStandardId = TimeZone.resolveFromStandardId(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId());
            if (timeZoneResolveFromStandardId != null) {
                tPSmartBulbCommandNewTimeSettingCommand.timeSetting.set_timezone.index = Integer.valueOf(timeZoneResolveFromStandardId.getId());
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewTimeSettingCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.timeSetting.set_timezone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPSmartBulbCommand tPSmartBulbCommandNewSoftAPOnboardingCommand = TPSmartBulbUtils.newSoftAPOnboardingCommand(TPSmartBulbCommand.SoftAPOnboarding.SetStaInfo.class);
            tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.ssid = ((SetWiFiInfoRequest) iOTRequest.getData()).getSsid();
            if (((SetWiFiInfoRequest) iOTRequest.getData()).getKeyType() != null) {
                tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.key_type = Integer.valueOf(((SetWiFiInfoRequest) iOTRequest.getData()).getKeyType().getId());
            }
            if (((SetWiFiInfoRequest) iOTRequest.getData()).getCipherType() != null) {
                tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.cipher_type = Integer.valueOf(((SetWiFiInfoRequest) iOTRequest.getData()).getCipherType().getId());
            }
            tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.password = ((SetWiFiInfoRequest) iOTRequest.getData()).getPassword();
            tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.key_index = ((SetWiFiInfoRequest) iOTRequest.getData()).getKeyIndex();
            tPSmartBulbCommandNewSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.wep_mode = ((SetWiFiInfoRequest) iOTRequest.getData()).getWepMode();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewSoftAPOnboardingCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetWiFiInfoResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.softAPOnboarding.set_stainfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetWiFiInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<TransitionLightStateResponse> transitionLightState(IOTRequest<TransitionLightStateRequest> iOTRequest) {
        try {
            TPSmartBulbCommand tPSmartBulbCommandNewLightingServiceCommand = TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.TransitionLightState.class);
            TransitionLightStateRequest transitionLightStateRequest = (TransitionLightStateRequest) iOTRequest.getData();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.mode = transitionLightStateRequest.getMode();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.saturation = transitionLightStateRequest.getSaturation();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.color_temp = transitionLightStateRequest.getColorTemperature();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.brightness = transitionLightStateRequest.getBrightness();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.on_off = transitionLightStateRequest.getRelayState();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.hue = transitionLightStateRequest.getHue();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.transition_period = transitionLightStateRequest.getTransitionPeriod();
            tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.ignore_default = transitionLightStateRequest.getIgnoreDefault();
            if (transitionLightStateRequest.getDeltaBrightness() != null) {
                tPSmartBulbCommandNewLightingServiceCommand.lightingservice.adjust_light_brightness = new TPSmartBulbCommand.LightingService.AdjustLightBrightness();
                tPSmartBulbCommandNewLightingServiceCommand.lightingservice.adjust_light_brightness.delta = transitionLightStateRequest.getDeltaBrightness();
            }
            if (!Utils.h0(transitionLightStateRequest.getHex())) {
                float[] fArrA = ColorUtils.a(transitionLightStateRequest.getHex());
                tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.hue = Integer.valueOf(Float.valueOf(fArrA[0] * 360.0f).intValue());
                tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.saturation = Integer.valueOf(Float.valueOf(fArrA[1] * 100.0f).intValue());
                tPSmartBulbCommandNewLightingServiceCommand.lightingservice.transition_light_state.brightness = Integer.valueOf(Float.valueOf(fArrA[2] * 100.0f).intValue());
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewLightingServiceCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<TransitionLightStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.transition_light_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TransitionLightStateResponse transitionLightStateResponse = new TransitionLightStateResponse();
            TPSmartBulbCommand.LightingService lightingService = tPSmartBulbResponse.lightingservice;
            if (lightingService != null) {
                TPSmartBulbCommand.LightingService.TransitionLightState transitionLightState = lightingService.transition_light_state;
                LightState lightState = new LightState();
                transitionLightStateResponse.setLightState(lightState);
                TPSmartBulbCommand.LightState lightState2 = transitionLightState.dft_on_state;
                if (lightState2 != null) {
                    lightState.setColorTemperature(lightState2.color_temp);
                    lightState.setHue(transitionLightState.dft_on_state.hue);
                    lightState.setSaturation(transitionLightState.dft_on_state.saturation);
                    lightState.setBrightness(transitionLightState.dft_on_state.brightness);
                    String str = transitionLightState.dft_on_state.mode;
                    if (str != null) {
                        lightState.setMode(LightMode.fromValue(str));
                    }
                } else {
                    lightState.setColorTemperature(transitionLightState.color_temp);
                    lightState.setHue(transitionLightState.hue);
                    lightState.setSaturation(transitionLightState.saturation);
                    lightState.setBrightness(transitionLightState.brightness);
                    String str2 = transitionLightState.mode;
                    if (str2 != null) {
                        lightState.setMode(LightMode.fromValue(str2));
                    }
                }
                lightState.setRelayState(transitionLightState.on_off);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, transitionLightStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.Unbind.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UnbindCloudResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.unbind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return new SmartBulbFirmwareUpgradeAgent(iOTRequest).send();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponse;
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewScheduleCommand = TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(tPSmartBulbCommandNewScheduleCommand.schedule.edit_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewScheduleCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
                String str = tPSmartBulbResponse.schedule.edit_rule.conflict_id;
                iOTResponse = iOTResponseClone;
                if (str != null) {
                    updateScheduledEventResponse.setConflictId(str);
                    iOTResponse = iOTResponseClone;
                }
            } else {
                iOTResponseCheckError.setData(updateScheduledEventResponse);
                iOTResponse = iOTResponseCheckError;
            }
            return iOTResponse;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<UpdateLightTimerResponse> updateTimer(IOTRequest<UpdateLightTimerRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        String str;
        try {
            checkRequired(iOTRequest);
            UpdateLightTimerRequest updateLightTimerRequest = (UpdateLightTimerRequest) iOTRequest.getData();
            TPSmartBulbCommand tPSmartBulbCommandNewCountDownCommand = TPSmartBulbUtils.newCountDownCommand(TPSmartBulbCommand.CountDown.EditRule.class);
            LightTimer timer = updateLightTimerRequest.getTimer();
            IOTUtils.b(timer, "data.timer");
            if (tPSmartBulbCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(tPSmartBulbCommandNewCountDownCommand.count_down.edit_rule, timer);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, tPSmartBulbCommandNewCountDownCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.count_down.edit_rule : null);
            UpdateTimerResponse updateTimerResponse = new UpdateTimerResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateTimerResponse);
            } else {
                iOTResponseCheckError.setData(updateTimerResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            if (tPSmartBulbResponse != null && (str = tPSmartBulbResponse.count_down.edit_rule.conflict_id) != null) {
                updateTimerResponse.setConflictId(str);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            IOTResponse<GetSystemInfoResponse> systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
            IOTResponseStatus status = systemInfo.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                LightSystemInfoResponse lightSystemInfoResponse = (LightSystemInfoResponse) systemInfo.getData();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                getDeviceContextResponse.setDeviceContext(lightSystemInfoResponse.getDeviceContext());
                return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
            }
            throw new IOTRuntimeException(systemInfo.getErrorCode(), systemInfo.getMsg());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.light.AbstractLight, com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(iOTRequest, TPSmartBulbUtils.newLightingServiceCommand(TPSmartBulbCommand.LightingService.GetLightState.class)).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightStateResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.lightingservice.get_light_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLightStateResponse getLightStateResponse = new GetLightStateResponse();
            LightState lightState = new LightState();
            getLightStateResponse.setState(lightState);
            TPSmartBulbCommand.LightingService lightingService = tPSmartBulbResponse.lightingservice;
            if (lightingService != null) {
                TPSmartBulbCommand.LightingService.GetLightState getLightState = lightingService.get_light_state;
                TPSmartBulbCommand.LightState lightState2 = getLightState.dft_on_state;
                if (lightState2 != null) {
                    lightState.setColorTemperature(lightState2.color_temp);
                    lightState.setHue(getLightState.dft_on_state.hue);
                    lightState.setSaturation(getLightState.dft_on_state.saturation);
                    lightState.setBrightness(getLightState.dft_on_state.brightness);
                    String str = getLightState.dft_on_state.mode;
                    if (str != null) {
                        lightState.setMode(LightMode.fromValue(str));
                    }
                } else {
                    lightState.setColorTemperature(getLightState.color_temp);
                    lightState.setHue(getLightState.hue);
                    lightState.setSaturation(getLightState.saturation);
                    lightState.setBrightness(getLightState.brightness);
                    String str2 = getLightState.mode;
                    if (str2 != null) {
                        lightState.setMode(LightMode.fromValue(str2));
                    }
                }
                lightState.setRelayState(getLightState.on_off);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLightStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public void discover(IOTRequest<DiscoveryRequest> iOTRequest, ResponseHandler responseHandler) {
    }
}
