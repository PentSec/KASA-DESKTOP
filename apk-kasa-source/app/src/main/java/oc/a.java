package oc;

import android.content.Context;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: SmartModeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String A(Context context, int i11) {
        int i12 = i11 / 3600;
        String str = "";
        if (i12 > 0) {
            str = "" + context.getString(p.hours, Integer.valueOf(i12));
        }
        int i13 = i11 % 3600;
        int i14 = i13 / 60;
        if (i14 > 0) {
            str = str + SSLClient.WHITE_SPACE + context.getString(p.minutes, Integer.valueOf(i14));
        }
        int i15 = i13 % 60;
        if (i15 <= 0) {
            return str;
        }
        return str + SSLClient.WHITE_SPACE + context.getString(p.seconds, Integer.valueOf(i15));
    }

    public static String B(Context context, ManualAction manualAction) {
        if (context == null || manualAction == null || manualAction.getOffSleepType() == null) {
            return "";
        }
        int iIntValue = manualAction.getOffSleepType().intValue();
        if (iIntValue == 0) {
            return F(manualAction.getOffSleepSeconds() != null ? manualAction.getOffSleepSeconds().intValue() : 0);
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? "" : context.getString(p.dimmer_setting_sleep_until_next_manual_on);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(p.dimmer_setting_sleep_until_the_next));
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(y(context, manualAction.getOffSleepCertainTime() != null ? manualAction.getOffSleepCertainTime().intValue() : 0));
        return sb2.toString();
    }

    public static String C(Context context, ManualAction manualAction) {
        if (context == null || manualAction == null || manualAction.getOnSleepType() == null) {
            return "";
        }
        int iIntValue = manualAction.getOnSleepType().intValue();
        if (iIntValue == 0) {
            return F(manualAction.getOnSleepSeconds() != null ? manualAction.getOnSleepSeconds().intValue() : 0);
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? "" : context.getString(p.dimmer_setting_sleep_until_next_manual_off);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(p.dimmer_setting_sleep_until_the_next));
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(y(context, manualAction.getOnSleepCertainTime() != null ? manualAction.getOnSleepCertainTime().intValue() : 0));
        return sb2.toString();
    }

    public static boolean D(DeviceContext deviceContext) {
        return !DeviceRegistry.SmartPlug.KS200M.equalsIgnoreCase(deviceContext.getModel());
    }

    public static String E(Context context, int i11) {
        return context == null ? "" : i11 < 60 ? context.getString(p.dimmer_settings_seconds, String.valueOf(i11)) : context.getString(p.minutes, Integer.valueOf(i11 / 60));
    }

    public static String F(int i11) {
        int i12 = i11 / 3600;
        int i13 = i11 % 3600;
        return String.format("%02d:%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i13 / 60), Integer.valueOf(i13 % 60));
    }

    private static SmartMode a() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(1440);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(300);
        routine.setOnStatus(1);
        routine.setOnBrightness(100);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    private static SmartMode b() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(360);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(120);
        routine.setOnStatus(1);
        routine.setOnBrightness(20);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ManualAction manualAction2 = new ManualAction();
        manualAction2.setOnSleepType(0);
        manualAction2.setOnSleepSeconds(300);
        manualAction2.setOnSleepCertainTime(0);
        manualAction2.setOffSleepType(0);
        manualAction2.setOffSleepSeconds(300);
        manualAction2.setOffSleepCertainTime(0);
        manualAction2.setOnBrightnessResumeType(1);
        manualAction2.setOnBrightnessResumeValue(100);
        manualAction2.setOnFadeInTime(2);
        manualAction2.setOnFadeOutTime(5);
        Routine routine2 = new Routine();
        routine2.setStartTime(360);
        routine2.setEndTime(1440);
        routine2.setColor(1);
        routine2.setOnTriggerType(2);
        routine2.setOffTriggerType(2);
        routine2.setOffWaitTime(120);
        routine2.setOnStatus(1);
        routine2.setOnBrightness(100);
        routine2.setOnFadeTime(2);
        routine2.setOffFadeTime(5);
        routine2.setManualAction(manualAction2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        arrayList.add(routine2);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    public static SmartMode c() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(1440);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(60);
        routine.setOnStatus(1);
        routine.setOnBrightness(100);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    private static SmartMode d() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(1440);
        routine.setColor(0);
        routine.setOnTriggerType(1);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(300);
        routine.setOnStatus(1);
        routine.setOnBrightness(100);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    private static SmartMode e() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(360);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(60);
        routine.setOnStatus(1);
        routine.setOnBrightness(20);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(3);
        routine.setManualAction(manualAction);
        ManualAction manualAction2 = new ManualAction();
        manualAction2.setOnSleepType(0);
        manualAction2.setOnSleepSeconds(300);
        manualAction2.setOnSleepCertainTime(0);
        manualAction2.setOffSleepType(0);
        manualAction2.setOffSleepSeconds(300);
        manualAction2.setOffSleepCertainTime(0);
        manualAction2.setOnBrightnessResumeType(1);
        manualAction2.setOnBrightnessResumeValue(100);
        manualAction2.setOnFadeInTime(2);
        manualAction2.setOnFadeOutTime(5);
        Routine routine2 = new Routine();
        routine2.setStartTime(360);
        routine2.setEndTime(1440);
        routine2.setColor(1);
        routine2.setOnTriggerType(2);
        routine2.setOffTriggerType(2);
        routine2.setOffWaitTime(60);
        routine2.setOnStatus(1);
        routine2.setOnBrightness(100);
        routine2.setOnFadeTime(2);
        routine2.setOffFadeTime(3);
        routine2.setManualAction(manualAction2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        arrayList.add(routine2);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    private static SmartMode f() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(1440);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(0);
        routine.setOffWaitTime(60);
        routine.setOnStatus(1);
        routine.setOnBrightness(100);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    private static SmartMode g() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(0);
        routine.setEndTime(360);
        routine.setColor(0);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(120);
        routine.setOnStatus(1);
        routine.setOnBrightness(20);
        routine.setOnFadeTime(3);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        ManualAction manualAction2 = new ManualAction();
        manualAction2.setOnSleepType(0);
        manualAction2.setOnSleepSeconds(300);
        manualAction2.setOnSleepCertainTime(0);
        manualAction2.setOffSleepType(0);
        manualAction2.setOffSleepSeconds(300);
        manualAction2.setOffSleepCertainTime(0);
        manualAction2.setOnBrightnessResumeType(1);
        manualAction2.setOnBrightnessResumeValue(100);
        manualAction2.setOnFadeInTime(2);
        manualAction2.setOnFadeOutTime(5);
        Routine routine2 = new Routine();
        routine2.setStartTime(360);
        routine2.setEndTime(1440);
        routine2.setColor(1);
        routine2.setOnTriggerType(2);
        routine2.setOffTriggerType(2);
        routine2.setOffWaitTime(120);
        routine2.setOnStatus(1);
        routine2.setOnBrightness(100);
        routine2.setOnFadeTime(2);
        routine2.setOffFadeTime(5);
        routine2.setManualAction(manualAction2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(routine);
        arrayList.add(routine2);
        SmartMode smartMode = new SmartMode();
        smartMode.setEnable(1);
        smartMode.setName("");
        smartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        smartMode.setRoutineList(arrayList);
        return smartMode;
    }

    public static List<SmartMode> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(b());
        arrayList.add(e());
        arrayList.add(g());
        arrayList.add(f());
        arrayList.add(d());
        arrayList.add(a());
        arrayList.add(i());
        return arrayList;
    }

    private static SmartMode i() {
        return a();
    }

    public static String j(Context context, int i11, boolean z11) {
        if (context == null) {
            return "";
        }
        if (z11) {
            return context.getString(p.dimmer_setting_last_on_state);
        }
        return i11 + "%";
    }

    public static String k(Context context, boolean z11, Routine routine) {
        if (context == null || routine == null || z11) {
            return context.getString(p.manual_on) + " & " + context.getString(p.manual_off);
        }
        return (routine.getOnTriggerType() == 0 ? context.getString(p.manual_on) : context.getString(p.auto_on)) + " & " + (routine.getOffTriggerType() == 0 ? context.getString(p.manual_off) : context.getString(p.auto_off));
    }

    public static int l(Context context) {
        if (context == null) {
            return 0;
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(context.getApplicationContext());
        return (timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin();
    }

    private static String m(Context context, int i11, int i12, int i13) {
        return i11 != 0 ? i11 != 1 ? i12 != 0 ? context.getString(p.switch_on_motion_dark_des, j(context, i13, false)) : context.getString(p.switch_on_motion_dark_last_on_brightness_des) : i12 != 0 ? context.getString(p.switch_on_motion_des, j(context, i13, false)) : context.getString(p.switch_on_motion_last_on_brightness_des) : i12 != 0 ? context.getString(p.switch_on_manual_des, j(context, i13, false)) : context.getString(p.switch_on_manual_last_on_brightness_des);
    }

    public static String n(Context context, int i11) {
        if (context == null) {
            return "";
        }
        if (i11 == 0) {
            return context.getString(p.dimmer_settings_fade_on_off_instant);
        }
        return i11 + SSLClient.WHITE_SPACE + context.getString(p.text_seconds);
    }

    public static String o(Context context, int i11, int i12) {
        return context == null ? "" : i11 != 0 ? context.getString(p.switch_off_no_motion, E(context, i12)) : context.getString(p.switch_on_trigger_manual);
    }

    public static String p(Context context, int i11, int i12, int i13, DeviceContext deviceContext) {
        return context == null ? "" : D(deviceContext) ? m(context, i11, i12, i13) : x(context, i11);
    }

    public static String q(Context context, int i11) {
        return context == null ? "" : i11 != 0 ? i11 != 1 ? context.getString(p.motion_and_dark) : context.getString(p.sensor_state_motion) : context.getString(p.switch_on_trigger_manual);
    }

    public static String r(Context context, SmartMode smartMode, Boolean bool, Boolean bool2) {
        int iV = v(smartMode, bool, bool2);
        return iV == 1 ? context.getString(p.turn_on_motion_sensor_to_attractive_alert) : iV == 2 ? context.getString(p.turn_on_light_sensor_to_attractive_alert) : iV == 3 ? context.getString(p.turn_on_motion_light_sensor_to_attractive_alert) : "";
    }

    private static int s(SmartMode smartMode) {
        int onTriggerType = 0;
        if (smartMode != null && smartMode.getRoutineList() != null) {
            for (Routine routine : smartMode.getRoutineList()) {
                if (routine.getOnTriggerType() == 2) {
                    return 2;
                }
                if (routine.getOnTriggerType() > 0) {
                    onTriggerType = routine.getOnTriggerType();
                }
            }
        }
        return onTriggerType;
    }

    public static String t(Context context, DeviceContext deviceContext) {
        return (context == null || deviceContext == null) ? "" : (DeviceRegistry.SmartPlug.KS220M.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.ES20M.equalsIgnoreCase(deviceContext.getModel())) ? context.getString(p.smart_dimmer) : DeviceRegistry.SmartPlug.KS200M.equalsIgnoreCase(deviceContext.getModel()) ? context.getString(p.smart_switch) : "";
    }

    public static int u(SmartModeState smartModeState) {
        if (smartModeState == null) {
            return 0;
        }
        return v(smartModeState.getSmartMode(), smartModeState.getMotionSensorEnabled(), smartModeState.getLightSensorEnabled());
    }

    public static int v(SmartMode smartMode, Boolean bool, Boolean bool2) {
        int i11 = 0;
        if (smartMode == null) {
            return 0;
        }
        int iS = s(smartMode);
        boolean z11 = iS != 0;
        boolean z12 = iS == 2;
        if (z11 && bool != null && !bool.booleanValue()) {
            i11 = 1;
        }
        return (!z12 || bool2 == null || bool2.booleanValue()) ? i11 : i11 ^ 2;
    }

    public static String w(Context context, int i11, int i12) {
        return context == null ? "" : i11 == 0 ? context.getString(p.switch_off_trigger_manual_des_in_card) : context.getString(p.switch_off_no_motion_des, E(context, i12));
    }

    private static String x(Context context, int i11) {
        return i11 != 0 ? i11 != 1 ? context.getString(p.ks220_switch_on_motion_dark_des) : context.getString(p.ks220_switch_on_motion_des) : context.getString(p.ks220_switch_on_manual_des);
    }

    public static String y(Context context, int i11) {
        if (context == null) {
            return "";
        }
        TpTime tpTimeC = TpTime.c(i11 >= 1440 ? i11 - 1440 : i11, context);
        if (i11 < 1440) {
            return tpTimeC.e(context);
        }
        return tpTimeC.e(context) + SSLClient.WHITE_SPACE + context.getString(p.smart_action_motion_sensing_create_plus_one_day);
    }

    public static String z(Context context, int i11) {
        if (context == null) {
            return "";
        }
        TpTime tpTimeC = TpTime.c(i11 >= 1440 ? i11 - 1440 : i11, context);
        if (i11 < 1440) {
            return tpTimeC.e(context);
        }
        return tpTimeC.e(context) + SSLClient.WHITE_SPACE + "(" + context.getString(p.smart_action_motion_sensing_create_plus_one_day) + ")";
    }
}
