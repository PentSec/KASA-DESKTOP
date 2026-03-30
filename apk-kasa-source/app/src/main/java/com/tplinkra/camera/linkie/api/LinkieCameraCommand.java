package com.tplinkra.camera.linkie.api;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.camera.VideoChannel;
import com.tplinkra.iot.devices.camera.VideoChannelResolution;
import com.tplinkra.iot.devices.camera.impl.AllDetectArea;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadFirmware;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadStatus;
import java.lang.reflect.Type;
import java.util.List;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieCameraCommand {

    @c("smartlife.cam.ipcamera.audio")
    public Audio audio;

    @c("smartlife.cam.ipcamera.battery")
    public Battery battery;

    @c("smartlife.cam.ipcamera.siren")
    public CameraSiren cameraSiren;

    @c("smartlife.cam.ipcamera.switch")
    public Switch cameraSwitch;

    @c("smartlife.cam.ipcamera.cloud")
    public CameraCloud cloud;

    @b(LinkieCameraCommandSourceDeserializer.class)
    public Context context;

    @c("smartlife.cam.ipcamera.dateTime")
    public CameraTimeSetting dateTime;

    @c("smartlife.cam.ipcamera.dayNight")
    public DayNight dayNight;

    @c("smartlife.cam.ipcamera.debug")
    public Debug debug;

    @c("smartlife.cam.ipcamera.delivery")
    public Delivery delivery;

    @c("smartlife.cam.ipcamera.dndSchedule")
    public DoNotDisturb doNotDisturb;

    @c("smartlife.cam.ipcamera.intelligence")
    public Intelligence intelligence;

    @c("smartlife.cam.ipcamera.led")
    public LED led;

    @c("smartlife.cam.ipcamera.motionDetect")
    public MotionDetect motionDetect;

    @c("smartlife.cam.ipcamera.OSD")
    public OSD osd;

    @c("smartlife.cam.ipcamera.ptz")
    public PanTiltZoomControl panTiltZoomControl;

    @c("smartlife.cam.ipcamera.relay")
    public Relay relay;

    @c("smartlife.cam.ipcamera.rtp")
    public Rtp rtp;

    @c("smartlife.cam.ipcamera.camSchedule")
    public Schedule schedule;

    @c("smartlife.cam.ipcamera.sdCard")
    public SdCard sdCard;

    @c("smartlife.cam.ipcamera.soundDetect")
    public SoundDetect soundDetect;

    @c("system")
    public SysInfo sysInfo;

    @c("smartlife.cam.ipcamera.system")
    public CameraSystem system;

    @c("smartlife.cam.ipcamera.upgrade")
    public Upgrade upgrade;

    @c("smartlife.cam.ipcamera.upnpc")
    public UPNP upnp;

    @c("smartlife.cam.ipcamera.videoControl")
    public VideoControl videoControl;

    @c("smartlife.cam.ipcamera.vod")
    public VideoOnDemand videoOnDemand;

    @c("smartlife.cam.ipcamera.wireless")
    public Wireless wireless;

    public static class Context extends Module {
        public String source;
    }

    public static class Debug extends Module {
        public SetHttpServerSwitch set_http_server_switch;

        public static class SetHttpServerSwitch extends Method {

            /* JADX INFO: renamed from: av, reason: collision with root package name */
            public String f72172av;
            public String httpd;
        }

        public Debug(SetHttpServerSwitch setHttpServerSwitch) {
            this.set_http_server_switch = setHttpServerSwitch;
        }
    }

    private static final class LinkieCameraCommandSourceDeserializer implements g<Context> {
        private LinkieCameraCommandSourceDeserializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public Context deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF = hVar.f();
            Context context = new Context();
            if (jVarF.v("source")) {
                if (jVarF.s("source").m()) {
                    jVarF.y("source");
                } else if (jVarF.s("source").n()) {
                    context.source = Utils.W(jVarF, "source");
                }
            }
            return context;
        }
    }

    public static class NetworkInfo {
        public String band;
        public String bssid;
        public String channel;
        public String channel_status;
        public Boolean connected;
        public Boolean enable;
        public String encryption;
        public String key_index;
        public String mac_addr;
        public String passphrase;
        public Integer rssi;
        public Boolean secured;
        public String ssid;
        public Boolean ssid_hidden;
        public Integer uplink_speed;
        public String wpa_mode;
    }

    public static class QuickResponseFileInfo {
        public String file_content;
        public Integer file_id;
        public Integer file_time;
    }

    public static class SysInfo extends Module {
        public GetSysInfo get_sysinfo;

        public static class GetSysInfo extends Method {
            public System system;
        }

        public class System {
            public Integer a_type;
            public String account_id;
            public String alias;
            public String battery_charging;
            public Integer battery_percent;
            public List<Integer> c_opt;
            public String camera_switch;
            public String dev_name;
            public String deviceId;
            public String dnd_switch;
            public List<Integer> f_list;
            public String hwId;
            public String hw_ver;
            public Long last_activity_timestamp;
            public String mic_mac;
            public String model;
            public List<Integer> new_feature;
            public String oemId;
            public Boolean online;
            public String power;
            public String resolution;
            public Integer rssi;
            public Integer stream_version;
            public String sw_ver;
            public String type;
            public Boolean updating;

            public System() {
            }
        }

        public SysInfo(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }
    }

    public static class UpnpCommStatus {
        public String comm_status;
        public String desc;
        public Long timestamp;
    }

    public static class UpnpEntryInfo {
        public String desc;
        public Integer ext_port;
        public Integer inner_port;
        public String ipaddr;
        public String proto;
        public String status;
    }

    public static class VideoOnDemandClipInfo {
        public String alarm_type;
        public Long end_time;
        public Long start_time;
    }

    public LinkieCameraCommand(List<Module> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            setModule(list.get(i11));
        }
    }

    private void setModule(Module module) {
        if (module instanceof SysInfo) {
            this.sysInfo = (SysInfo) module;
            return;
        }
        if (module instanceof Wireless) {
            this.wireless = (Wireless) module;
            return;
        }
        if (module instanceof CameraSystem) {
            this.system = (CameraSystem) module;
            return;
        }
        if (module instanceof CameraCloud) {
            this.cloud = (CameraCloud) module;
            return;
        }
        if (module instanceof CameraTimeSetting) {
            this.dateTime = (CameraTimeSetting) module;
            return;
        }
        if (module instanceof Relay) {
            this.relay = (Relay) module;
            return;
        }
        if (module instanceof DayNight) {
            this.dayNight = (DayNight) module;
            return;
        }
        if (module instanceof LED) {
            this.led = (LED) module;
            return;
        }
        if (module instanceof VideoControl) {
            this.videoControl = (VideoControl) module;
            return;
        }
        if (module instanceof SoundDetect) {
            this.soundDetect = (SoundDetect) module;
            return;
        }
        if (module instanceof MotionDetect) {
            this.motionDetect = (MotionDetect) module;
            return;
        }
        if (module instanceof Delivery) {
            this.delivery = (Delivery) module;
            return;
        }
        if (module instanceof Switch) {
            this.cameraSwitch = (Switch) module;
            return;
        }
        if (module instanceof Upgrade) {
            this.upgrade = (Upgrade) module;
            return;
        }
        if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
            return;
        }
        if (module instanceof CameraSiren) {
            this.cameraSiren = (CameraSiren) module;
            return;
        }
        if (module instanceof Debug) {
            this.debug = (Debug) module;
            return;
        }
        if (module instanceof Battery) {
            this.battery = (Battery) module;
            return;
        }
        if (module instanceof Context) {
            this.context = (Context) module;
            return;
        }
        if (module instanceof PanTiltZoomControl) {
            this.panTiltZoomControl = (PanTiltZoomControl) module;
            return;
        }
        if (module instanceof SdCard) {
            this.sdCard = (SdCard) module;
            return;
        }
        if (module instanceof VideoOnDemand) {
            this.videoOnDemand = (VideoOnDemand) module;
            return;
        }
        if (module instanceof Intelligence) {
            this.intelligence = (Intelligence) module;
            return;
        }
        if (module instanceof Rtp) {
            this.rtp = (Rtp) module;
            return;
        }
        if (module instanceof Audio) {
            this.audio = (Audio) module;
            return;
        }
        if (module instanceof DoNotDisturb) {
            this.doNotDisturb = (DoNotDisturb) module;
        } else if (module instanceof OSD) {
            this.osd = (OSD) module;
        } else if (module instanceof UPNP) {
            this.upnp = (UPNP) module;
        }
    }

    public void setContext(String str) {
        if (this.context == null) {
            this.context = new Context();
        }
        this.context.source = str;
    }

    public String toString() {
        return Utils.A0(this);
    }

    public static class Audio extends Module {
        public GetMicConfig get_mic_config;
        public GetQuickresList get_quickres_list;
        public SetChime set_chime;
        public SetMicConfig set_mic_config;
        public SetQuickresOff set_quickres_off;
        public SetQuickresState set_quickres_state;

        public static class GetMicConfig extends Method {
            public Integer volume;
        }

        public static class GetQuickresList extends Method {
            public List<QuickResponseFileInfo> files;
            public Integer max_files;
        }

        public static class SetChime extends Method {
            public Long duration;
        }

        public static class SetMicConfig extends Method {
            public Integer volume;
        }

        public static class SetQuickresOff extends Method {
        }

        public static class SetQuickresState extends Method {
            public Integer file_id;
            public Integer repeat;
        }

        public Audio(GetQuickresList getQuickresList) {
            this.get_quickres_list = getQuickresList;
        }

        public Audio(SetQuickresState setQuickresState) {
            this.set_quickres_state = setQuickresState;
        }

        public Audio(SetQuickresOff setQuickresOff) {
            this.set_quickres_off = setQuickresOff;
        }

        public Audio(SetChime setChime) {
            this.set_chime = setChime;
        }

        public Audio(GetMicConfig getMicConfig) {
            this.get_mic_config = getMicConfig;
        }

        public Audio(SetMicConfig setMicConfig) {
            this.set_mic_config = setMicConfig;
        }
    }

    public static class Battery extends Module {
        public GetPowerSave get_power_save;
        public GetStatus get_status;
        public SetPowerSave set_power_save;

        public static class GetPowerSave extends Method {
            public String cur_status;
            public String value;
        }

        public static class GetStatus extends Method {
            public Integer battery_capacity;
            public String battery_charging;
            public Boolean battery_installed;
            public String battery_model;
            public Integer battery_percent;
            public Integer battery_temperature;
            public String battery_vendor;
            public Integer battery_voltage;
            public Boolean low_battery;
            public String power_mode;
        }

        public static class SetPowerSave extends Method {
            public String value;
        }

        public Battery(SetPowerSave setPowerSave) {
            this.set_power_save = setPowerSave;
        }

        public Battery(GetPowerSave getPowerSave) {
            this.get_power_save = getPowerSave;
        }

        public Battery(GetStatus getStatus) {
            this.get_status = getStatus;
        }
    }

    public static class CameraCloud extends Module {
        public GetInfo get_info;
        public SetBind set_bind;
        public SetServerURL set_n_server_url;
        public LegacySetServerURL set_server_url;
        public SetUnbind set_unbind;

        public static class GetInfo extends Method {
            public Boolean binded;
            public Boolean cld_connection;
            public String default_svr;
            public String fw_dl_page;
            public Integer fw_notify_type;
            public Integer illegal_type;
            public String sef_domain;
            public Integer stop_connect;
            public String tcsp_info;
            public Integer tcsp_status;
            public String username;
        }

        @Deprecated
        public static class LegacySetServerURL extends SetServerURL {
        }

        public static class SetBind extends Method {
            public String password;
            public String username;
        }

        public static class SetServerURL extends Method {
            public String default_svr;
            public String ipcserv_svr;
            public String sef_domain;
        }

        public static class SetUnbind extends Method {
        }

        public CameraCloud(SetBind setBind) {
            this.set_bind = setBind;
        }

        public CameraCloud(GetInfo getInfo) {
            this.get_info = getInfo;
        }

        @Deprecated
        public CameraCloud(LegacySetServerURL legacySetServerURL) {
            this.set_server_url = legacySetServerURL;
        }

        public CameraCloud(SetUnbind setUnbind) {
            this.set_unbind = setUnbind;
        }

        public CameraCloud(SetServerURL setServerURL) {
            this.set_n_server_url = setServerURL;
        }
    }

    public static class CameraSiren extends Module {
        public GetConfig get_config;
        public GetState get_state;
        public SetConfig set_config;
        public SetState set_state;
        public SetStateWithDuration set_state_with_duration;

        public static class GetConfig extends Method {
            public Integer duration;
            public Boolean enable;
            public Integer volume;
        }

        public static class GetState extends Method {
            public Integer time_left;
            public String value;
        }

        public static class SetConfig extends Method {
            public Integer duration;
            public Boolean enable;
            public Integer volume;
        }

        public static class SetState extends Method {
            public String value;
        }

        public static class SetStateWithDuration extends Method {
            public Integer duration;
            public String value;
        }

        public CameraSiren(SetState setState) {
            this.set_state = setState;
        }

        public CameraSiren(GetState getState) {
            this.get_state = getState;
        }

        public CameraSiren(SetConfig setConfig) {
            this.set_config = setConfig;
        }

        public CameraSiren(GetConfig getConfig) {
            this.get_config = getConfig;
        }

        public CameraSiren(SetStateWithDuration setStateWithDuration) {
            this.set_state_with_duration = setStateWithDuration;
        }
    }

    public static class CameraSystem extends Module {
        public SetAlias set_alias;
        public SetChangeLocalPassword set_change_local_password;
        public SetDevLocation set_dev_location;
        public SetOnboardingStatus set_onboarding_status;
        public SetReboot set_reboot;
        public SetResetConfig set_reset_config;

        public static class SetAlias extends Method {
            public String value;
        }

        public static class SetChangeLocalPassword extends Method {
            public Integer c_opt;
            public String passphrase;
        }

        public static class SetDevLocation extends Method {
            public Double latitude;
            public Double longitude;
        }

        public static class SetOnboardingStatus extends Method {
            public String value;
        }

        public static class SetReboot extends Method {
            public Integer delay_sec;
        }

        public static class SetResetConfig extends Method {
            public Boolean isfullreset;
        }

        public CameraSystem(SetAlias setAlias) {
            this.set_alias = setAlias;
        }

        public CameraSystem(SetResetConfig setResetConfig) {
            this.set_reset_config = setResetConfig;
        }

        public CameraSystem(SetReboot setReboot) {
            this.set_reboot = setReboot;
        }

        public CameraSystem(SetDevLocation setDevLocation) {
            this.set_dev_location = setDevLocation;
        }

        public CameraSystem(SetOnboardingStatus setOnboardingStatus) {
            this.set_onboarding_status = setOnboardingStatus;
        }

        public CameraSystem(SetChangeLocalPassword setChangeLocalPassword) {
            this.set_change_local_password = setChangeLocalPassword;
        }
    }

    public static class CameraTimeSetting extends Module {
        public GetStatus get_status;
        public GetTime get_time;
        public GetTimeZone get_time_zone;
        public SetTime set_time;
        public SetTimeZone set_time_zone;

        public static class GetStatus extends Method {
        }

        public static class GetTime extends Method {
            public Long epoch_sec;
        }

        public static class GetTimeZone extends Method {
            public String area;
            public String timezone;
        }

        public static class SetTime extends Method {
            public Long epoch_sec;
            public String mode;
        }

        public static class SetTimeZone extends Method {
            public String area;
            public String timezone;
        }

        public CameraTimeSetting(SetTimeZone setTimeZone) {
            this.set_time_zone = setTimeZone;
        }

        public CameraTimeSetting(GetTimeZone getTimeZone) {
            this.get_time_zone = getTimeZone;
        }

        public CameraTimeSetting(SetTime setTime) {
            this.set_time = setTime;
        }

        public CameraTimeSetting(GetTime getTime) {
            this.get_time = getTime;
        }

        public CameraTimeSetting(GetStatus getStatus) {
            this.get_status = getStatus;
        }
    }

    public static class DayNight extends Module {
        public GetForceLampState get_force_lamp_state;
        public GetForceLampTime get_force_lamp_time;
        public GetLampStatus get_lamp_status;
        public GetMode get_mode;
        public GetNightVisionMode get_night_vision_mode;
        public SetForceLampState set_force_lamp_state;
        public SetForceLampTime set_force_lamp_time;
        public SetMode set_mode;
        public SetNightVisionMode set_night_vision_mode;

        public static class GetForceLampState extends Method {
            public String value;
        }

        public static class GetForceLampTime extends Method {
            public String value;
        }

        public static class GetLampStatus extends Method {
            public Integer forcetime;
            public String value;
        }

        public static class GetMode extends Method {
            public String value;
        }

        public static class GetNightVisionMode extends Method {
            public String value;
        }

        public static class SetForceLampState extends Method {
            public String value;
        }

        public static class SetForceLampTime extends Method {
            public String value;
        }

        public static class SetMode extends Method {
            public String value;
        }

        public static class SetNightVisionMode extends Method {
            public String value;
        }

        public DayNight(SetMode setMode) {
            this.set_mode = setMode;
        }

        public DayNight(GetMode getMode) {
            this.get_mode = getMode;
        }

        public DayNight(SetNightVisionMode setNightVisionMode) {
            this.set_night_vision_mode = setNightVisionMode;
        }

        public DayNight(GetNightVisionMode getNightVisionMode) {
            this.get_night_vision_mode = getNightVisionMode;
        }

        public DayNight(GetLampStatus getLampStatus) {
            this.get_lamp_status = getLampStatus;
        }

        public DayNight(SetForceLampState setForceLampState) {
            this.set_force_lamp_state = setForceLampState;
        }

        public DayNight(GetForceLampState getForceLampState) {
            this.get_force_lamp_state = getForceLampState;
        }

        public DayNight(GetForceLampTime getForceLampTime) {
            this.get_force_lamp_time = getForceLampTime;
        }

        public DayNight(SetForceLampTime setForceLampTime) {
            this.set_force_lamp_time = setForceLampTime;
        }

        public DayNight(List<Method> list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                Method method = list.get(i11);
                if (method instanceof GetMode) {
                    this.get_mode = (GetMode) method;
                } else if (method instanceof GetForceLampTime) {
                    this.get_force_lamp_time = (GetForceLampTime) method;
                } else if (method instanceof GetNightVisionMode) {
                    this.get_night_vision_mode = (GetNightVisionMode) method;
                }
            }
        }
    }

    public static class Delivery extends Module {
        public GetClipAudioEnable get_clip_audio_is_enable;
        public GetLocalClipEnable get_local_clip_is_enable;
        public SetClipAudioEnable set_clip_audio_is_enable;
        public SetLocalClipEnable set_local_clip_is_enable;

        public static class GetClipAudioEnable extends Method {
            public String value;
        }

        public static class GetLocalClipEnable extends Method {
            public Boolean enabled;
        }

        public static class SetClipAudioEnable extends Method {
            public String value;
        }

        public static class SetLocalClipEnable extends Method {
            public Boolean enabled;
        }

        public Delivery(SetClipAudioEnable setClipAudioEnable) {
            this.set_clip_audio_is_enable = setClipAudioEnable;
        }

        public Delivery(GetClipAudioEnable getClipAudioEnable) {
            this.get_clip_audio_is_enable = getClipAudioEnable;
        }

        public Delivery(SetLocalClipEnable setLocalClipEnable) {
            this.set_local_clip_is_enable = setLocalClipEnable;
        }

        public Delivery(GetLocalClipEnable getLocalClipEnable) {
            this.get_local_clip_is_enable = getLocalClipEnable;
        }

        public Delivery(List<Method> list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                Method method = list.get(i11);
                if (method instanceof GetLocalClipEnable) {
                    this.get_local_clip_is_enable = (GetLocalClipEnable) method;
                } else if (method instanceof GetClipAudioEnable) {
                    this.get_clip_audio_is_enable = (GetClipAudioEnable) method;
                }
            }
        }
    }

    public static class DoNotDisturb extends Module {
        public AddRule add_rule;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public GetDndEnable get_dnd_enable;
        public GetRules get_rules;
        public SetDndEnable set_dnd_enable;

        public static class AddRule extends Schedule.AddRule {
        }

        public static class DeleteRule extends Schedule.DeleteRule {
        }

        public static class EditRule extends Schedule.EditRule {
        }

        public static class GetDndEnable extends Method {
            public Boolean enable;
        }

        public static class GetRules extends Schedule.GetRules {
        }

        public static class SetDndEnable extends Method {
            public Boolean enable;
        }

        public DoNotDisturb(SetDndEnable setDndEnable) {
            this.set_dnd_enable = setDndEnable;
        }

        public DoNotDisturb(GetDndEnable getDndEnable) {
            this.get_dnd_enable = getDndEnable;
        }

        public DoNotDisturb(GetRules getRules) {
            this.get_rules = getRules;
        }

        public DoNotDisturb(AddRule addRule) {
            this.add_rule = addRule;
        }

        public DoNotDisturb(EditRule editRule) {
            this.edit_rule = editRule;
        }

        public DoNotDisturb(DeleteRule deleteRule) {
            this.delete_rule = deleteRule;
        }
    }

    public static class Intelligence extends Module {
        public GetAllPersonDetectionArea get_all_pd_area;
        public GetBabyCryDetectionEnable get_bcd_enable;
        public GetBabyCryDetectionSensitivityLevel get_bcd_sensitivity_level;
        public GetPersonDetectionArea get_pd_area;
        public GetPersonDetectionEnable get_pd_enable;
        public GetPersonDetectionSensitivityLevel get_pd_sensitivity_level;
        public SetBabyCryDetectionEnable set_bcd_enable;
        public SetBabyCryDetectionSensitivityLevel set_bcd_sensitivity_level;
        public SetPersonDetectionArea set_pd_area;
        public SetPersonDetectionEnable set_pd_enable;
        public SetPersonDetectionSensitivityLevel set_pd_sensitivity_level;

        public static class GetAllPersonDetectionArea extends Method {
            public List<AllDetectArea> list;
        }

        public static class GetBabyCryDetectionEnable extends Method {
            public String value;
        }

        public static class GetBabyCryDetectionSensitivityLevel extends Method {
            public String value;
        }

        public static class GetPersonDetectionArea extends Method {
            public List<DetectArea> area;
            public Integer max;
            public Integer viewpoint;
        }

        public static class GetPersonDetectionEnable extends Method {
            public String value;
        }

        public static class GetPersonDetectionSensitivityLevel extends Method {
            public Integer day_mode_level;
            public Integer night_mode_level;
        }

        public static class SetBabyCryDetectionEnable extends Method {
            public String value;
        }

        public static class SetBabyCryDetectionSensitivityLevel extends Method {
            public String value;
        }

        public static class SetPersonDetectionArea extends Method {
            public List<DetectArea> area;
            public Integer viewpoint;
        }

        public static class SetPersonDetectionEnable extends Method {
            public String value;
        }

        public static class SetPersonDetectionSensitivityLevel extends Method {
            public Integer day_mode_level;
            public Integer night_mode_level;
        }

        public Intelligence(GetPersonDetectionEnable getPersonDetectionEnable) {
            this.get_pd_enable = getPersonDetectionEnable;
        }

        public Intelligence(SetPersonDetectionEnable setPersonDetectionEnable) {
            this.set_pd_enable = setPersonDetectionEnable;
        }

        public Intelligence(GetPersonDetectionSensitivityLevel getPersonDetectionSensitivityLevel) {
            this.get_pd_sensitivity_level = getPersonDetectionSensitivityLevel;
        }

        public Intelligence(SetPersonDetectionSensitivityLevel setPersonDetectionSensitivityLevel) {
            this.set_pd_sensitivity_level = setPersonDetectionSensitivityLevel;
        }

        public Intelligence(GetBabyCryDetectionEnable getBabyCryDetectionEnable) {
            this.get_bcd_enable = getBabyCryDetectionEnable;
        }

        public Intelligence(SetBabyCryDetectionEnable setBabyCryDetectionEnable) {
            this.set_bcd_enable = setBabyCryDetectionEnable;
        }

        public Intelligence(GetBabyCryDetectionSensitivityLevel getBabyCryDetectionSensitivityLevel) {
            this.get_bcd_sensitivity_level = getBabyCryDetectionSensitivityLevel;
        }

        public Intelligence(SetBabyCryDetectionSensitivityLevel setBabyCryDetectionSensitivityLevel) {
            this.set_bcd_sensitivity_level = setBabyCryDetectionSensitivityLevel;
        }

        public Intelligence(GetPersonDetectionArea getPersonDetectionArea) {
            this.get_pd_area = getPersonDetectionArea;
        }

        public Intelligence(SetPersonDetectionArea setPersonDetectionArea) {
            this.set_pd_area = setPersonDetectionArea;
        }

        public Intelligence(GetAllPersonDetectionArea getAllPersonDetectionArea) {
            this.get_all_pd_area = getAllPersonDetectionArea;
        }
    }

    public static class LED extends Module {
        public GetButtonLedStatus get_buttonled_status;
        public GetStatus get_status;
        public SetButtonLedStatus set_buttonled_status;
        public SetStatus set_status;

        public static class GetButtonLedStatus extends Method {
            public String value;
        }

        public static class GetStatus extends Method {
            public String value;
        }

        public static class SetButtonLedStatus extends Method {
            public String value;
        }

        public static class SetStatus extends Method {
            public String value;
        }

        public LED(SetStatus setStatus) {
            this.set_status = setStatus;
        }

        public LED(GetStatus getStatus) {
            this.get_status = getStatus;
        }

        public LED(SetButtonLedStatus setButtonLedStatus) {
            this.set_buttonled_status = setButtonLedStatus;
        }

        public LED(GetButtonLedStatus getButtonLedStatus) {
            this.get_buttonled_status = getButtonLedStatus;
        }

        public LED(List<Method> list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                Method method = list.get(i11);
                if (method instanceof GetButtonLedStatus) {
                    this.get_buttonled_status = (GetButtonLedStatus) method;
                } else if (method instanceof GetStatus) {
                    this.get_status = (GetStatus) method;
                }
            }
        }
    }

    public static class MotionDetect extends Module {
        public GetDetectArea get_detect_area;
        public GetEnable get_is_enable;
        public GetMinTriggerTime get_min_trigger_time;
        public GetSensitivity get_sensitivity;
        public GetSensitivityLevel get_sensitivity_level;
        public SetDetectArea set_detect_area;
        public SetEnable set_is_enable;
        public SetMinTriggerTime set_min_trigger_time;
        public SetSensitivity set_sensitivity;
        public SetSensitivityLevel set_sensitivity_level;

        public static class GetDetectArea extends Method {
            public List<DetectArea> area;
            public Integer max;
            public Integer viewpoint;
        }

        public static class GetEnable extends Method {
            public String value;
        }

        public static class GetMinTriggerTime extends Method {
            public Integer day_mode_value;
            public Integer night_mode_value;
        }

        public static class GetSensitivity extends Method {
            public String value;
        }

        public static class GetSensitivityLevel extends Method {
            public Integer day_mode_level;
            public Integer night_mode_level;
        }

        public static class SetDetectArea extends Method {
            public List<DetectArea> area;
            public Integer viewpoint;
        }

        public static class SetEnable extends Method {
            public String value;
        }

        public static class SetMinTriggerTime extends Method {
            public Integer day_mode_value;
            public Integer night_mode_value;
        }

        public static class SetSensitivity extends Method {
            public String value;
        }

        public static class SetSensitivityLevel extends Method {
            public Integer day_mode_level;
            public Integer night_mode_level;
        }

        public MotionDetect(SetEnable setEnable) {
            this.set_is_enable = setEnable;
        }

        public MotionDetect(GetEnable getEnable) {
            this.get_is_enable = getEnable;
        }

        public MotionDetect(SetSensitivity setSensitivity) {
            this.set_sensitivity = setSensitivity;
        }

        public MotionDetect(GetSensitivity getSensitivity) {
            this.get_sensitivity = getSensitivity;
        }

        public MotionDetect(SetSensitivityLevel setSensitivityLevel) {
            this.set_sensitivity_level = setSensitivityLevel;
        }

        public MotionDetect(GetSensitivityLevel getSensitivityLevel) {
            this.get_sensitivity_level = getSensitivityLevel;
        }

        public MotionDetect(SetDetectArea setDetectArea) {
            this.set_detect_area = setDetectArea;
        }

        public MotionDetect(GetDetectArea getDetectArea) {
            this.get_detect_area = getDetectArea;
        }

        public MotionDetect(SetMinTriggerTime setMinTriggerTime) {
            this.set_min_trigger_time = setMinTriggerTime;
        }

        public MotionDetect(GetMinTriggerTime getMinTriggerTime) {
            this.get_min_trigger_time = getMinTriggerTime;
        }

        public MotionDetect(List<Method> list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                Method method = list.get(i11);
                if (method instanceof GetEnable) {
                    this.get_is_enable = (GetEnable) method;
                }
            }
        }
    }

    public static class OSD extends Module {
        public GetOSDLogoEnable get_logo_is_enable;
        public GetOSDTimeEnable get_time_is_enable;
        public SetOSDLogoEnable set_logo_is_enable;
        public SetOSDTimeEnable set_time_is_enable;

        public static class GetOSDLogoEnable extends Method {
            public String value;
        }

        public static class GetOSDTimeEnable extends Method {
            public String value;
        }

        public static class SetOSDLogoEnable extends Method {
            public String value;
        }

        public static class SetOSDTimeEnable extends Method {
            public String value;
        }

        public OSD(GetOSDTimeEnable getOSDTimeEnable) {
            this.get_time_is_enable = getOSDTimeEnable;
        }

        public OSD(GetOSDLogoEnable getOSDLogoEnable) {
            this.get_logo_is_enable = getOSDLogoEnable;
        }

        public OSD(SetOSDTimeEnable setOSDTimeEnable) {
            this.set_time_is_enable = setOSDTimeEnable;
        }

        public OSD(SetOSDLogoEnable setOSDLogoEnable) {
            this.set_logo_is_enable = setOSDLogoEnable;
        }
    }

    public static class PanTiltZoomControl extends Module {
        public AddPreset add_preset;
        public DeletePreset delete_preset;
        public EditPreset edit_preset;
        public GetAllPreset get_all_preset;
        public GetPatrolIsEnable get_patrol_is_enable;
        public GetCurrentPosition get_position;
        public GetPtzRectifyState get_ptz_rectify_state;
        public GetPanTiltMotionTrackingEnable get_ptz_tracking_is_enable;
        public SetMotorRectify set_motor_rectify;
        public StartMovingDevice set_move;
        public SetPatrolIsEnable set_patrol_is_enable;
        public SetPanTiltMotionTrackingEnable set_ptz_tracking_is_enable;
        public SetRunToPreset set_run_to_preset;
        public StopMovingDevice set_stop;
        public MoveToPosition set_target;

        public static class AddPreset extends Method {
            public String api_srv_url;
            public Integer index;
            public String name;
            public String path;
            public Integer wait_time;
        }

        public static class DeletePreset extends Method {
            public Integer index;
        }

        public static class EditPreset extends Method {
            public Integer index;
            public String name;
            public Integer wait_time;
        }

        public static class GetAllPreset extends Method {
            public Integer maximum;
            public List<PresetAttr> preset_attr;
        }

        public static class GetCurrentPosition extends Method {

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public Integer f72173x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public Integer f72174y;
        }

        public static class GetPanTiltMotionTrackingEnable extends Method {
            public String value;
        }

        public static class GetPatrolIsEnable extends Method {
            public String value;
        }

        public static class GetPtzRectifyState extends Method {

            @c("rectify_status")
            public String value;
        }

        public static class MoveToPosition extends Method {

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public Integer f72175x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public Integer f72176y;
        }

        public static class PresetAttr {
            public String api_srv_url;
            public String index;
            public String name;
            public String path;
            public Integer wait_time;
        }

        public static class SetMotorRectify extends Method {
        }

        public static class SetPanTiltMotionTrackingEnable extends Method {
            public String value;
        }

        public static class SetPatrolIsEnable extends Method {
            public String value;
        }

        public static class SetRunToPreset extends Method {
            public Integer index;
        }

        public static class StartMovingDevice extends Method {
            public String direction;
            public Integer speed;
        }

        public static class StopMovingDevice extends Method {
        }

        public PanTiltZoomControl(StartMovingDevice startMovingDevice) {
            this.set_move = startMovingDevice;
        }

        public PanTiltZoomControl(StopMovingDevice stopMovingDevice) {
            this.set_stop = stopMovingDevice;
        }

        public PanTiltZoomControl(SetMotorRectify setMotorRectify) {
            this.set_motor_rectify = setMotorRectify;
        }

        public PanTiltZoomControl(GetPtzRectifyState getPtzRectifyState) {
            this.get_ptz_rectify_state = getPtzRectifyState;
        }

        public PanTiltZoomControl(GetAllPreset getAllPreset) {
            this.get_all_preset = getAllPreset;
        }

        public PanTiltZoomControl(AddPreset addPreset) {
            this.add_preset = addPreset;
        }

        public PanTiltZoomControl(DeletePreset deletePreset) {
            this.delete_preset = deletePreset;
        }

        public PanTiltZoomControl(EditPreset editPreset) {
            this.edit_preset = editPreset;
        }

        public PanTiltZoomControl(SetRunToPreset setRunToPreset) {
            this.set_run_to_preset = setRunToPreset;
        }

        public PanTiltZoomControl(GetPatrolIsEnable getPatrolIsEnable) {
            this.get_patrol_is_enable = getPatrolIsEnable;
        }

        public PanTiltZoomControl(SetPatrolIsEnable setPatrolIsEnable) {
            this.set_patrol_is_enable = setPatrolIsEnable;
        }

        public PanTiltZoomControl(GetPanTiltMotionTrackingEnable getPanTiltMotionTrackingEnable) {
            this.get_ptz_tracking_is_enable = getPanTiltMotionTrackingEnable;
        }

        public PanTiltZoomControl(SetPanTiltMotionTrackingEnable setPanTiltMotionTrackingEnable) {
            this.set_ptz_tracking_is_enable = setPanTiltMotionTrackingEnable;
        }

        public PanTiltZoomControl(MoveToPosition moveToPosition) {
            this.set_target = moveToPosition;
        }

        public PanTiltZoomControl(GetCurrentPosition getCurrentPosition) {
            this.get_position = getCurrentPosition;
        }
    }

    public static class Relay extends Module {
        public GetPreviewSnapshot get_preview_snapshot;
        public SetFrameType set_frame_type;
        public SetPrepareRelay set_prepare_relay;

        public static class GetPreviewSnapshot extends Method {
            public String api_srv_url;
            public String path;
            public String timestamp;
        }

        public static class SetFrameType extends Method {
            public String frame_type;
        }

        public static class SetPrepareRelay extends Method {
            public String audio_type;
            public String cookie;
            public String frame_type;
            public String max_video_res;
            public String player_id;
            public Integer record_preview;
            public String resolution;
            public Long start_time;
            public String stream_url;
            public String type;
            public String video_type;
        }

        public Relay(SetPrepareRelay setPrepareRelay) {
            this.set_prepare_relay = setPrepareRelay;
        }

        public Relay(SetFrameType setFrameType) {
            this.set_frame_type = setFrameType;
        }

        public Relay(GetPreviewSnapshot getPreviewSnapshot) {
            this.get_preview_snapshot = getPreviewSnapshot;
        }
    }

    public static class Rtp extends Module {
        public SetPrepareRTCSession set_prepare_rtc_session;
        public SetRTCSessionStatus set_rtc_session_status;

        public static class SetPrepareRTCSession extends Method {
            public String sessionId;
            public Boolean speaker_occupied;
        }

        public static class SetRTCSessionStatus extends Method {
            public Boolean connected;
            public String sessionId;
            public Boolean speaker_occupied;
        }

        public Rtp(SetPrepareRTCSession setPrepareRTCSession) {
            this.set_prepare_rtc_session = setPrepareRTCSession;
        }

        public Rtp(SetRTCSessionStatus setRTCSessionStatus) {
            this.set_rtc_session_status = setRTCSessionStatus;
        }
    }

    public static class Schedule extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public GetRules get_rules;

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public String conflict_id;
            public Integer day;
            public Integer eact;
            public Integer emin;
            public Boolean enable;
            public Integer etime_opt;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f72177id;
            public Integer month;
            public String name;
            public Integer repeat;
            public Integer sact;
            public Integer smin;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f72178id;
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetRules extends Method {
            public Boolean enable;
            public List<Rule> rule_list;
        }

        public static class Rule {
            public Integer day;
            public Integer emin;
            public Boolean enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f72179id;
            public Integer month;
            public String name;
            public Integer repeat;
            public Integer sact;
            public Integer smin;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public Schedule(GetRules getRules) {
            this.get_rules = getRules;
        }

        public Schedule(AddRule addRule) {
            this.add_rule = addRule;
        }

        public Schedule(EditRule editRule) {
            this.edit_rule = editRule;
        }

        public Schedule(DeleteRule deleteRule) {
            this.delete_rule = deleteRule;
        }

        public Schedule(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class SdCard extends Module {
        public GetSdCardState get_sd_card_state;
        public GetSdCardEncConfig get_sd_enc_config;
        public SetFormatSdCard set_format_sd_card;
        public SetSdCardEncConfig set_sd_enc_config;

        public static class GetSdCardEncConfig extends Method {
            public String sd_enc_enable;
            public String user_key_enable;
        }

        public static class GetSdCardState extends Method {
            public String detect_state;
            public String free;
            public String reserve_capacity;
            public String sd_capacity;
            public String state;
            public String total;
            public String used;
        }

        public static class SetFormatSdCard extends Method {
        }

        public static class SetSdCardEncConfig extends Method {
            public String key;
            public String sd_enc_enable;
            public String user_key_enable;
        }

        public SdCard(GetSdCardState getSdCardState) {
            this.get_sd_card_state = getSdCardState;
        }

        public SdCard(SetFormatSdCard setFormatSdCard) {
            this.set_format_sd_card = setFormatSdCard;
        }

        public SdCard(GetSdCardEncConfig getSdCardEncConfig) {
            this.get_sd_enc_config = getSdCardEncConfig;
        }

        public SdCard(SetSdCardEncConfig setSdCardEncConfig) {
            this.set_sd_enc_config = setSdCardEncConfig;
        }
    }

    public static class SoundDetect extends Module {
        public GetEnable get_is_enable;
        public GetSensitivity get_sensitivity;
        public SetEnable set_is_enable;
        public SetSensitivity set_sensitivity;

        public static class GetEnable extends Method {
            public String value;
        }

        public static class GetSensitivity extends Method {
            public String value;
        }

        public static class SetEnable extends Method {
            public String value;
        }

        public static class SetSensitivity extends Method {
            public String value;
        }

        public SoundDetect(SetSensitivity setSensitivity) {
            this.set_sensitivity = setSensitivity;
        }

        public SoundDetect(GetSensitivity getSensitivity) {
            this.get_sensitivity = getSensitivity;
        }

        public SoundDetect(SetEnable setEnable) {
            this.set_is_enable = setEnable;
        }

        public SoundDetect(GetEnable getEnable) {
            this.get_is_enable = getEnable;
        }
    }

    public static class Switch extends Module {
        public GetEnable get_is_enable;
        public SetEnable set_is_enable;

        public static class GetEnable extends Method {
            public String value;
        }

        public static class SetEnable extends Method {
            public String value;
        }

        public Switch(SetEnable setEnable) {
            this.set_is_enable = setEnable;
        }

        public Switch(GetEnable getEnable) {
            this.get_is_enable = getEnable;
        }
    }

    public static class UPNP extends Module {
        public GetPubIp get_pub_ip;
        public GetUpnpCommstatus get_upnp_commstatus;
        public GetUpnpInfo get_upnp_info;
        public GetUpnpStatus get_upnp_status;
        public SetUpnpCommstatus set_upnp_commstatus;
        public SetUpnpInfo set_upnp_info;

        public static class GetPubIp extends Method {

            /* JADX INFO: renamed from: ip, reason: collision with root package name */
            public String f72180ip;
        }

        public static class GetUpnpCommstatus extends Method {
            public List<UpnpCommStatus> comm_list;
        }

        public static class GetUpnpInfo extends Method {
            public String enabled;
            public String mode;
        }

        public static class GetUpnpStatus extends Method {
            public List<UpnpEntryInfo> entry_list;
        }

        public static class SetUpnpCommstatus extends Method {
            public String comm_status;
            public String desc;
            public Long timestamp;
        }

        public static class SetUpnpInfo extends Method {
            public String enabled;
            public String mode;
        }

        public UPNP(GetUpnpInfo getUpnpInfo) {
            this.get_upnp_info = getUpnpInfo;
        }

        public UPNP(SetUpnpInfo setUpnpInfo) {
            this.set_upnp_info = setUpnpInfo;
        }

        public UPNP(GetUpnpStatus getUpnpStatus) {
            this.get_upnp_status = getUpnpStatus;
        }

        public UPNP(GetPubIp getPubIp) {
            this.get_pub_ip = getPubIp;
        }

        public UPNP(GetUpnpCommstatus getUpnpCommstatus) {
            this.get_upnp_commstatus = getUpnpCommstatus;
        }

        public UPNP(SetUpnpCommstatus setUpnpCommstatus) {
            this.set_upnp_commstatus = setUpnpCommstatus;
        }

        public UPNP() {
            this.get_upnp_info = new GetUpnpInfo();
            this.get_upnp_status = new GetUpnpStatus();
            this.get_pub_ip = new GetPubIp();
            this.get_upnp_commstatus = new GetUpnpCommstatus();
        }
    }

    public static class Upgrade extends Module {
        public DownloadStatus get_download_status;
        public CameraDownloadFirmware set_download_firmware;

        public static class CameraDownloadFirmware extends DownloadFirmware {
            public Integer flash_sec;
            public Integer reboot_sec;
        }

        public Upgrade(CameraDownloadFirmware cameraDownloadFirmware) {
            this.set_download_firmware = cameraDownloadFirmware;
        }

        public Upgrade(DownloadStatus downloadStatus) {
            this.get_download_status = downloadStatus;
        }
    }

    public static class VideoControl extends Module {
        public GetChannelQuality get_channel_quality;
        public GetPowerFrequency get_power_frequency;
        public GetResolution get_resolution;
        public GetRotationDegree get_rotation_degree;
        public SetChannelQuality set_channel_quality;
        public SetPowerFrequency set_power_frequency;
        public SetResolution set_resolution;
        public SetRotationDegree set_rotation_degree;

        public static class GetChannelQuality extends Method {
            public List<VideoChannel> value;
        }

        public static class GetPowerFrequency extends Method {
            public Integer value;
        }

        public static class GetResolution extends Method {
            public List<VideoChannelResolution> value;
        }

        public static class GetRotationDegree extends Method {
            public Integer value;
        }

        public static class SetChannelQuality extends Method {
            public List<VideoChannel> value;
        }

        public static class SetPowerFrequency extends Method {
            public Integer value;
        }

        public static class SetResolution extends Method {
            public List<VideoChannelResolution> value;
        }

        public static class SetRotationDegree extends Method {
            public Integer value;
        }

        public VideoControl(SetChannelQuality setChannelQuality) {
            this.set_channel_quality = setChannelQuality;
        }

        public VideoControl(GetChannelQuality getChannelQuality) {
            this.get_channel_quality = getChannelQuality;
        }

        public VideoControl(SetRotationDegree setRotationDegree) {
            this.set_rotation_degree = setRotationDegree;
        }

        public VideoControl(GetRotationDegree getRotationDegree) {
            this.get_rotation_degree = getRotationDegree;
        }

        public VideoControl(SetResolution setResolution) {
            this.set_resolution = setResolution;
        }

        public VideoControl(GetResolution getResolution) {
            this.get_resolution = getResolution;
        }

        public VideoControl(SetPowerFrequency setPowerFrequency) {
            this.set_power_frequency = setPowerFrequency;
        }

        public VideoControl(GetPowerFrequency getPowerFrequency) {
            this.get_power_frequency = getPowerFrequency;
        }
    }

    public static class VideoOnDemand extends Module {
        public GetDetectEventState get_detect_event_state;
        public GetDetectZoneBrief get_detect_zone_brief;
        public GetDetectZoneList get_detect_zone_list;
        public GetDetectZoneRange get_detect_zone_range;
        public GetCVRStatus get_is_enable;
        public GetPlaybackInfo get_playback_info;
        public GetRecordZoneBrief get_record_zone_brief;
        public GetRecordZoneList get_record_zone_list;
        public GetRecordZoneRange get_record_zone_range;
        public GetVideoOnDemandStatus get_vod_occupied_state;
        public ResetPlaybackConnection reset_vod_connection;
        public SetDownloadPlayback set_download_playback;
        public SetHeartbeatPlayback set_heartbeat_playback;
        public SetCVRStatus set_is_enable;
        public SetPausePlayback set_pause_playback;
        public SetStartPlayback set_start_playback;

        public static class GetCVRStatus extends Method {
            public String value;
        }

        public static class GetDetectEventState extends Method {
            public Boolean is_event_finish;
            public Boolean is_moving;
            public Boolean is_video_ready;
            public Long timestamp;
        }

        public static class GetDetectZoneBrief extends Method {
            public Long end_time;
            public Long start_time;
            public Integer step;
            public List<VideoOnDemandClipInfo> value;
        }

        public static class GetDetectZoneList extends Method {
            public Long end_time;
            public List<VideoOnDemandClipInfo> list;
            public Long start_time;
            public Integer total_number;
        }

        public static class GetDetectZoneRange extends Method {
            public Long end_time;
            public Long start_time;
        }

        public static class GetPlaybackInfo extends Method {
            public String detect_state;
            public String extra_msg;
            public String free;
            public String occupied_state;
            public String player_id;
            public String reserve_capacity;
            public String sd_capacity;
            public String state;
            public String total;
            public String used;
            public String value;
        }

        public static class GetRecordZoneBrief extends Method {
            public Long end_time;
            public Long start_time;
            public Integer step;
            public List<VideoOnDemandClipInfo> value;
        }

        public static class GetRecordZoneList extends Method {
            public Long end_time;
            public List<VideoOnDemandClipInfo> list;
            public Long start_time;
            public Integer total_number;
        }

        public static class GetRecordZoneRange extends Method {
            public Long end_time;
            public Long start_time;
        }

        public static class GetVideoOnDemandStatus extends Method {
            public String extra_msg;
            public String occupied_state;
            public String player_id;
        }

        public static class ResetPlaybackConnection extends Method {
            public String player_id;
            public String type;
        }

        public static class SetCVRStatus extends Method {
            public String value;
        }

        public static class SetDownloadPlayback extends Method {
            public String player_id;
            public Long start_time;
            public String user_id;
        }

        public static class SetHeartbeatPlayback extends Method {
            public String player_id;
            public String user_id;
        }

        public static class SetPausePlayback extends Method {
            public String player_id;
            public String user_id;
        }

        public static class SetStartPlayback extends Method {
            public String player_id;
            public Long start_time;
            public String user_id;
        }

        public VideoOnDemand(GetRecordZoneRange getRecordZoneRange) {
            this.get_record_zone_range = getRecordZoneRange;
        }

        public VideoOnDemand(GetRecordZoneBrief getRecordZoneBrief) {
            this.get_record_zone_brief = getRecordZoneBrief;
        }

        public VideoOnDemand(GetRecordZoneList getRecordZoneList) {
            this.get_record_zone_list = getRecordZoneList;
        }

        public VideoOnDemand(GetDetectZoneRange getDetectZoneRange) {
            this.get_detect_zone_range = getDetectZoneRange;
        }

        public VideoOnDemand(GetDetectZoneBrief getDetectZoneBrief) {
            this.get_detect_zone_brief = getDetectZoneBrief;
        }

        public VideoOnDemand(GetDetectZoneList getDetectZoneList) {
            this.get_detect_zone_list = getDetectZoneList;
        }

        public VideoOnDemand(SetStartPlayback setStartPlayback) {
            this.set_start_playback = setStartPlayback;
        }

        public VideoOnDemand(SetPausePlayback setPausePlayback) {
            this.set_pause_playback = setPausePlayback;
        }

        public VideoOnDemand(SetHeartbeatPlayback setHeartbeatPlayback) {
            this.set_heartbeat_playback = setHeartbeatPlayback;
        }

        public VideoOnDemand(SetDownloadPlayback setDownloadPlayback) {
            this.set_download_playback = setDownloadPlayback;
        }

        public VideoOnDemand(ResetPlaybackConnection resetPlaybackConnection) {
            this.reset_vod_connection = resetPlaybackConnection;
        }

        public VideoOnDemand(GetVideoOnDemandStatus getVideoOnDemandStatus) {
            this.get_vod_occupied_state = getVideoOnDemandStatus;
        }

        public VideoOnDemand(GetCVRStatus getCVRStatus) {
            this.get_is_enable = getCVRStatus;
        }

        public VideoOnDemand(SetCVRStatus setCVRStatus) {
            this.set_is_enable = setCVRStatus;
        }

        public VideoOnDemand(GetDetectEventState getDetectEventState) {
            this.get_detect_event_state = getDetectEventState;
        }

        public VideoOnDemand(GetPlaybackInfo getPlaybackInfo) {
            this.get_playback_info = getPlaybackInfo;
        }
    }

    public static class Wireless extends Module {
        public GetAPList get_ap_list;
        public GetConnectStatus get_connect_status;
        public GetUplink get_uplink;
        public SetApplyChanges set_apply_changes;
        public SetStartScan set_start_scan;
        public SetUplink set_uplink;

        public static class GetAPList extends Method {
            public List<NetworkInfo> ap_info;
            public String band;
            public Boolean scan;
            public String scan_type;
            public String wpa3_supported;
        }

        public static class GetConnectStatus extends Method {
            public Integer status;
        }

        public static class GetUplink extends Method {
            public List<NetworkInfo> uplink_info;
        }

        public static class SetApplyChanges extends Method {
            public Integer delay;
        }

        public static class SetStartScan extends Method {
            public String band;
            public String scan_type;
        }

        public static class SetUplink extends Method {
            public Boolean apply;
            public String band;
            public String encryption;
            public String key_index;
            public String passphrase;
            public String ssid;
            public String wpa_mode;
        }

        public Wireless(SetStartScan setStartScan) {
            this.set_start_scan = setStartScan;
        }

        public Wireless(GetAPList getAPList) {
            this.get_ap_list = getAPList;
        }

        public Wireless(SetUplink setUplink) {
            this.set_uplink = setUplink;
        }

        public Wireless(GetUplink getUplink) {
            this.get_uplink = getUplink;
        }

        public Wireless(SetApplyChanges setApplyChanges) {
            this.set_apply_changes = setApplyChanges;
        }

        public Wireless(GetConnectStatus getConnectStatus) {
            this.get_connect_status = getConnectStatus;
        }
    }

    public LinkieCameraCommand(Module module) {
        setModule(module);
    }

    public LinkieCameraCommand(SysInfo sysInfo) {
        this.sysInfo = sysInfo;
    }

    public LinkieCameraCommand(Wireless wireless) {
        this.wireless = wireless;
    }

    public LinkieCameraCommand(Relay relay) {
        this.relay = relay;
    }

    public LinkieCameraCommand(CameraSystem cameraSystem) {
        this.system = cameraSystem;
    }

    public LinkieCameraCommand(CameraCloud cameraCloud) {
        this.cloud = cameraCloud;
    }

    public LinkieCameraCommand(CameraTimeSetting cameraTimeSetting) {
        this.dateTime = cameraTimeSetting;
    }

    public LinkieCameraCommand(Upgrade upgrade) {
        this.upgrade = upgrade;
    }

    public LinkieCameraCommand(Schedule schedule) {
        this.schedule = schedule;
    }

    public LinkieCameraCommand(CameraSiren cameraSiren) {
        this.cameraSiren = cameraSiren;
    }

    public LinkieCameraCommand(Debug debug) {
        this.debug = debug;
    }

    public LinkieCameraCommand(Delivery delivery) {
        this.delivery = delivery;
    }

    public LinkieCameraCommand(Battery battery) {
        this.battery = battery;
    }

    public LinkieCameraCommand(Context context) {
        this.context = context;
    }

    public LinkieCameraCommand(PanTiltZoomControl panTiltZoomControl) {
        this.panTiltZoomControl = panTiltZoomControl;
    }

    public LinkieCameraCommand(SdCard sdCard) {
        this.sdCard = sdCard;
    }

    public LinkieCameraCommand(VideoOnDemand videoOnDemand) {
        this.videoOnDemand = videoOnDemand;
    }

    public LinkieCameraCommand(Intelligence intelligence) {
        this.intelligence = intelligence;
    }

    public LinkieCameraCommand(Rtp rtp) {
        this.rtp = rtp;
    }

    public LinkieCameraCommand(Audio audio) {
        this.audio = audio;
    }

    public LinkieCameraCommand(OSD osd) {
        this.osd = osd;
    }

    public LinkieCameraCommand(UPNP upnp) {
        this.upnp = upnp;
    }
}
