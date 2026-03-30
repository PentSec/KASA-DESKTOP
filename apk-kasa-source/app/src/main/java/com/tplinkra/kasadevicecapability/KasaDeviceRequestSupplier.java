package com.tplinkra.kasadevicecapability;

import com.tplinkra.common.color.HSB;
import com.tplinkra.common.color.RGB;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicecapability.actions.ActionRequestSupplier;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.devicecapability.actions.request.brightness.BrightnessRequest;
import com.tplinkra.devicecapability.actions.request.cameraStream.GetCameraStreamRequest;
import com.tplinkra.devicecapability.actions.request.color.ColorRequest;
import com.tplinkra.devicecapability.actions.request.colorTemperature.ColorTemperatureRequest;
import com.tplinkra.devicecapability.actions.request.energy.EraseEnergyStatsRequest;
import com.tplinkra.devicecapability.actions.request.energy.GetEnergyStatsRequest;
import com.tplinkra.devicecapability.actions.request.energy.GetRuntimeStatsRequest;
import com.tplinkra.devicecapability.actions.request.lightingeffects.ActivateLightingEffectRequest;
import com.tplinkra.devicecapability.actions.request.off.PowerOffRequest;
import com.tplinkra.devicecapability.actions.request.on.PowerOnRequest;
import com.tplinkra.devicecapability.actions.request.rtcSession.InitiateRTCSessionRequest;
import com.tplinkra.devicecapability.actions.request.rtcSession.RTCSessionStatusRequest;
import com.tplinkra.devicecapability.actions.request.scene.ActivateSceneRequest;
import com.tplinkra.devicecapability.actions.request.schedule.CreateScheduleRequest;
import com.tplinkra.devicecapability.actions.request.schedule.DeleteScheduleRequest;
import com.tplinkra.devicecapability.actions.request.schedule.SetScheduleRequest;
import com.tplinkra.devicecapability.actions.request.schedule.UpdateScheduleRequest;
import com.tplinkra.devicecapability.exceptions.DeviceCapabilityException;
import com.tplinkra.devicecapability.model.Color;
import com.tplinkra.devicecapability.traits.Trait;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRTCSessionRequest;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRelayRequest;
import com.tplinkra.iot.devices.camera.impl.SetRTCSessionStatusRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsRequest;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.light.impl.SetColorRequest;
import com.tplinkra.iot.devices.light.impl.SetColorTemperatureRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.kasadevicecapability.model.KasaDevice;
import com.tplinkra.scenes.AbstractScene;
import com.tplinkra.scenes.impl.PlaySceneRequest;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceRequestSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f73164a = SDKLogger.v(KasaDeviceRequestSupplier.class);

    class a implements ActionRequestSupplier {
        a() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class a0 implements ActionRequestSupplier {
        a0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof UpdateScheduleRequest)) {
                throw new InvalidRequestException("should be a update schedule request");
            }
            UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
            updateScheduledEventRequest.setSchedule(((UpdateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(updateScheduledEventRequest).build();
        }
    }

    class a1 implements ActionRequestSupplier {
        a1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module("light").request(new DeleteAllScheduledEventsRequest()).build();
        }
    }

    class b implements ActionRequestSupplier {
        b() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof UpdateScheduleRequest)) {
                throw new InvalidRequestException("should be a update schedule request");
            }
            UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
            updateScheduledEventRequest.setSchedule(((UpdateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(updateScheduledEventRequest).build();
        }
    }

    class b0 implements ActionRequestSupplier {
        b0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof DeleteScheduleRequest)) {
                throw new InvalidRequestException("should be a delete schedule request");
            }
            DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
            deleteScheduledEventRequest.setId(((DeleteScheduleRequest) actionRequest).getScheduleId());
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(deleteScheduledEventRequest).build();
        }
    }

    class b1 implements ActionRequestSupplier {
        b1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetEnableRequest setEnableRequest = new SetEnableRequest();
            setEnableRequest.setEnable(Boolean.TRUE);
            return IOTRequest.builder().module("camera").request(setEnableRequest).build();
        }
    }

    class c implements ActionRequestSupplier {
        c() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof DeleteScheduleRequest)) {
                throw new InvalidRequestException("should be a delete schedule request");
            }
            DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
            deleteScheduledEventRequest.setId(((DeleteScheduleRequest) actionRequest).getScheduleId());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(deleteScheduledEventRequest).build();
        }
    }

    class c0 implements ActionRequestSupplier {
        c0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class c1 implements ActionRequestSupplier {
        c1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetRealTimePowerConsumptionRequest()).build();
        }
    }

    class d implements ActionRequestSupplier {
        d() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class d0 implements ActionRequestSupplier {
        d0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(new GetNextScheduledEventRequest()).build();
        }
    }

    class d1 implements ActionRequestSupplier {
        d1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetEnableRequest setEnableRequest = new SetEnableRequest();
            setEnableRequest.setEnable(Boolean.FALSE);
            return IOTRequest.builder().module("camera").request(setEnableRequest).build();
        }
    }

    class e implements ActionRequestSupplier {
        e() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetNextScheduledEventRequest()).build();
        }
    }

    class e0 implements ActionRequestSupplier {
        e0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof SetScheduleRequest)) {
                throw new InvalidRequestException("should be a set schedule request");
            }
            com.tplinkra.iot.devices.common.SetScheduleRequest setScheduleRequest = new com.tplinkra.iot.devices.common.SetScheduleRequest();
            setScheduleRequest.setEnable(Integer.valueOf(((SetScheduleRequest) actionRequest).getEnabled().booleanValue() ? 1 : 0));
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(setScheduleRequest).build();
        }
    }

    class e1 implements ActionRequestSupplier {
        e1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetCameraStreamRequest)) {
                throw new InvalidRequestException("should be a cameraStream request");
            }
            GetCameraStreamRequest getCameraStreamRequest = (GetCameraStreamRequest) actionRequest;
            SetPrepareRelayRequest setPrepareRelayRequest = new SetPrepareRelayRequest();
            setPrepareRelayRequest.setAudioType(getCameraStreamRequest.getAudioType());
            setPrepareRelayRequest.setFrameType(getCameraStreamRequest.getFrameType());
            setPrepareRelayRequest.setPlayerId(getCameraStreamRequest.getPlayerId());
            setPrepareRelayRequest.setType(getCameraStreamRequest.getStreamType());
            setPrepareRelayRequest.setVideoResolution(getCameraStreamRequest.getVideoResolution());
            setPrepareRelayRequest.setVideoType(getCameraStreamRequest.getVideoType());
            return IOTRequest.builder().module("camera").request(setPrepareRelayRequest).build();
        }
    }

    class f implements ActionRequestSupplier {
        f() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof SetScheduleRequest)) {
                throw new InvalidRequestException("should be a set schedule request");
            }
            com.tplinkra.iot.devices.common.SetScheduleRequest setScheduleRequest = new com.tplinkra.iot.devices.common.SetScheduleRequest();
            setScheduleRequest.setEnable(Integer.valueOf(((SetScheduleRequest) actionRequest).getEnabled().booleanValue() ? 1 : 0));
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setScheduleRequest).build();
        }
    }

    class f0 implements ActionRequestSupplier {
        f0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(new DeleteAllScheduledEventsRequest()).build();
        }
    }

    class f1 implements ActionRequestSupplier {
        f1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof InitiateRTCSessionRequest)) {
                throw new InvalidRequestException("should be a RTCSession initialization request");
            }
            SetPrepareRTCSessionRequest setPrepareRTCSessionRequest = new SetPrepareRTCSessionRequest();
            setPrepareRTCSessionRequest.setSessionId(((InitiateRTCSessionRequest) actionRequest).getSessionId());
            return IOTRequest.builder().module("camera").request(setPrepareRTCSessionRequest).build();
        }
    }

    class g implements ActionRequestSupplier {
        g() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new DeleteAllScheduledEventsRequest()).build();
        }
    }

    class g0 implements ActionRequestSupplier {
        g0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a get energy request");
            }
            GetEnergyStatsRequest getEnergyStatsRequest = (GetEnergyStatsRequest) actionRequest;
            GetPowerConsumptionDailyStatsRequest getPowerConsumptionDailyStatsRequest = new GetPowerConsumptionDailyStatsRequest();
            getPowerConsumptionDailyStatsRequest.setMonth(getEnergyStatsRequest.getMonth());
            getPowerConsumptionDailyStatsRequest.setYear(getEnergyStatsRequest.getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getPowerConsumptionDailyStatsRequest).build();
        }
    }

    class g1 implements ActionRequestSupplier {
        g1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof RTCSessionStatusRequest)) {
                throw new InvalidRequestException("should be a RTCSession status request");
            }
            RTCSessionStatusRequest rTCSessionStatusRequest = (RTCSessionStatusRequest) actionRequest;
            IOTUtils.b(rTCSessionStatusRequest.getSessionId(), "RTCSession id");
            IOTUtils.b(rTCSessionStatusRequest.getConnected(), "RTCSession status");
            SetRTCSessionStatusRequest setRTCSessionStatusRequest = new SetRTCSessionStatusRequest();
            setRTCSessionStatusRequest.setConnected(rTCSessionStatusRequest.getConnected());
            setRTCSessionStatusRequest.setSessionId(rTCSessionStatusRequest.getSessionId());
            return IOTRequest.builder().module("camera").request(setRTCSessionStatusRequest).build();
        }
    }

    class h implements ActionRequestSupplier {
        h() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(1);
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setRelayStateRequest).build();
        }
    }

    class h0 implements ActionRequestSupplier {
        h0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof PowerOnRequest)) {
                throw new InvalidRequestException("should be a powerOn request");
            }
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(1);
            setRelayStateRequest.setTransitionPeriod(((PowerOnRequest) actionRequest).getTransitionPeriod());
            return IOTRequest.builder().module("light").request(setRelayStateRequest).build();
        }
    }

    class h1 implements ActionRequestSupplier {
        h1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof RTCSessionStatusRequest)) {
                throw new InvalidRequestException("should be a RTCSession status request");
            }
            RTCSessionStatusRequest rTCSessionStatusRequest = (RTCSessionStatusRequest) actionRequest;
            IOTUtils.b(rTCSessionStatusRequest.getSessionId(), "RTCSession id");
            IOTUtils.b(rTCSessionStatusRequest.getConnected(), "RTCSession status");
            SetRTCSessionStatusRequest setRTCSessionStatusRequest = new SetRTCSessionStatusRequest();
            setRTCSessionStatusRequest.setConnected(setRTCSessionStatusRequest.getConnected());
            setRTCSessionStatusRequest.setSessionId(setRTCSessionStatusRequest.getSessionId());
            return IOTRequest.builder().module("camera").request(setRTCSessionStatusRequest).build();
        }
    }

    class i implements ActionRequestSupplier {
        i() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(0);
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setRelayStateRequest).build();
        }
    }

    class i0 implements ActionRequestSupplier {
        i0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof PowerOffRequest)) {
                throw new InvalidRequestException("should be a powerOff request");
            }
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(0);
            setRelayStateRequest.setTransitionPeriod(((PowerOffRequest) actionRequest).getTransitionPeriod());
            return IOTRequest.builder().module("light").request(setRelayStateRequest).build();
        }
    }

    class i1 implements ActionRequestSupplier {
        i1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof ActivateSceneRequest)) {
                throw new InvalidRequestException("should be a scene request");
            }
            PlaySceneRequest playSceneRequest = new PlaySceneRequest();
            playSceneRequest.setId(((ActivateSceneRequest) actionRequest).getSceneId());
            return IOTRequest.builder().module(AbstractScene.MODULE).request(playSceneRequest).build();
        }
    }

    class j implements ActionRequestSupplier {
        j() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof CreateScheduleRequest)) {
                throw new InvalidRequestException("should be a create schedule request");
            }
            CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
            createScheduledEventRequest.setSchedule(((CreateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(createScheduledEventRequest).build();
        }
    }

    class j0 implements ActionRequestSupplier {
        j0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof BrightnessRequest)) {
                throw new InvalidRequestException("should be a brightness request");
            }
            BrightnessRequest brightnessRequest = (BrightnessRequest) actionRequest;
            SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
            setBrightnessRequest.setBrightness(brightnessRequest.getBrightness());
            setBrightnessRequest.setTransitionPeriod(brightnessRequest.getTransitionPeriod());
            setBrightnessRequest.setIgnoreDefault(1);
            return IOTRequest.builder().module("light").request(setBrightnessRequest).build();
        }
    }

    class j1 implements ActionRequestSupplier {
        j1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof ActivateLightingEffectRequest)) {
                throw new InvalidRequestException("should be a execute lighting effect request");
            }
            ExecuteLightingEffectRequest executeLightingEffectRequest = new ExecuteLightingEffectRequest();
            executeLightingEffectRequest.setLightingEffect(((ActivateLightingEffectRequest) actionRequest).getDeviceLightingEffect());
            return IOTRequest.builder().module("light").request(executeLightingEffectRequest).build();
        }
    }

    class k implements ActionRequestSupplier {
        k() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(1);
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setRelayStateRequest).build();
        }
    }

    class k0 implements ActionRequestSupplier {
        k0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof ColorTemperatureRequest)) {
                throw new InvalidRequestException("should be a colorTemperature request");
            }
            ColorTemperatureRequest colorTemperatureRequest = (ColorTemperatureRequest) actionRequest;
            SetColorTemperatureRequest setColorTemperatureRequest = new SetColorTemperatureRequest();
            setColorTemperatureRequest.setTemperature(colorTemperatureRequest.getColorTemperature());
            setColorTemperatureRequest.setTransitionPeriod(colorTemperatureRequest.getTransitionPeriod());
            return IOTRequest.builder().module("light").request(setColorTemperatureRequest).build();
        }
    }

    class k1 implements ActionRequestSupplier {
        k1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof EraseEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a erase energy request");
            }
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new ErasePowerConsumptionStatsRequest()).build();
        }
    }

    class l implements ActionRequestSupplier {
        l() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class l0 implements ActionRequestSupplier {
        l0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof ColorRequest)) {
                throw new InvalidRequestException("should be a color request");
            }
            ColorRequest colorRequest = (ColorRequest) actionRequest;
            SetColorRequest setColorRequest = new SetColorRequest();
            Color color = colorRequest.getColor();
            if (color != null) {
                if (Utils.k0(color.getHex())) {
                    setColorRequest.setHex(color.getHex());
                } else if (color.getHsb() != null) {
                    setColorRequest.setHSB(color.getHsb());
                } else {
                    if (color.getRgb() == null) {
                        throw new DeviceCapabilityException(Integer.valueOf(ErrorConstants.DC_INVALID_DEVICE_STATE_VALUE), "Invalid value for device state");
                    }
                    setColorRequest.setRGB(color.getRgb());
                }
            }
            setColorRequest.setTransitionPeriod(colorRequest.getTransitionPeriod());
            return IOTRequest.builder().module("light").request(setColorRequest).build();
        }
    }

    class l1 implements ActionRequestSupplier {
        l1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeStatsRequest getRuntimeStatsRequest = (GetRuntimeStatsRequest) actionRequest;
            GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
            getRuntimeDailyStatsRequest.setMonth(getRuntimeStatsRequest.getMonth());
            getRuntimeDailyStatsRequest.setYear(getRuntimeStatsRequest.getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getRuntimeDailyStatsRequest).build();
        }
    }

    class m implements ActionRequestSupplier {
        m() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof UpdateScheduleRequest)) {
                throw new InvalidRequestException("should be a update schedule request");
            }
            UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
            updateScheduledEventRequest.setSchedule(((UpdateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(updateScheduledEventRequest).build();
        }
    }

    class m0 implements ActionRequestSupplier {
        m0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a get energy request");
            }
            GetEnergyStatsRequest getEnergyStatsRequest = (GetEnergyStatsRequest) actionRequest;
            com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsRequest getPowerConsumptionDailyStatsRequest = new com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsRequest();
            getPowerConsumptionDailyStatsRequest.setMonth(getEnergyStatsRequest.getMonth());
            getPowerConsumptionDailyStatsRequest.setYear(getEnergyStatsRequest.getYear());
            return IOTRequest.builder().module("light").request(getPowerConsumptionDailyStatsRequest).build();
        }
    }

    class m1 implements ActionRequestSupplier {
        m1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeMonthlyStatsRequest getRuntimeMonthlyStatsRequest = new GetRuntimeMonthlyStatsRequest();
            getRuntimeMonthlyStatsRequest.setYear(((GetRuntimeStatsRequest) actionRequest).getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getRuntimeMonthlyStatsRequest).build();
        }
    }

    class n implements ActionRequestSupplier {
        n() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof DeleteScheduleRequest)) {
                throw new InvalidRequestException("should be a delete schedule request");
            }
            DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
            deleteScheduledEventRequest.setId(((DeleteScheduleRequest) actionRequest).getScheduleId());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(deleteScheduledEventRequest).build();
        }
    }

    class n0 implements ActionRequestSupplier {
        n0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a get energy request");
            }
            GetPowerConsumptionMonthlyStatsRequest getPowerConsumptionMonthlyStatsRequest = new GetPowerConsumptionMonthlyStatsRequest();
            getPowerConsumptionMonthlyStatsRequest.setYear(((GetEnergyStatsRequest) actionRequest).getYear());
            return IOTRequest.builder().module("light").request(getPowerConsumptionMonthlyStatsRequest).build();
        }
    }

    class n1 implements ActionRequestSupplier {
        n1() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof CreateScheduleRequest)) {
                throw new InvalidRequestException("should be a create schedule request");
            }
            CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
            createScheduledEventRequest.setSchedule(((CreateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(createScheduledEventRequest).build();
        }
    }

    class o implements ActionRequestSupplier {
        o() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class o0 implements ActionRequestSupplier {
        o0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module("light").request(new com.tplinkra.iot.devices.light.impl.GetRealTimePowerConsumptionRequest()).build();
        }
    }

    class p implements ActionRequestSupplier {
        p() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new GetNextScheduledEventRequest()).build();
        }
    }

    class p0 implements ActionRequestSupplier {
        p0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof EraseEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a erase energy request");
            }
            return IOTRequest.builder().module("light").request(new ErasePowerConsumptionStatsRequest()).build();
        }
    }

    class q implements ActionRequestSupplier {
        q() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof SetScheduleRequest)) {
                throw new InvalidRequestException("should be a set schedule request");
            }
            com.tplinkra.iot.devices.common.SetScheduleRequest setScheduleRequest = new com.tplinkra.iot.devices.common.SetScheduleRequest();
            setScheduleRequest.setEnable(Integer.valueOf(((SetScheduleRequest) actionRequest).getEnabled().booleanValue() ? 1 : 0));
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setScheduleRequest).build();
        }
    }

    class q0 implements ActionRequestSupplier {
        q0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeStatsRequest getRuntimeStatsRequest = (GetRuntimeStatsRequest) actionRequest;
            GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
            getRuntimeDailyStatsRequest.setMonth(getRuntimeStatsRequest.getMonth());
            getRuntimeDailyStatsRequest.setYear(getRuntimeStatsRequest.getYear());
            return IOTRequest.builder().module("light").request(getRuntimeDailyStatsRequest).build();
        }
    }

    class r implements ActionRequestSupplier {
        r() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(new DeleteAllScheduledEventsRequest()).build();
        }
    }

    class r0 implements ActionRequestSupplier {
        r0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetEnergyStatsRequest)) {
                throw new InvalidRequestException("should be a get energy request");
            }
            com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsRequest getPowerConsumptionMonthlyStatsRequest = new com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsRequest();
            getPowerConsumptionMonthlyStatsRequest.setYear(((GetEnergyStatsRequest) actionRequest).getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getPowerConsumptionMonthlyStatsRequest).build();
        }
    }

    class s implements ActionRequestSupplier {
        s() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeStatsRequest getRuntimeStatsRequest = (GetRuntimeStatsRequest) actionRequest;
            GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
            getRuntimeDailyStatsRequest.setMonth(getRuntimeStatsRequest.getMonth());
            getRuntimeDailyStatsRequest.setYear(getRuntimeStatsRequest.getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getRuntimeDailyStatsRequest).build();
        }
    }

    class s0 implements ActionRequestSupplier {
        s0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeMonthlyStatsRequest getRuntimeMonthlyStatsRequest = new GetRuntimeMonthlyStatsRequest();
            getRuntimeMonthlyStatsRequest.setYear(((GetRuntimeStatsRequest) actionRequest).getYear());
            return IOTRequest.builder().module("light").request(getRuntimeMonthlyStatsRequest).build();
        }
    }

    class t implements ActionRequestSupplier {
        t() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof GetRuntimeStatsRequest)) {
                throw new InvalidRequestException("should be a get runtime request");
            }
            GetRuntimeMonthlyStatsRequest getRuntimeMonthlyStatsRequest = new GetRuntimeMonthlyStatsRequest();
            getRuntimeMonthlyStatsRequest.setYear(((GetRuntimeStatsRequest) actionRequest).getYear());
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(getRuntimeMonthlyStatsRequest).build();
        }
    }

    class t0 implements ActionRequestSupplier {
        t0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof CreateScheduleRequest)) {
                throw new InvalidRequestException("should be a create schedule request");
            }
            CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
            Schedule schedule = ((CreateScheduleRequest) actionRequest).getSchedule();
            IOTUtils.b(schedule, "schedule not found");
            LightState lightState = schedule.getLightState();
            if (Utils.n0(lightState)) {
                lightState = new LightState();
            }
            if (Utils.n0(lightState.getBrightness())) {
                lightState.setBrightness(0);
            }
            if (Utils.n0(lightState.getColorTemperature())) {
                lightState.setColorTemperature(0);
            }
            if (Utils.n0(lightState.getHue())) {
                lightState.setHue(0);
            }
            if (Utils.n0(lightState.getSaturation())) {
                lightState.setSaturation(0);
            }
            schedule.setLightState(lightState);
            createScheduledEventRequest.setSchedule(schedule);
            return IOTRequest.builder().module("light").request(createScheduledEventRequest).build();
        }
    }

    class u implements ActionRequestSupplier {
        u() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(1);
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(setRelayStateRequest).build();
        }
    }

    class u0 implements ActionRequestSupplier {
        u0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module("light").request(new GetScheduleRequest()).build();
        }
    }

    class v implements ActionRequestSupplier {
        v() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(0);
            return IOTRequest.builder().module(AbstractSmartPlug.MODULE).request(setRelayStateRequest).build();
        }
    }

    class v0 implements ActionRequestSupplier {
        v0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof UpdateScheduleRequest)) {
                throw new InvalidRequestException("should be a update schedule request");
            }
            UpdateScheduledEventRequest updateScheduledEventRequest = new UpdateScheduledEventRequest();
            Schedule schedule = ((UpdateScheduleRequest) actionRequest).getSchedule();
            IOTUtils.b(schedule, "schedule not found");
            LightState lightState = schedule.getLightState();
            if (Utils.n0(lightState)) {
                lightState = new LightState();
            }
            if (Utils.n0(lightState.getBrightness())) {
                lightState.setBrightness(0);
            }
            if (Utils.n0(lightState.getColorTemperature())) {
                lightState.setColorTemperature(0);
            }
            if (Utils.n0(lightState.getHue())) {
                lightState.setHue(0);
            }
            if (Utils.n0(lightState.getSaturation())) {
                lightState.setSaturation(0);
            }
            schedule.setLightState(lightState);
            updateScheduledEventRequest.setSchedule(schedule);
            return IOTRequest.builder().module("light").request(updateScheduledEventRequest).build();
        }
    }

    class w implements ActionRequestSupplier {
        w() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
            setRelayStateRequest.setState(0);
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(setRelayStateRequest).build();
        }
    }

    class w0 implements ActionRequestSupplier {
        w0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof DeleteScheduleRequest)) {
                throw new InvalidRequestException("should be a delete schedule request");
            }
            DeleteScheduledEventRequest deleteScheduledEventRequest = new DeleteScheduledEventRequest();
            deleteScheduledEventRequest.setId(((DeleteScheduleRequest) actionRequest).getScheduleId());
            return IOTRequest.builder().module("light").request(deleteScheduledEventRequest).build();
        }
    }

    class x implements ActionRequestSupplier {
        x() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof BrightnessRequest)) {
                throw new InvalidRequestException("should be a brightness request");
            }
            SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
            setBrightnessRequest.setBrightness(((BrightnessRequest) actionRequest).getBrightness());
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(setBrightnessRequest).build();
        }
    }

    class x0 implements ActionRequestSupplier {
        x0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module("light").request(new GetScheduleRequest()).build();
        }
    }

    class y implements ActionRequestSupplier {
        y() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof CreateScheduleRequest)) {
                throw new InvalidRequestException("should be a create schedule request");
            }
            CreateScheduledEventRequest createScheduledEventRequest = new CreateScheduledEventRequest();
            createScheduledEventRequest.setSchedule(((CreateScheduleRequest) actionRequest).getSchedule());
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(createScheduledEventRequest).build();
        }
    }

    class y0 implements ActionRequestSupplier {
        y0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module("light").request(new GetNextScheduledEventRequest()).build();
        }
    }

    class z implements ActionRequestSupplier {
        z() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            return IOTRequest.builder().module(AbstractDimmableSmartSwitch.MODULE).request(new GetScheduleRequest()).build();
        }
    }

    class z0 implements ActionRequestSupplier {
        z0() {
        }

        @Override // com.tplinkra.devicecapability.actions.ActionRequestSupplier
        public Object request(ActionRequest actionRequest) {
            if (!(actionRequest instanceof SetScheduleRequest)) {
                throw new InvalidRequestException("should be a set schedule request");
            }
            com.tplinkra.iot.devices.common.SetScheduleRequest setScheduleRequest = new com.tplinkra.iot.devices.common.SetScheduleRequest();
            setScheduleRequest.setEnable(Integer.valueOf(((SetScheduleRequest) actionRequest).getEnabled().booleanValue() ? 1 : 0));
            return IOTRequest.builder().module("light").request(setScheduleRequest).build();
        }
    }

    public static ActionRequestSupplier A() {
        return new n0();
    }

    public static ActionRequestSupplier B() {
        return new q0();
    }

    public static ActionRequestSupplier C() {
        return new s0();
    }

    public static ActionRequestSupplier D() {
        return new u0();
    }

    public static ActionRequestSupplier E() {
        return new x0();
    }

    public static ActionRequestSupplier F() {
        return new y0();
    }

    public static ActionRequestSupplier G() {
        return new o0();
    }

    public static ActionRequestSupplier H() {
        return new j0();
    }

    public static ActionRequestSupplier I() {
        return new l0();
    }

    public static ActionRequestSupplier J() {
        return new k0();
    }

    public static ActionRequestSupplier K() {
        return new z0();
    }

    public static ActionRequestSupplier L() {
        return new i0();
    }

    public static ActionRequestSupplier M() {
        return new h0();
    }

    public static ActionRequestSupplier N() {
        return new v0();
    }

    public static ActionRequestSupplier O() {
        return new n1();
    }

    public static ActionRequestSupplier P() {
        return new g();
    }

    public static ActionRequestSupplier Q() {
        return new c();
    }

    public static ActionRequestSupplier R() {
        return new k1();
    }

    public static ActionRequestSupplier S() {
        return new g0();
    }

    public static ActionRequestSupplier T() {
        return new r0();
    }

    public static ActionRequestSupplier U() {
        return new l1();
    }

    public static ActionRequestSupplier V() {
        return new m1();
    }

    public static ActionRequestSupplier W() {
        return new a();
    }

    public static ActionRequestSupplier X() {
        return new d();
    }

    public static ActionRequestSupplier Y() {
        return new e();
    }

    public static ActionRequestSupplier Z() {
        return new c1();
    }

    public static ActionRequestSupplier a() {
        return new y();
    }

    public static ActionRequestSupplier a0() {
        return new f();
    }

    public static ActionRequestSupplier b() {
        return new f0();
    }

    public static ActionRequestSupplier b0() {
        return new v();
    }

    public static ActionRequestSupplier c() {
        return new b0();
    }

    public static ActionRequestSupplier c0() {
        return new k();
    }

    public static ActionRequestSupplier d() {
        return new z();
    }

    public static ActionRequestSupplier d0() {
        return new b();
    }

    public static ActionRequestSupplier e() {
        return new c0();
    }

    public static ActionRequestSupplier e0() {
        return new j();
    }

    public static ActionRequestSupplier f() {
        return new d0();
    }

    public static ActionRequestSupplier f0() {
        return new r();
    }

    public static ActionRequestSupplier g() {
        return new x();
    }

    public static ActionRequestSupplier g0() {
        return new n();
    }

    public static ActionRequestSupplier h() {
        return new e0();
    }

    public static ActionRequestSupplier h0() {
        return new s();
    }

    public static ActionRequestSupplier i() {
        return new w();
    }

    public static ActionRequestSupplier i0() {
        return new t();
    }

    public static ActionRequestSupplier j() {
        return new u();
    }

    public static ActionRequestSupplier j0() {
        return new l();
    }

    public static ActionRequestSupplier k() {
        return new a0();
    }

    public static ActionRequestSupplier k0() {
        return new o();
    }

    public static ActionRequest l(String str, ActionRequest actionRequest) {
        if (Utils.h0(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "action.devices.ColorAbsolute":
                IOTUtils.b(actionRequest, "actionRequest");
                if (!(actionRequest instanceof ColorRequest)) {
                    throw new InvalidRequestException("should be a color request");
                }
                ColorRequest colorRequest = (ColorRequest) actionRequest;
                Color color = colorRequest.getColor();
                IOTUtils.b(color, "actionRequest.color");
                String hex = color.getHex();
                RGB rgb = color.getRgb();
                HSB hsb = color.getHsb();
                if (Utils.h0(hex) && rgb == null && hsb == null) {
                    throw new MandatoryParameterMissingException("Please provide values for actionRequest");
                }
                return colorRequest;
            case "action.devices.On":
                return actionRequest == null ? new PowerOnRequest() : actionRequest;
            case "action.devices.ActivateLightingEffect":
                return actionRequest == null ? new ActivateLightingEffectRequest() : actionRequest;
            case "action.devices.ColorTemperatureAbsolute":
                IOTUtils.b(actionRequest, "actionRequest");
                if (!(actionRequest instanceof ColorTemperatureRequest)) {
                    throw new InvalidRequestException("should be a colorTemperature request");
                }
                ColorTemperatureRequest colorTemperatureRequest = (ColorTemperatureRequest) actionRequest;
                IOTUtils.b(colorTemperatureRequest.getColorTemperature(), "actionRequest.colorTemperature is mandatory for action " + str);
                return colorTemperatureRequest;
            case "action.devices.BrightnessAbsolute":
                IOTUtils.b(actionRequest, "actionRequest");
                if (!(actionRequest instanceof BrightnessRequest)) {
                    throw new InvalidRequestException("should be a brightness request");
                }
                BrightnessRequest brightnessRequest = (BrightnessRequest) actionRequest;
                IOTUtils.b(brightnessRequest.getBrightness(), "actionRequest.brightness is mandatory for action " + str);
                return brightnessRequest;
            case "action.devices.Off":
                return actionRequest == null ? new PowerOffRequest() : actionRequest;
            default:
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.DG_INVALID_ACTION), "Action " + str + " not supported.");
        }
    }

    public static ActionRequestSupplier l0() {
        return new p();
    }

    public static IOTRequest m(Action action, DeviceContext deviceContext, UserContext userContext) {
        if (action == null) {
            return null;
        }
        String id2 = action.getId();
        ActionRequest actionRequestL = l(id2, action.getRequest());
        IOTUtils.b(actionRequestL, "actionRequest");
        String model = deviceContext.getModel();
        if (Utils.h0(model)) {
            model = DeviceFactory.getModel(deviceContext);
        }
        KasaDevice kasaDeviceC = KasaDeviceRegistry.c(deviceContext.getDeviceType(), model, deviceContext.getHardwareVersion());
        if (kasaDeviceC == null) {
            f73164a.m("Unable to parse action command for deviceId : " + deviceContext.getDeviceId() + " since Kasa Device in Device Registry is null");
            return null;
        }
        List<Trait> traits = kasaDeviceC.getTraits();
        if (!Utils.i0(traits)) {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(userContext, deviceContext);
            Iterator<Trait> it = traits.iterator();
            while (it.hasNext()) {
                List<Action> actions = it.next().getActions();
                if (!Utils.i0(actions)) {
                    for (Action action2 : actions) {
                        if (action2.getId().equals(id2)) {
                            ActionRequestSupplier requestSupplier = action2.getRequestSupplier();
                            if (!Utils.n0(requestSupplier)) {
                                IOTRequest iOTRequest = (IOTRequest) requestSupplier.request(actionRequestL);
                                iOTRequest.setIotContext(iOTContextImpl);
                                return iOTRequest;
                            }
                            f73164a.m("Request supplier not found for deviceId: " + deviceContext.getDeviceId() + ", actionId: " + id2 + ". Skip");
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static ActionRequestSupplier m0() {
        return new q();
    }

    public static ActionRequestSupplier n() {
        return new g1();
    }

    public static ActionRequestSupplier n0() {
        return new i();
    }

    public static ActionRequestSupplier o() {
        return new h1();
    }

    public static ActionRequestSupplier o0() {
        return new h();
    }

    public static ActionRequestSupplier p() {
        return new e1();
    }

    public static ActionRequestSupplier p0() {
        return new m();
    }

    public static ActionRequestSupplier q() {
        return new f1();
    }

    public static ActionRequestSupplier r() {
        return new d1();
    }

    public static ActionRequestSupplier s() {
        return new b1();
    }

    public static ActionRequestSupplier t() {
        return new j1();
    }

    public static ActionRequestSupplier u() {
        return new i1();
    }

    public static ActionRequestSupplier v() {
        return new t0();
    }

    public static ActionRequestSupplier w() {
        return new a1();
    }

    public static ActionRequestSupplier x() {
        return new w0();
    }

    public static ActionRequestSupplier y() {
        return new p0();
    }

    public static ActionRequestSupplier z() {
        return new m0();
    }
}
