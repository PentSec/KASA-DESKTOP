package com.tplinkra.smartplug.hsall.api;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TPDimmableSmartSwitchCommand {
    public Context context;

    @c(Module.DIMMER)
    public Dimmer dimmer;

    @c(TPSmartPlugCommand.Module.NETIF)
    public Netif netif;

    @c("schedule")
    public Schedule schedule;
    public System system;

    public static class Context extends Module {
        public String source;
    }

    public static class DimmerState {
        public Integer brightness;
        public Integer on_off;
        public Integer transition_period;
    }

    public static class LightState {
        public Integer brightness;
        public String mode;
    }

    public static abstract class Method {
        public Integer err_code;
        public String err_msg;
    }

    public static abstract class Module {
        public static final String CONTEXT = "context";
        public static final String DIMMER = "smartlife.iot.dimmer";
        public static final String SYSTEM = "system";
    }

    public static class Netif extends Module {
        public GetStaInfo get_stainfo;

        public static class GetStaInfo extends Method {
            public Integer key_type;
            public Integer rssi;
            public String ssid;
        }

        public Netif(GetStaInfo getStaInfo) {
            this.get_stainfo = getStaInfo;
        }
    }

    public static class PreferredState extends LightState {
        public Integer index;
    }

    public static class Rule {
        public Integer day;
        public Integer eact;
        public Integer emin;
        public Integer enable;
        public Integer eoffset;
        public Integer etime_opt;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73563id;
        public Integer month;
        public String name;
        public Integer remain;
        public Integer repeat;
        public DimmerState s_dimmer;
        public Integer sact;
        public Integer smin;
        public Integer soffset;
        public Integer stime_opt;
        public List<Integer> wday;
        public Integer year;
    }

    public TPDimmableSmartSwitchCommand(Module module) {
        if (module instanceof Dimmer) {
            this.dimmer = (Dimmer) module;
            return;
        }
        if (module instanceof System) {
            this.system = (System) module;
            return;
        }
        if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
        } else if (module instanceof Netif) {
            this.netif = (Netif) module;
        } else if (module instanceof Context) {
            this.context = (Context) module;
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

    public static class Dimmer extends Module {
        public CalibrateBrightness calibrate_brightness;
        public DeviceCheckTest device_check_test;
        public GetDefaultBehavior get_default_behavior;
        public GetDimmerParameters get_dimmer_parameters;
        public ResetDimmerSettings reset_dimmer_settings;
        public SetBrightness set_brightness;
        public SetDimmerTransition set_dimmer_transition;
        public SetDoubleClickAction set_double_click_action;
        public SetFadeOffTimeSettings set_fade_off_time;
        public SetFadeOnTimeSettings set_fade_on_time;
        public SetGentleOffTime set_gentle_off_time;
        public SetGentleOnTime set_gentle_on_time;
        public SetLongPressAction set_long_press_action;
        public SetPreferredState set_preferred_state;
        public SetSwitchState set_switch_state;
        public TestDimmerCalibration test_dimmer_calibration;

        public static class CalibrateBrightness extends Method {
            public Integer maxThreshold;
            public Integer minThreshold;
        }

        public static class DeviceCheckTest extends Method {
            public Integer type;
        }

        public static class GetDefaultBehavior extends Method {
            public PreferredState double_click;
            public PreferredState hard_on;
            public PreferredState long_press;
            public PreferredState soft_on;
        }

        public static class GetDimmerParameters extends Method {
            public Integer bulb_type;
            public Integer fadeOffTime;
            public Integer fadeOnTime;
            public Integer gentleOffTime;
            public Integer gentleOnTime;
            public Integer maxThreshold;
            public Integer minThreshold;
            public Integer rampRate;
        }

        public static class ResetDimmerSettings extends Method {
        }

        public static class SetBrightness extends Method {
            public Integer brightness;
        }

        public static class SetDimmerTransition extends Method {
            public Integer brightness;
            public Integer duration;
            public String mode;
        }

        public static class SetDoubleClickAction extends Method {
            public Integer index;
            public String mode;
        }

        public static class SetFadeOffTimeSettings extends Method {
            public Integer fadeTime;
        }

        public static class SetFadeOnTimeSettings extends Method {
            public Integer fadeTime;
        }

        public static class SetGentleOffTime extends Method {
            public Integer duration;
        }

        public static class SetGentleOnTime extends Method {
            public Integer duration;
        }

        public static class SetLongPressAction extends Method {
            public Integer index;
            public String mode;
        }

        public static class SetPreferredState extends Method {
            public Integer brightness;
            public Integer index;
        }

        public static class SetSwitchState extends Method {
            public Integer state;
        }

        public static class TestDimmerCalibration extends Method {
            public Integer delay;
            public Integer duration;
        }

        public Dimmer(CalibrateBrightness calibrateBrightness) {
            this.calibrate_brightness = calibrateBrightness;
        }

        public Dimmer(TestDimmerCalibration testDimmerCalibration) {
            this.test_dimmer_calibration = testDimmerCalibration;
        }

        public Dimmer(SetSwitchState setSwitchState) {
            this.set_switch_state = setSwitchState;
        }

        public Dimmer(SetBrightness setBrightness) {
            this.set_brightness = setBrightness;
        }

        public Dimmer(SetDimmerTransition setDimmerTransition) {
            this.set_dimmer_transition = setDimmerTransition;
        }

        public Dimmer(GetDimmerParameters getDimmerParameters) {
            this.get_dimmer_parameters = getDimmerParameters;
        }

        public Dimmer(SetGentleOffTime setGentleOffTime) {
            this.set_gentle_off_time = setGentleOffTime;
        }

        public Dimmer(SetGentleOnTime setGentleOnTime) {
            this.set_gentle_on_time = setGentleOnTime;
        }

        public Dimmer(SetPreferredState setPreferredState) {
            this.set_preferred_state = setPreferredState;
        }

        public Dimmer(GetDefaultBehavior getDefaultBehavior) {
            this.get_default_behavior = getDefaultBehavior;
        }

        public Dimmer(SetFadeOnTimeSettings setFadeOnTimeSettings) {
            this.set_fade_on_time = setFadeOnTimeSettings;
        }

        public Dimmer(SetFadeOffTimeSettings setFadeOffTimeSettings) {
            this.set_fade_off_time = setFadeOffTimeSettings;
        }

        public Dimmer(SetDoubleClickAction setDoubleClickAction) {
            this.set_double_click_action = setDoubleClickAction;
        }

        public Dimmer(SetLongPressAction setLongPressAction) {
            this.set_long_press_action = setLongPressAction;
        }

        public Dimmer(ResetDimmerSettings resetDimmerSettings) {
            this.reset_dimmer_settings = resetDimmerSettings;
        }

        public Dimmer(DeviceCheckTest deviceCheckTest) {
            this.device_check_test = deviceCheckTest;
        }
    }

    public static class Schedule extends Module {
        public AddRule add_rule;
        public DeleteAllRules delete_all_rules;
        public DeleteRule delete_rule;
        public EditRule edit_rule;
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
            public String f73564id;
            public Integer month;
            public String name;
            public Integer repeat;
            public DimmerState s_dimmer;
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
            public String f73565id;
        }

        public static class EditRule extends BaseRuleMethod {
        }

        public static class GetNextAction extends Method {
            public Integer action;
            public DimmerState dimmer;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73566id;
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

        public Schedule(AddRule addRule) {
            this.add_rule = addRule;
        }

        public Schedule(EditRule editRule) {
            this.edit_rule = editRule;
        }

        public Schedule(GetRules getRules) {
            this.get_rules = getRules;
        }

        public Schedule(GetNextAction getNextAction) {
            this.get_next_action = getNextAction;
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
    }

    public static class System extends Module {
        public GetSysInfo get_sysinfo;
        public Reset reset;

        public static class GetSysInfo extends Method {
            public String active_mode;
            public String alias;
            public Integer brightness;
            public Integer dc_state;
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
            public Integer max_thr;
            public String mic_type;
            public String model;
            public NextAction next_action;
            public String oemId;
            public Integer on_time;
            public List<PreferredState> preferred_state;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String type;
            public Integer updating;
        }

        public class NextAction {
            public Integer action;
            public DimmerState dimmer;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            public String f73567id;
            public Integer schd_time;
            public Integer type;

            public NextAction() {
            }
        }

        public static class Reset extends Method {
            public Integer delay;
            public Integer no_reboot;
        }

        public System(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }

        public System(Reset reset) {
            this.reset = reset;
        }
    }

    public TPDimmableSmartSwitchCommand(Dimmer dimmer) {
        this.dimmer = dimmer;
    }

    public TPDimmableSmartSwitchCommand(System system) {
        this.system = system;
    }
}
