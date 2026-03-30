package com.tplinkra.smartplug.linkie.api;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.Cloud;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Bind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.GetInfo;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Unbind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.debug.Debug;
import com.tplinkra.tpcommon.model.smartlife.iot.common.debug.methods.SetServerURL;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.System;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadFirmware;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.TimeSetting;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieSmartPlugCommand {

    @c("smartlife.common.cloud")
    public LinkieCloud cloud;
    public Context context;

    @c("smartlife.iot.smartplug.countDown")
    public CountDown countDown;

    @c("smartlife.common.dateTime")
    public TimeSetting dateTime;

    @c("smartlife.common.debug")
    public Debug debug;

    @c("smartlife.iot.smartplug.plug")
    public Plug plug;

    @c("smartlife.iot.smartplug.schedule")
    public Schedule schedule;

    @c("system")
    public SysInfo sysInfo;

    @c("smartlife.common.system")
    public LinkieSystem system;

    public static class Context extends Module {
        public String source;
        public String tid;
    }

    public static class LinkieCloud extends Cloud {
        public GetFWList get_fw_list;
        public SetCloudMod set_cloud_mod;

        public static class FwInfo extends Method {
            public Integer fw_location;
            public String fw_release_date;
            public String fw_release_log;
            public String fw_release_log_url;
            public Integer fw_type;
            public String fw_url;
            public String fw_ver;
        }

        public static class GetFWList extends Method {
            public List<FwInfo> fw_list;
        }

        public enum Mode {
            PRD(AppEnvironment.DIST),
            DEV("dev"),
            TEST(PlaySelectAudioParams.TYPE_TEST);

            private String value;

            Mode(String str) {
                this.value = str;
            }

            public String getValue() {
                return this.value;
            }

            public void setValue(String str) {
                this.value = str;
            }
        }

        public static class SetCloudMod extends Method {
            public String mode;
        }

        public LinkieCloud(Bind bind) {
            super(bind);
        }

        public LinkieCloud(Unbind unbind) {
            super(unbind);
        }

        public LinkieCloud(SetServerURL setServerURL) {
            super(setServerURL);
        }

        public LinkieCloud(SetCloudMod setCloudMod) {
            this.set_cloud_mod = setCloudMod;
        }

        public LinkieCloud(GetInfo getInfo) {
            super(getInfo);
        }

        public LinkieCloud(GetFWList getFWList) {
            this.get_fw_list = getFWList;
        }
    }

    public static class LinkieSystem extends System {
        public FlashFirmware flash_firmware;
        public DownloadStatus get_download_status;

        public static class DownloadStatus extends Method {
            public Integer flash_sec;
            public Integer ratio;
            public Integer reboot_sec;
            public String status;
        }

        public static class FlashFirmware extends Method {
        }

        public LinkieSystem(DownloadFirmware downloadFirmware) {
            super(downloadFirmware);
        }

        public LinkieSystem(FlashFirmware flashFirmware) {
            this.flash_firmware = flashFirmware;
        }

        public LinkieSystem(DownloadStatus downloadStatus) {
            this.get_download_status = downloadStatus;
        }
    }

    public static class SysInfo extends Module {
        public GetSysInfo get_sysinfo;

        public static class GetSysInfo extends Method {
            public String active_mode;
            public String alias;
            public String dev_name;
            public String deviceId;
            public String feature;
            public String fwId;
            public String hwId;
            public String hw_ver;
            public Double latitude;
            public Integer led_off;
            public Double longitude;
            public String mac;
            public String model;
            public String oemId;
            public Integer on_time;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String type;
            public Integer updating;
        }

        public SysInfo(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }
    }

    public LinkieSmartPlugCommand(Module module) {
        if (module instanceof SysInfo) {
            this.sysInfo = (SysInfo) module;
            return;
        }
        if (module instanceof Plug) {
            this.plug = (Plug) module;
            return;
        }
        if (module instanceof Cloud) {
            this.cloud = (LinkieCloud) module;
            return;
        }
        if (module instanceof Debug) {
            this.debug = (Debug) module;
            return;
        }
        if (module instanceof TimeSetting) {
            this.dateTime = (TimeSetting) module;
            return;
        }
        if (module instanceof System) {
            this.system = (LinkieSystem) module;
        } else if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
        } else if (module instanceof CountDown) {
            this.countDown = (CountDown) module;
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

    public static class CountDown extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public EditRule edit_rule;
        public GetRules get_rules;

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public Integer act;
            public String conflict_id;
            public Integer delay_sec;
            public Boolean enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73588id;
            public String name;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetRules extends Method {
            public Boolean enable;
            public List<Rule> rule_list;
        }

        public static class Rule {
            public Integer act;
            public Integer delay_sec;
            public Boolean enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73589id;
            public String name;
            public Integer remain_delay;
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

        public CountDown(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class Plug extends Module {
        public EraseRuntimeStat erase_runtime_stat;
        public GetDayStat get_day_stat;
        public GetNextAction get_next_action;
        public SetStatus set_status;

        public static class DayList extends Method {
            public Integer day;
            public Integer month;
            public Integer time_min;
            public Integer year;
        }

        public static class EraseRuntimeStat extends Method {
        }

        public static class GetDayStat extends Method {
            public List<DayList> day_list;
            public Integer month;
            public Integer year;
        }

        public static class GetNextAction extends Method {
            public Integer action;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73590id;
            public Integer schd_sec;
            public Integer type;
        }

        public static class SetStatus extends Method {
            public String enable;
        }

        public Plug(SetStatus setStatus) {
            this.set_status = setStatus;
        }

        public Plug(EraseRuntimeStat eraseRuntimeStat) {
            this.erase_runtime_stat = eraseRuntimeStat;
        }

        public Plug(GetNextAction getNextAction) {
            this.get_next_action = getNextAction;
        }

        public Plug(GetDayStat getDayStat) {
            this.get_day_stat = getDayStat;
        }
    }

    public static class Schedule extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
        public GetDayStat get_daystat;
        public GetNextAction get_next_action;
        public GetRules get_rules;

        public static class AddRule extends BaseRuleMethod {
        }

        public static class BaseRuleMethod extends Method {
            public String conflict_id;
            public Integer day;
            public Integer eact;
            public Integer emin;
            public boolean enable;
            public Integer etime_opt;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73591id;
            public Integer month;
            public String name;
            public Integer repeat;
            public Integer sact;
            public Integer smin;
            public Integer stime_opt;
            public List<Integer> wday;
            public Integer year;
        }

        public static class DayList extends Method {
            public Integer day;
            public Integer month;
            public Integer time;
            public Integer year;
        }

        public static class DeleteAllRules extends Method {
        }

        public static class DeleteRule extends Method {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73592id;
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetDayStat extends Method {
            public List<DayList> day_list;
            public Integer month;
            public Integer year;
        }

        public static class GetNextAction extends Method {
            public Integer action;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73593id;
            public Integer schd_time;
            public Integer type;
        }

        public static class GetRules extends Method {
            public Boolean enable;
            public List<Rule> rule_list;
        }

        public static class Rule {
            public Integer day;
            public Boolean enable;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73594id;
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

        public Schedule(GetNextAction getNextAction) {
            this.get_next_action = getNextAction;
        }

        public Schedule(GetDayStat getDayStat) {
            this.get_daystat = getDayStat;
        }
    }

    public LinkieSmartPlugCommand(SysInfo sysInfo) {
        this.sysInfo = sysInfo;
    }

    public LinkieSmartPlugCommand(Plug plug) {
        this.plug = plug;
    }

    public LinkieSmartPlugCommand(CountDown countDown) {
        this.countDown = countDown;
    }

    public LinkieSmartPlugCommand(LinkieSystem linkieSystem) {
        this.system = linkieSystem;
    }

    public LinkieSmartPlugCommand(LinkieCloud linkieCloud) {
        this.cloud = linkieCloud;
    }

    public LinkieSmartPlugCommand(Schedule schedule) {
        this.schedule = schedule;
    }
}
