package com.tplinkra.smartplug.hsall.api;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartPlugCommand {
    public AntiTheft anti_theft;
    public CnCloud cnCloud;
    public Context context;
    public CountDown count_down;
    public EMeter emeter;

    @c("smartlife.iot.homekit")
    public HomeKit homeKit;

    @c("smartlife.iot.LAS")
    public LightSensor lightSensor;

    @c("smartlife.iot.smartpowerstrip.manage")
    public Manage manage;

    @c("smartlife.iot.PIR")
    public MotionSensor motionSensor;
    public NetIf netif;

    @c(Module.PEER_ONBOARD)
    public PeerOnboard peerOnboard;
    public Schedule schedule;

    @c("smartlife.iot.sensor_trigger")
    public SensorTrigger sensorTrigger;

    @c("SmartPlug_debug")
    public SetUpgradeWarModule setUpgradeWarModule;
    public System system;
    public Time time;

    @c(Module.WEAVE)
    public Weave weave;

    public static class Child {
        public String alias;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73571id;
        public Schedule.GetNextAction next_action;
        public Integer on_time;
        public Integer state;
    }

    public static class Context extends Module {
        public List<String> child_ids;
        public String source;
        public String tid;
    }

    public static class HomeKit extends Module {
        public GetSetupInfo setup_info_get;

        public static class GetSetupInfo extends Method {
            public String setup_code;
            public String setup_payload;
        }

        public HomeKit(GetSetupInfo getSetupInfo) {
            this.setup_info_get = getSetupInfo;
        }
    }

    public static abstract class Method {
        public Integer err_code;
        public String err_msg;
    }

    public static abstract class Module {
        public static final String ANTI_THEFT = "anti_theft";
        public static final String CNCLOUD = "cnCloud";
        public static final String CONTEXT = "context";
        public static final String COUNT_DOWN = "count_down";
        public static final String EMETER = "emeter";
        public static final String NETIF = "netif";
        public static final String PEER_ONBOARD = "smartlife.peer.onboard";
        public static final String SCHEDULE = "schedule";
        public static final String SET_UPGRADE_WAR = "SmartBulb_debug";
        public static final String SYSTEM = "system";
        public static final String TIME = "time";
        public static final String WEAVE = "smartlife.integration.weave";
    }

    public static class Rule {
        public Integer day;
        public Integer eact;
        public Integer emin;
        public Integer enable;
        public Integer eoffset;
        public Integer etime_opt;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73575id;
        public Integer month;
        public String name;
        public Integer repeat;
        public Integer sact;
        public Integer smin;
        public Integer soffset;
        public Integer stime_opt;
        public List<Integer> wday;
        public Integer year;
    }

    public static class SetUpgradeWarModule extends Module {
        public SetUpgradeWar set_upgrade_war;

        public static class SetUpgradeWar extends Method {
            public Integer value;
        }

        public SetUpgradeWarModule(SetUpgradeWar setUpgradeWar) {
            this.set_upgrade_war = setUpgradeWar;
        }
    }

    public TPSmartPlugCommand(Module module) {
        if (module instanceof System) {
            this.system = (System) module;
            return;
        }
        if (module instanceof NetIf) {
            this.netif = (NetIf) module;
            return;
        }
        if (module instanceof Time) {
            this.time = (Time) module;
            return;
        }
        if (module instanceof EMeter) {
            this.emeter = (EMeter) module;
            return;
        }
        if (module instanceof CnCloud) {
            this.cnCloud = (CnCloud) module;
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
        if (module instanceof AntiTheft) {
            this.anti_theft = (AntiTheft) module;
            return;
        }
        if (module instanceof Weave) {
            this.weave = (Weave) module;
            return;
        }
        if (module instanceof SetUpgradeWarModule) {
            this.setUpgradeWarModule = (SetUpgradeWarModule) module;
            return;
        }
        if (module instanceof PeerOnboard) {
            this.peerOnboard = (PeerOnboard) module;
            return;
        }
        if (module instanceof Manage) {
            this.manage = (Manage) module;
            return;
        }
        if (module instanceof MotionSensor) {
            this.motionSensor = (MotionSensor) module;
            return;
        }
        if (module instanceof LightSensor) {
            this.lightSensor = (LightSensor) module;
        } else if (module instanceof SensorTrigger) {
            this.sensorTrigger = (SensorTrigger) module;
        } else if (module instanceof HomeKit) {
            this.homeKit = (HomeKit) module;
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

    public static class AntiTheft extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public GetRules get_rules;
        public SetOverallEnable set_overall_enable;

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public String conflict_id;
            public Integer day;
            public Integer duration;
            public Integer emin;
            public Integer enable;
            public Integer etime_opt;
            public Integer force;
            public Integer frequency;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73568id;
            public Integer lastFor;
            public Integer latitude;
            public Integer longitude;
            public Integer month;
            public String name;
            public Integer repeat;
            public Integer smin;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73569id;
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetRules extends Method {
            public Integer enable;
            public List<Rule> rule_list;
        }

        public static class Rule extends Method {
            public Integer day;
            public Integer emin;
            public Integer enable;
            public Integer etime_opt;
            public Integer frequency;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73570id;
            public Integer month;
            public String name;
            public Integer repeat;
            public Integer smin;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public static class SetOverallEnable extends Method {
            public Integer enable;
        }

        public AntiTheft(GetRules getRules) {
            this.get_rules = getRules;
        }

        public AntiTheft(AddRule addRule) {
            this.set_overall_enable = new SetOverallEnable();
            this.add_rule = addRule;
        }

        public AntiTheft(EditRule editRule) {
            this.set_overall_enable = new SetOverallEnable();
            this.edit_rule = editRule;
        }

        public AntiTheft(DeleteRule deleteRule) {
            this.delete_rule = deleteRule;
        }

        public AntiTheft(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }

        public AntiTheft(SetOverallEnable setOverallEnable) {
            this.set_overall_enable = setOverallEnable;
        }
    }

    public static class CnCloud extends Module {
        public AccountSync account_sync;
        public Bind bind;
        public GetInfo get_info;
        public GetIntlFwList get_intl_fw_list;
        public GetProxyId get_proxy_id;
        public SetSefServerUrl set_n_sefserver_url;
        public SetServerUrl set_n_server_url;
        public SetProxyId set_proxy_id;
        public LegacySetSefServerUrl set_sefserver_url;
        public LegacySetServerUrl set_server_url;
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

        public static class GetProxyId extends Method {
            public String proxy_id;
        }

        @Deprecated
        public static class LegacySetSefServerUrl extends SetSefServerUrl {
        }

        @Deprecated
        public static class LegacySetServerUrl extends SetServerUrl {
        }

        public static class SetProxyId extends Method {
            public String proxy_id;
        }

        public static class SetSefServerUrl extends Method {
            public String server;
        }

        public static class SetServerUrl extends Method {
            public String server;
        }

        public static class Unbind extends Method {
        }

        public CnCloud(GetInfo getInfo) {
            this.get_info = getInfo;
        }

        public CnCloud(Bind bind) {
            this.bind = bind;
        }

        public CnCloud(Unbind unbind) {
            this.unbind = unbind;
        }

        public CnCloud(GetIntlFwList getIntlFwList) {
            this.get_intl_fw_list = getIntlFwList;
        }

        public CnCloud(AccountSync accountSync) {
            this.account_sync = accountSync;
        }

        public CnCloud(SetServerUrl setServerUrl) {
            this.set_n_server_url = setServerUrl;
        }

        public CnCloud(SetSefServerUrl setSefServerUrl) {
            this.set_n_sefserver_url = setSefServerUrl;
        }

        public CnCloud(SetProxyId setProxyId) {
            this.set_proxy_id = setProxyId;
        }

        public CnCloud(GetProxyId getProxyId) {
            this.get_proxy_id = getProxyId;
        }

        public CnCloud(LegacySetServerUrl legacySetServerUrl) {
            this.set_server_url = legacySetServerUrl;
        }

        public CnCloud(LegacySetSefServerUrl legacySetSefServerUrl) {
            this.set_sefserver_url = legacySetSefServerUrl;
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
            public String f73572id;
            public String name;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73573id;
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
            public String f73574id;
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

    public static class EMeter extends Module {
        public EraseEMeterStat erase_emeter_stat;
        public GetDayStat get_daystat;
        public GetMonthStat get_monthstat;
        public GetRealTime get_realtime;
        public GetSaveInfo get_saveinfo;
        public SetSaveInfo set_saveinfo;

        public static class EraseEMeterStat extends Method {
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
            public Double current;
            public Integer current_ma;
            public Double power;
            public Integer power_mw;
            public Double total;
            public Integer total_wh;
            public Double voltage;
            public Integer voltage_mv;
        }

        public static class GetSaveInfo extends Method {
            public Integer enable;
            public Integer power;
            public Integer time;
        }

        public static class SetSaveInfo extends Method {
            public Integer enable;
            public Integer power;
            public Integer time;
        }

        public EMeter(GetRealTime getRealTime) {
            this.get_realtime = getRealTime;
        }

        public EMeter(GetSaveInfo getSaveInfo) {
            this.get_saveinfo = getSaveInfo;
        }

        public EMeter(SetSaveInfo setSaveInfo) {
            this.set_saveinfo = setSaveInfo;
        }

        public EMeter(GetDayStat getDayStat) {
            this.get_daystat = getDayStat;
        }

        public EMeter(GetMonthStat getMonthStat) {
            this.get_monthstat = getMonthStat;
        }

        public EMeter(EraseEMeterStat eraseEMeterStat) {
            this.erase_emeter_stat = eraseEMeterStat;
        }
    }

    public static class LightSensor extends Module {
        public GetConfig get_config;
        public GetCurrentBrt get_current_brt;
        public SetBrtLevel set_brt_level;
        public SetDarkIndex set_dark_index;
        public SetEnable set_enable;

        public static class GetConfig extends Method {
            public List<Dev> devs;
            public String ver;

            public static class Dev {
                public Integer dark_index;
                public Integer enable;
                public Integer hw_id;
                public List<LightLevel> level_array;
                public Integer max_adc;
                public Integer min_adc;

                public static class LightLevel {
                    public Integer adc;
                    public String name;
                    public Integer value;
                }
            }
        }

        public static class GetCurrentBrt extends Method {
            public Integer hw_id;
            public Integer value;
        }

        public static class SetBrtLevel extends Method {
            public Integer hw_id;
            public Integer index;
            public String name;
            public Integer value;
        }

        public static class SetDarkIndex extends Method {
            public Integer dark_index;
            public Integer hw_id;
        }

        public static class SetEnable extends Method {
            public Integer enable;
            public Integer hw_id;
        }

        public LightSensor(SetEnable setEnable) {
            this.set_enable = setEnable;
        }

        public void setGet_config(GetConfig getConfig) {
            this.get_config = getConfig;
        }

        public void setGet_current_brt(GetCurrentBrt getCurrentBrt) {
            this.get_current_brt = getCurrentBrt;
        }

        public void setSet_brt_level(SetBrtLevel setBrtLevel) {
            this.set_brt_level = setBrtLevel;
        }

        public void setSet_dark_index(SetDarkIndex setDarkIndex) {
            this.set_dark_index = setDarkIndex;
        }

        public void setSet_enable(SetEnable setEnable) {
            this.set_enable = setEnable;
        }

        public LightSensor(GetConfig getConfig) {
            this.get_config = getConfig;
        }

        public LightSensor(GetCurrentBrt getCurrentBrt) {
            this.get_current_brt = getCurrentBrt;
        }

        public LightSensor(SetDarkIndex setDarkIndex) {
            this.set_dark_index = setDarkIndex;
        }

        public LightSensor(SetBrtLevel setBrtLevel) {
            this.set_brt_level = setBrtLevel;
        }
    }

    public static class Manage extends Module {
        public GetRelationship get_relationship;
        public SetRelationship set_relationship;

        public static class GetRelationship extends Method {
            public List<SlotInfo> data;
        }

        public static class SetRelationship extends Method {
            public List<SlotInfo> data;
        }

        public static class SlotInfo {
            public String child_id;
            public Integer hw_slot;
        }

        public Manage(GetRelationship getRelationship) {
            this.get_relationship = getRelationship;
        }

        public Manage(SetRelationship setRelationship) {
            this.set_relationship = setRelationship;
        }
    }

    public static class MotionSensor extends Module {
        public GetAdcValue get_adc_value;
        public GetConfig get_config;
        public SetColdTime set_code_time;
        public SetEnable set_enable;
        public SetTriggerSens set_trigger_sens;

        public static class GetAdcValue extends Method {
            public Integer code_time;
        }

        public static class GetConfig extends Method {
            public List<Integer> array;
            public Integer code_time;
            public Integer enable;
            public Integer max_adc;
            public Integer min_adc;
            public Integer trigger_index;
            public String ver;
        }

        public static class SetColdTime extends Method {
            public Integer code_time;
        }

        public static class SetEnable extends Method {
            public Integer enable;
        }

        public static class SetTriggerSens extends Method {
            public Integer index;
            public Integer value;
        }

        public MotionSensor(SetEnable setEnable) {
            this.set_enable = setEnable;
        }

        public MotionSensor(SetTriggerSens setTriggerSens) {
            this.set_trigger_sens = setTriggerSens;
        }

        public MotionSensor(SetColdTime setColdTime) {
            this.set_code_time = setColdTime;
        }

        public MotionSensor(GetAdcValue getAdcValue) {
            this.get_adc_value = getAdcValue;
        }

        public MotionSensor(GetConfig getConfig) {
            this.get_config = getConfig;
        }
    }

    public static class NetIf extends Module {
        public GetScanInfo get_scaninfo;
        public GetStaInfo get_stainfo;
        public NotifyEvent notify_event;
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

        public static class NotifyEvent extends Method {
            public String event;
        }

        public static class SetStaInfo extends Method {
            public Integer key_type;
            public String password;
            public String ssid;
        }

        public NetIf(SetStaInfo setStaInfo) {
            this.set_stainfo = setStaInfo;
        }

        public NetIf(GetStaInfo getStaInfo) {
            this.get_stainfo = getStaInfo;
        }

        public NetIf(GetScanInfo getScanInfo) {
            this.get_scaninfo = getScanInfo;
        }

        public NetIf(NotifyEvent notifyEvent) {
            this.notify_event = notifyEvent;
        }
    }

    public static class PeerOnboard extends Module {
        public SetPeerCloudInfo set_peer_cloud_info;
        public SetPeerDeviceInfo set_peer_device_info;
        public SetPeerStaInfo set_peer_stainfo;
        public SetupPeerStatus setup_peer_status;

        public static class SetPeerCloudInfo extends Method {
            public String password;
            public String proxy_id;
            public String sef_server_url;
            public String server_url;
            public String username;
        }

        public static class SetPeerDeviceInfo extends Method {
            public String alias;
            public Integer hour;
            public Integer index;
            public Integer latitude_i;
            public Integer longitude_i;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public static class SetPeerStaInfo extends Method {
            public Integer key_type;
            public String password;
            public Integer peer_key_type;
            public String peer_password;
            public String peer_ssid;
            public String ssid;
        }

        public static class SetupPeerStatus extends Method {
            public String status;
        }

        public PeerOnboard(SetPeerDeviceInfo setPeerDeviceInfo) {
            this.set_peer_device_info = setPeerDeviceInfo;
        }

        public PeerOnboard(SetPeerCloudInfo setPeerCloudInfo) {
            this.set_peer_cloud_info = setPeerCloudInfo;
        }

        public PeerOnboard(SetPeerStaInfo setPeerStaInfo) {
            this.set_peer_stainfo = setPeerStaInfo;
        }

        public PeerOnboard(SetupPeerStatus setupPeerStatus) {
            this.setup_peer_status = setupPeerStatus;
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

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public String conflict_id;
            public Integer day;
            public Integer eact;
            public Integer emin;
            public Integer enable;
            public Integer eoffset;
            public Integer etime_opt;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73576id;
            public Integer month;
            public String name;
            public Integer repeat;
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
            public String f73577id;
        }

        public static class EditRule extends BaseRuleMethod {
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
            public String f73578id;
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

        public Schedule(SetOverallEnable setOverallEnable) {
            this.set_overall_enable = setOverallEnable;
        }

        public Schedule(GetNextAction getNextAction) {
            this.get_next_action = getNextAction;
        }

        public Schedule(GetDayStat getDayStat) {
            this.get_daystat = getDayStat;
        }

        public Schedule(GetMonthStat getMonthStat) {
            this.get_monthstat = getMonthStat;
        }

        public Schedule(EraseRuntimeStat eraseRuntimeStat) {
            this.erase_runtime_stat = eraseRuntimeStat;
        }
    }

    public static class SensorTrigger extends Module {
        public AddWeekdayRoutine add_weekday_routine;
        public DeleteWeekdayRoutine delete_weekday_routine;
        public EditWeekdayRoutine edit_weekday_routine;
        public GetDefaultManualAction get_default_manual_action;
        public GetMode get_mode;
        public GetWeekdayRoutine get_weekday_routine;
        public SetDefaultManualAction set_default_manual_action;
        public SetMode set_mode;

        public static class AddWeekdayRoutine extends Method {
            public List<OriginRoutine> array;
            public String conflict_id;

            /* JADX INFO: renamed from: en, reason: collision with root package name */
            public Integer f73579en;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73580id;
            public String name;
            public List<Integer> wday;
        }

        public static class DefaultManualAction {
            public Integer offFT;
            public Integer offToM;
            public Integer offToS;
            public Integer offToT;
            public Integer onBrt;
            public Integer onFT;
            public Integer onST;
            public Integer onToM;
            public Integer onToS;
            public Integer onToT;
        }

        public static class DeleteWeekdayRoutine extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73581id;
        }

        public static class EditWeekdayRoutine extends Method {
            public List<OriginRoutine> array;
            public String conflict_id;

            /* JADX INFO: renamed from: en, reason: collision with root package name */
            public Integer f73582en;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73583id;
            public String name;
            public List<Integer> wday;
        }

        public static class GetDefaultManualAction extends Method {
            public Integer offFT;
            public Integer offToM;
            public Integer offToS;
            public Integer offToT;
            public Integer onBrt;
            public Integer onFT;
            public Integer onST;
            public Integer onToM;
            public Integer onToS;
            public Integer onToT;
        }

        public static class GetMode extends Method {
            public Integer bAuto;
            public ModeItem item;
            public String mode;
        }

        public static class GetWeekdayRoutine extends Method {
            public List<WeekdayRoutineItem> array;
        }

        public static class ModeItem {
            public List<OriginRoutine> array;

            /* JADX INFO: renamed from: en, reason: collision with root package name */
            public Integer f73584en;
            public String name;
            public List<Integer> wday;
        }

        public static class OriginRoutine {
            public DefaultManualAction MA;
            public Integer clr;
            public Integer eT;
            public Integer offFT;
            public Integer offTT;
            public Integer offWT;
            public Integer onBrt;
            public Integer onFT;
            public Integer onST;
            public Integer onTT;
            public Integer sT;
        }

        public static class SetDefaultManualAction extends Method {
            public Integer offFT;
            public Integer offToM;
            public Integer offToS;
            public Integer offToT;
            public Integer onBrt;
            public Integer onFT;
            public Integer onST;
            public Integer onToM;
            public Integer onToS;
            public Integer onToT;
        }

        public static class SetMode extends Method {
            public String mode;
        }

        public static class WeekdayRoutineItem {
            public List<OriginRoutine> array;

            /* JADX INFO: renamed from: en, reason: collision with root package name */
            public Integer f73585en;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73586id;
            public String name;
            public List<Integer> wday;
        }

        public SensorTrigger(SetDefaultManualAction setDefaultManualAction) {
            this.set_default_manual_action = setDefaultManualAction;
        }

        public SensorTrigger(GetDefaultManualAction getDefaultManualAction) {
            this.get_default_manual_action = getDefaultManualAction;
        }

        public SensorTrigger(AddWeekdayRoutine addWeekdayRoutine) {
            this.add_weekday_routine = addWeekdayRoutine;
        }

        public SensorTrigger(EditWeekdayRoutine editWeekdayRoutine) {
            this.edit_weekday_routine = editWeekdayRoutine;
        }

        public SensorTrigger(DeleteWeekdayRoutine deleteWeekdayRoutine) {
            this.delete_weekday_routine = deleteWeekdayRoutine;
        }

        public SensorTrigger(GetWeekdayRoutine getWeekdayRoutine) {
            this.get_weekday_routine = getWeekdayRoutine;
        }

        public SensorTrigger(SetMode setMode) {
            this.set_mode = setMode;
        }

        public SensorTrigger(GetMode getMode) {
            this.get_mode = getMode;
        }
    }

    public static class System extends Module {
        public CloseDeviceBle close_device_ble;
        public DownloadFirmware download_firmware;
        public FlashFirmware flash_firmware;
        public GetDeviceIcon get_dev_icon;
        public GetDownloadState get_download_state;
        public GetLinkieOn get_lnk_on;
        public GetSupHoldOn get_sup_hold_on;
        public GetSysInfo get_sysinfo;
        public Reboot reboot;
        public Reset reset;
        public SetDeviceAlias set_dev_alias;
        public SetDeviceIcon set_dev_icon;
        public SetDeviceLocation set_dev_location;
        public SetLEDOff set_led_off;
        public SetLinkieOn set_lnk_on;
        public SetOnboardingStatus set_onboarding_status;
        public SetRelayState set_relay_state;
        public SetSupHoldOn set_sup_hold_on;

        public static class CloseDeviceBle extends Method {
        }

        public static class DownloadFirmware extends Method {
            public String url;
        }

        public static class FlashFirmware extends Method {
        }

        public static class GetDeviceIcon extends Method {
            public String hash;
            public String icon;
        }

        public static class GetDownloadState extends Method {
            public Integer flash_time;
            public Integer ratio;
            public Integer reboot_time;
            public Integer status;
        }

        public static class GetLinkieOn extends Method {
            public Integer lnk_on;
        }

        public static class GetSupHoldOn extends Method {
            public Integer ho_time;
            public Integer sup_hold_on;
        }

        public static class GetSysInfo extends Method {
            public String active_mode;
            public String alias;
            public Integer child_num;
            public List<Child> children;
            public String dev_name;
            public String deviceId;
            public String feature;
            public String fwId;
            public Integer hold_on;
            public String hwId;
            public String hw_ver;
            public String icon_hash;
            public Double latitude;
            public Integer latitude_i;
            public Integer led_off;
            public Integer lnk_on;
            public Double longitude;
            public Integer longitude_i;
            public String mac;
            public String mic_type;
            public String model;
            public Integer ntc_state;
            public String oemId;
            public Integer on_time;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String tid;
            public String type;
            public Integer updating;
        }

        public static class Reboot extends Method {
            public Integer delay;
        }

        public static class Reset extends Method {
            public Integer delay;
            public Integer no_reboot;
        }

        public static class SetDeviceAlias extends Method {
            public String alias;
        }

        public static class SetDeviceIcon extends Method {
            public String hash;
            public String icon;
        }

        public static class SetDeviceLocation extends Method {
            public Double latitude;
            public Integer latitude_i;
            public Double longitude;
            public Integer longitude_i;
        }

        public static class SetLEDOff extends Method {
            public Integer off;
        }

        public static class SetLinkieOn extends Method {
            public Integer lnk_on;
        }

        public static class SetOnboardingStatus extends Method {
            public String value;
        }

        public static class SetRelayState extends Method {
            public Integer state;
        }

        public static class SetSupHoldOn extends Method {
            public Integer ho_time;
            public Integer sup_hold_on;
        }

        public System(Reboot reboot) {
            this.reboot = reboot;
        }

        public System(Reset reset) {
            this.reset = reset;
        }

        public System(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }

        public System(SetDeviceAlias setDeviceAlias) {
            this.set_dev_alias = setDeviceAlias;
        }

        public System(SetRelayState setRelayState) {
            this.set_relay_state = setRelayState;
        }

        public System(DownloadFirmware downloadFirmware) {
            this.download_firmware = downloadFirmware;
        }

        public System(GetDownloadState getDownloadState) {
            this.get_download_state = getDownloadState;
        }

        public System(FlashFirmware flashFirmware) {
            this.flash_firmware = flashFirmware;
        }

        public System(GetDeviceIcon getDeviceIcon) {
            this.get_dev_icon = getDeviceIcon;
        }

        public System(SetDeviceIcon setDeviceIcon) {
            this.set_dev_icon = setDeviceIcon;
        }

        public System(GetLinkieOn getLinkieOn) {
            this.get_lnk_on = getLinkieOn;
        }

        public System(SetLinkieOn setLinkieOn) {
            this.set_lnk_on = setLinkieOn;
        }

        public System(SetLEDOff setLEDOff) {
            this.set_led_off = setLEDOff;
        }

        public System(SetDeviceLocation setDeviceLocation) {
            this.set_dev_location = setDeviceLocation;
        }

        public System(SetOnboardingStatus setOnboardingStatus) {
            this.set_onboarding_status = setOnboardingStatus;
        }

        public System(CloseDeviceBle closeDeviceBle) {
            this.close_device_ble = closeDeviceBle;
        }

        public System(GetSupHoldOn getSupHoldOn) {
            this.get_sup_hold_on = getSupHoldOn;
        }

        public System(SetSupHoldOn setSupHoldOn) {
            this.set_sup_hold_on = setSupHoldOn;
        }
    }

    public static class Time extends Module {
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

        public Time(SetTimeZone setTimeZone) {
            this.set_timezone = setTimeZone;
        }

        public Time(GetTimeZone getTimeZone) {
            this.get_timezone = getTimeZone;
        }

        public Time(GetTime getTime) {
            this.get_time = getTime;
        }
    }

    public static class Weave extends Module {
        public Disable disable;
        public GetInfo get_info;
        public SetTicket set_ticket;

        public static class Disable extends Method {
        }

        public static class GetInfo extends Method {
            public String daemon_running;
            public Integer reg_status;
            public String registration;
        }

        public static class SetTicket extends Method {
            public String error_code;
            public String status;
            public String ticket;
        }

        public Weave(SetTicket setTicket) {
            this.set_ticket = setTicket;
        }

        public Weave(GetInfo getInfo) {
            this.get_info = getInfo;
        }

        public Weave(Disable disable) {
            this.disable = disable;
        }
    }

    public void setContext(String str, List<String> list) {
        Context context = new Context();
        context.source = str;
        context.child_ids = list;
        this.context = context;
    }

    public void setContext(String str, String str2) {
        Context context = new Context();
        context.source = str;
        context.tid = str2;
        this.context = context;
    }

    public TPSmartPlugCommand(System system) {
        this.system = system;
    }

    public TPSmartPlugCommand(NetIf netIf) {
        this.netif = netIf;
    }

    public TPSmartPlugCommand(Time time) {
        this.time = time;
    }

    public TPSmartPlugCommand(EMeter eMeter) {
        this.emeter = eMeter;
    }

    public TPSmartPlugCommand(CnCloud cnCloud) {
        this.cnCloud = cnCloud;
    }

    public TPSmartPlugCommand(Schedule schedule) {
        this.schedule = schedule;
    }

    public TPSmartPlugCommand(CountDown countDown) {
        this.count_down = countDown;
    }

    public TPSmartPlugCommand(AntiTheft antiTheft) {
        this.anti_theft = antiTheft;
    }

    public TPSmartPlugCommand(PeerOnboard peerOnboard) {
        this.peerOnboard = peerOnboard;
    }

    public TPSmartPlugCommand(Manage manage) {
        this.manage = manage;
    }

    public TPSmartPlugCommand(MotionSensor motionSensor) {
        this.motionSensor = motionSensor;
    }

    public TPSmartPlugCommand(LightSensor lightSensor) {
        this.lightSensor = lightSensor;
    }

    public TPSmartPlugCommand(SensorTrigger sensorTrigger) {
        this.sensorTrigger = sensorTrigger;
    }

    public TPSmartPlugCommand(HomeKit homeKit) {
        this.homeKit = homeKit;
    }
}
