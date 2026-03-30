package com.tplinkra.light.lball.api;

import com.google.gson.j;
import com.tplinkra.iot.devices.common.FadeOnOffState;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.TPDeviceCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.common.setupgradewarmodule.SetUpgradeWarModule;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffectData;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.Weave;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartBulbCommand extends TPDeviceCommand {

    @c("smartlife.iot.common.cloud")
    public Cloud cloud;

    @c("smartlife.iot.common.count_down")
    public CountDown count_down;

    @c("smartlife.iot.common.emeter")
    public Emeter emeter;

    @c("smartlife.iot.smartbulb.lightingservice")
    public LightingService lightingservice;

    @c("smartlife.iot.common.schedule")
    public Schedule schedule;

    @c(TPSmartPlugCommand.Module.SET_UPGRADE_WAR)
    public SetUpgradeWarModule setUpgradeWarModule;

    @c("smartlife.iot.common.softaponboarding")
    public SoftAPOnboarding softAPOnboarding;

    @c("system")
    public SysInfo sysInfo;

    @c("smartlife.iot.common.timesetting")
    public TimeSetting timeSetting;

    @c(TPSmartPlugCommand.Module.WEAVE)
    public Weave weave;

    public static class Context extends Module {
        public String source;
        public String tid;
    }

    public static class LightState {
        public Integer brightness;
        public Integer color_temp;
        public LightState dft_on_state;
        public LightingEffectData effect;
        public Integer hue;
        public String mode;
        public Integer on_off;
        public Integer saturation;
        public Integer transition_period;
    }

    public static class LightingEffectState extends Method {
        public Integer brightness;
        public Integer custom;
        public Integer enable;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73273id;
        public String name;
    }

    public static class PreferredState extends LightState {
        public Integer index;
    }

    public static class Rule {
        public Integer day;
        public LightState e_light;
        public Integer eact;
        public Integer emin;
        public Integer enable;
        public Integer eoffset;
        public Integer etime_opt;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73274id;
        public Integer month;
        public String name;
        public Integer remain;
        public Integer repeat;
        public LightState s_light;
        public Integer sact;
        public Integer smin;
        public Integer soffset;
        public Integer stime_opt;
        public List<Integer> wday;
        public Integer year;
    }

    public static class SysInfo extends Module {
        public GetSysInfo get_sysinfo;

        public static class GetSysInfo extends Method {
            public Integer LEF;
            public String active_mode;
            public String alias;
            public String description;
            public String dev_state;
            public String deviceId;
            public Integer fade_on_off;
            public String hwId;
            public String hw_ver;
            public Integer is_color;
            public Integer is_dimmable;
            public Integer is_variable_color_temp;
            public LightState light_state;
            public LightingEffectState lighting_effect_state;
            public Integer lnk_on;
            public String mic_mac;
            public String mic_type;
            public String model;
            public String oemId;
            public List<PreferredState> preferred_state;
            public Integer re_power;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String tid;
        }

        public SysInfo(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }
    }

    public TPSmartBulbCommand(Module module) {
        super(module);
        if (module instanceof LightingService) {
            this.lightingservice = (LightingService) module;
            return;
        }
        if (module instanceof SoftAPOnboarding) {
            this.softAPOnboarding = (SoftAPOnboarding) module;
            return;
        }
        if (module instanceof Cloud) {
            this.cloud = (Cloud) module;
            return;
        }
        if (module instanceof TimeSetting) {
            this.timeSetting = (TimeSetting) module;
            return;
        }
        if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
            return;
        }
        if (module instanceof CountDown) {
            this.count_down = (CountDown) module;
            return;
        }
        if (module instanceof Emeter) {
            this.emeter = (Emeter) module;
            return;
        }
        if (module instanceof SysInfo) {
            this.sysInfo = (SysInfo) module;
        } else if (module instanceof Weave) {
            this.weave = (Weave) module;
        } else if (module instanceof SetUpgradeWarModule) {
            this.setUpgradeWarModule = (SetUpgradeWarModule) module;
        }
    }

    public static class Cloud extends Module {
        public AccountSync account_sync;
        public Bind bind;
        public GetInfo get_info;
        public GetIntlFwList get_intl_fw_list;
        public SetServerURL set_n_sefserver_url;
        public SetServerURL set_n_server_url;
        public LegacySetServerURL set_sefserver_url;
        public LegacySetServerURL set_server_url;
        public Unbind unbind;

        public static class AccountSync extends Method {
            public String pwd_md5;
            public String pwd_sha1;
            public String username_md5;
            public String username_sha1;
        }

        public static class Bind extends Method {
            public String password;
            public String username;
        }

        public static class GetInfo extends Method {
            public Integer binded;
            public Integer cld_connection;
            public String fwDIPage;
            public Integer fwNotifyType;
            public Integer illegalType;
            public String server;
            public Integer stopConnect;
            public String tcspInfo;
            public Integer tcspStatus;
            public String username;
        }

        public static class GetIntlFwList extends Method {
            public List<j> fw_list;
        }

        @Deprecated
        public static class LegacySetServerURL extends SetServerURL {
        }

        public static class SetServerURL extends Method {
            public String server;
        }

        public static class Unbind extends Method {
        }

        public Cloud(GetInfo getInfo) {
            this.get_info = getInfo;
        }

        public Cloud(SetServerURL setServerURL) {
            this.set_n_server_url = setServerURL;
        }

        public Cloud(Bind bind) {
            this.bind = bind;
        }

        public Cloud(Unbind unbind) {
            this.unbind = unbind;
        }

        public Cloud(AccountSync accountSync) {
            this.account_sync = accountSync;
        }

        public Cloud(GetIntlFwList getIntlFwList) {
            this.get_intl_fw_list = getIntlFwList;
        }

        public Cloud(LegacySetServerURL legacySetServerURL) {
            this.set_server_url = legacySetServerURL;
        }
    }

    public static class CountDown extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public GetRules get_rules;

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public Integer act;
            public String conflict_id;
            public Integer delay;
            public Integer enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73270id;
            public LightState light;
            public String name;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73271id;
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetRules extends Method {
            public Integer enable;
            public List<Rule> rule_list;
        }

        public static class Rule {
            public Integer act;
            public Integer delay;
            public Integer enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73272id;
            public LightState light;
            public String name;
            public Integer remain;
        }

        public CountDown(GetRules getRules) {
            this.get_rules = getRules;
        }

        public CountDown(AddRule addRule) {
            this.add_rule = addRule;
        }

        public CountDown(EditRule editRule) {
            this.edit_rule = editRule;
        }

        public CountDown(DeleteRule deleteRule) {
            this.delete_rule = deleteRule;
        }

        public CountDown(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class Emeter extends Module {
        public EraseEmeterStat erase_emeter_stat;
        public GetDayStat get_daystat;
        public GetMonthStat get_monthstat;
        public GetRealTime get_realtime;

        public static class EraseEmeterStat extends Method {
        }

        public static class GetDayStat extends Method {
            public List<j> day_list;
            public Integer month;
            public Integer year;
        }

        public static class GetMonthStat extends Method {
            public List<j> month_list;
            public Integer year;
        }

        public static class GetRealTime extends Method {
            public Integer power_mw;
        }

        public Emeter(EraseEmeterStat eraseEmeterStat) {
            this.erase_emeter_stat = eraseEmeterStat;
        }

        public Emeter(GetDayStat getDayStat) {
            this.get_daystat = getDayStat;
        }

        public Emeter(GetRealTime getRealTime) {
            this.get_realtime = getRealTime;
        }

        public Emeter(GetMonthStat getMonthStat) {
            this.get_monthstat = getMonthStat;
        }
    }

    public static class LightingService extends Module {
        public AdjustLightBrightness adjust_light_brightness;
        public GetDefaultBehavior get_default_behavior;
        public GetFadeOnOff get_fade_on_off_info;
        public GetLightDetails get_light_details;
        public GetLightState get_light_state;
        public GetPreferredState get_preferred_state;
        public SetDefaultBehavior set_default_behavior;
        public SetFadeOnOff set_fade_on_off_info;
        public SetPreferredState set_preferred_state;
        public TransitionLightState transition_light_state;

        public static class AdjustLightBrightness extends Method {
            public Integer delta;
        }

        public static class GetDefaultBehavior extends Method {
            public PreferredState hard_on;
            public String re_power_type;
            public PreferredState soft_on;
        }

        public static class GetFadeOnOff extends Method {
            public FadeOnOffState off_state;
            public FadeOnOffState on_state;
        }

        public static class GetLightDetails extends Method {
            public Integer color_rendering_index;
            public Integer incandescent_equivalent;
            public Integer lamp_beam_angle;
            public Integer max_lumens;
            public Integer max_voltage;
            public Integer min_voltage;
            public Integer wattage;
        }

        public static class GetLightState extends Method {
            public Integer brightness;
            public Integer color_temp;
            public LightState dft_on_state;
            public Integer hue;
            public String mode;
            public Integer on_off;
            public Integer saturation;
        }

        public static class GetPreferredState extends Method {
            public List<PreferredState> states;
        }

        public static class SetDefaultBehavior extends Method {
            public PreferredState hard_on;
            public String re_power_type;
            public PreferredState soft_on;
        }

        public static class SetFadeOnOff extends Method {
            public FadeOnOffState off_state;
            public FadeOnOffState on_state;
        }

        public static class SetPreferredState extends Method {
            public Integer brightness;
            public Integer color_temp;
            public Integer hue;
            public Integer index;
            public Integer saturation;
        }

        public static class TransitionLightState extends Method {
            public Integer brightness;
            public Integer color_temp;
            public LightState dft_on_state;
            public Integer hue;
            public Integer ignore_default;
            public String mode;
            public Integer on_off;
            public Integer saturation;
            public Integer transition_period;
        }

        public LightingService(TransitionLightState transitionLightState) {
            this.transition_light_state = transitionLightState;
        }

        public LightingService(GetLightState getLightState) {
            this.get_light_state = getLightState;
        }

        public LightingService(SetDefaultBehavior setDefaultBehavior) {
            this.set_default_behavior = setDefaultBehavior;
        }

        public LightingService(GetDefaultBehavior getDefaultBehavior) {
            this.get_default_behavior = getDefaultBehavior;
        }

        public LightingService(SetFadeOnOff setFadeOnOff) {
            this.set_fade_on_off_info = setFadeOnOff;
        }

        public LightingService(GetFadeOnOff getFadeOnOff) {
            this.get_fade_on_off_info = getFadeOnOff;
        }

        public LightingService(GetLightDetails getLightDetails) {
            this.get_light_details = getLightDetails;
        }

        public LightingService(SetPreferredState setPreferredState) {
            this.set_preferred_state = setPreferredState;
        }

        public LightingService(GetPreferredState getPreferredState) {
            this.get_preferred_state = getPreferredState;
        }

        public LightingService(AdjustLightBrightness adjustLightBrightness) {
            this.adjust_light_brightness = adjustLightBrightness;
        }
    }

    public static class Schedule extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public EraseRuntimeStat erase_runtime_stat;
        public GetDayStat get_daystat;
        public GetMonthStat get_monthstat;
        public GetNextAction get_next_action;
        public GetRules get_rules;
        public SetOverallEnable set_overall_enable;

        public static class AddRule extends BaseRule {
        }

        public static class BaseRule extends Method {
            public String conflict_id;
            public Integer day;
            public LightState e_light;
            public Integer eact;
            public Integer emin;
            public Integer enable;
            public Integer eoffset;
            public Integer etime_opt;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73275id;
            public Integer month;
            public String name;
            public Integer remain;
            public Integer repeat;
            public LightState s_light;
            public Integer sact;
            public Integer smin;
            public Integer soffset;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73276id;
        }

        public static class EditRule extends BaseRule {
        }

        public static class EraseRuntimeStat extends Method {
        }

        public static class GetDayStat extends Method {
            public List<j> day_list;
            public Integer month;
            public Integer year;
        }

        public static class GetMonthStat extends Method {
            public List<j> month_list;
            public Integer year;
        }

        public static class GetNextAction extends Method {
            public Integer action;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73277id;
            public LightState light;
            public Integer schd_time;
            public Integer type;
        }

        public static class GetRules extends Method {
            public Integer enable;
            public List<Rule> rule_list;
            public Integer version;
        }

        public static class SetOverallEnable extends Method {
            public Integer enable;
        }

        public Schedule(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }

        public Schedule(EraseRuntimeStat eraseRuntimeStat) {
            this.erase_runtime_stat = eraseRuntimeStat;
        }

        public Schedule(SetOverallEnable setOverallEnable) {
            this.set_overall_enable = setOverallEnable;
        }

        public Schedule(GetNextAction getNextAction) {
            this.get_next_action = getNextAction;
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

        public Schedule(GetDayStat getDayStat) {
            this.get_daystat = getDayStat;
        }

        public Schedule(GetMonthStat getMonthStat) {
            this.get_monthstat = getMonthStat;
        }
    }

    public static class SoftAPOnboarding extends Module {
        public GetScanInfo get_scaninfo;
        public GetStaInfo get_stainfo;
        public SetStaInfo set_stainfo;

        public static class GetScanInfo extends Method {
            public List<j> ap_list;
            public Integer refresh;
            public Integer wpa3_support;
        }

        public static class GetStaInfo extends Method {
            public Integer key_type;
            public Integer rssi;
            public String ssid;
        }

        public static class SetStaInfo extends Method {
            public Integer cipher_type;
            public Integer key_index;
            public Integer key_type;
            public String password;
            public String ssid;
            public Integer wep_mode;
        }

        public SoftAPOnboarding(GetStaInfo getStaInfo) {
            this.get_stainfo = getStaInfo;
        }

        public SoftAPOnboarding(SetStaInfo setStaInfo) {
            this.set_stainfo = setStaInfo;
        }

        public SoftAPOnboarding(GetScanInfo getScanInfo) {
            this.get_scaninfo = getScanInfo;
        }
    }

    public static class TimeSetting extends Module {
        public GetTime get_time;
        public GetTimeZone get_timezone;
        public SetTimeZone set_timezone;

        public static class GetTime extends Method {
            public Integer hour;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public static class GetTimeZone extends Method {
            public String dst_offset;
            public Integer index;
            public String tz_str;
            public String zone_str;
        }

        public static class SetTimeZone extends Method {
            public Integer hour;
            public Integer index;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public TimeSetting(SetTimeZone setTimeZone) {
            this.set_timezone = setTimeZone;
        }

        public TimeSetting(GetTime getTime) {
            this.get_time = getTime;
        }

        public TimeSetting(GetTimeZone getTimeZone) {
            this.get_timezone = getTimeZone;
        }
    }

    public TPSmartBulbCommand(LightingService lightingService) {
        this.lightingservice = lightingService;
    }

    public TPSmartBulbCommand(SoftAPOnboarding softAPOnboarding) {
        this.softAPOnboarding = softAPOnboarding;
    }

    public TPSmartBulbCommand(Cloud cloud) {
        this.cloud = cloud;
    }

    public TPSmartBulbCommand(TimeSetting timeSetting) {
        this.timeSetting = timeSetting;
    }

    public TPSmartBulbCommand(Schedule schedule) {
        this.schedule = schedule;
    }

    public TPSmartBulbCommand(CountDown countDown) {
        this.count_down = countDown;
    }

    public TPSmartBulbCommand(Emeter emeter) {
        this.emeter = emeter;
    }

    public TPSmartBulbCommand(SysInfo sysInfo) {
        this.sysInfo = sysInfo;
    }

    public TPSmartBulbCommand(Weave weave) {
        this.weave = weave;
    }
}
