package uo;

import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CountdownRuleBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.TimeOfUseConfig;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import f00.EventValuePair;

/* JADX INFO: compiled from: DetailFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: compiled from: DetailFireBaseUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90946a;

        static {
            int[] iArr = new int[RuleTimeType.values().length];
            f90946a = iArr;
            try {
                iArr[RuleTimeType.SUNSET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90946a[RuleTimeType.SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90946a[RuleTimeType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void A(String str, ThingUsage thingUsage) {
        if (thingUsage == null || thingUsage.getTimeUsage() == null) {
            return;
        }
        f00.c.g("detail", "time_usage", str, new EventValuePair("time_usage_in_thirty_days", com.tplink.libbaseui.base.utils.f.d(thingUsage.getTimeUsage().getPast30())));
    }

    public static void B(String str) {
        f00.c.g("energy_detail", "enter_energy_monitoring", str, new EventValuePair[0]);
    }

    public static void C() {
        f00.c.i("runtime", "runtime_click", new EventValuePair[0]);
    }

    public static void D() {
        f00.c.i("schedule", "enter_schedule_page", new EventValuePair[0]);
    }

    public static void E() {
        f00.c.i("timer", "enter_timer_page", new EventValuePair[0]);
    }

    public static void F() {
        f00.c.i("detail", "faq_click", new EventValuePair[0]);
    }

    public static void G(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("favorite", z11 ? "yes" : "no");
        f00.c.g("detail", "detail_favorite", str, eventValuePairArr);
    }

    public static void H(String str, boolean z11) {
        f00.c.g("detail", "plug_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void I(String str, int i11) {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(i11));
        f00.c.g("detail", "preset_click", str, new EventValuePair("state_info", jVar));
    }

    public static void J(String str, String str2) {
        com.google.gson.j jVar = new com.google.gson.j();
        if (TextUtils.isEmpty(str2)) {
            str2 = "Unknown";
        }
        jVar.r("charge_type", str2);
        f00.c.g("energy_detail", "save_charge_type", str, new EventValuePair("charge_type", jVar));
    }

    public static void K(String str, TimeOfUseConfig timeOfUseConfig, String str2, String str3) {
        com.google.gson.j jVar = new com.google.gson.j();
        if (TextUtils.isEmpty(str3)) {
            str3 = "Unknown";
        }
        jVar.r(AuthenticationConstants.FACET_REGION, str3);
        if (TextUtils.isEmpty(str2)) {
            str2 = "Unknown";
        }
        jVar.r("price_unit", str2);
        com.google.gson.j jVarF = xc0.b.j(timeOfUseConfig).f();
        com.google.gson.j jVarU = jVarF.u("summer");
        com.google.gson.j jVarU2 = jVarF.u("winter");
        jVarU.q("offpeak", Float.valueOf(jVarU.s("offpeak").c() / 1000.0f));
        jVarU.q("midpeak", Float.valueOf(jVarU.s("midpeak").c() / 1000.0f));
        jVarU.q("onpeak", Float.valueOf(jVarU.s("onpeak").c() / 1000.0f));
        jVarU2.q("offpeak", Float.valueOf(jVarU.s("offpeak").c() / 1000.0f));
        jVarU2.q("midpeak", Float.valueOf(jVarU.s("midpeak").c() / 1000.0f));
        jVarU2.q("onpeak", Float.valueOf(jVarU.s("onpeak").c() / 1000.0f));
        jVar.o("summer", jVarU);
        jVar.o("winter", jVarU2);
        f00.c.g("energy_detail", "save_periodic_price", str, new EventValuePair("periodic_price_settings", jVar));
    }

    public static void L(String str, float f11, String str2) {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q(FirebaseAnalytics.Param.PRICE, Float.valueOf(f11));
        if (TextUtils.isEmpty(str2)) {
            str2 = "Unknown";
        }
        jVar.r("price_unit", str2);
        f00.c.g("energy_detail", "save_singular_price", str, new EventValuePair("singular_price", jVar));
    }

    public static void M(int i11) {
        f00.c.i("schedule", "schedule_count", new EventValuePair("schedule_count", Integer.valueOf(i11)));
    }

    public static void N(String str) {
        f00.c.g("schedule", "delete_schedule", str, new EventValuePair[0]);
    }

    public static void O(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("result", z11 ? FirebaseAnalytics.Param.SUCCESS : "fail");
        f00.c.g("schedule", "execute_schedule", str, eventValuePairArr);
    }

    public static void P(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("button_state", z11 ? "on" : "off");
        f00.c.g("schedule", "schedule_button_click", str, eventValuePairArr);
    }

    public static void Q(String str) {
        f00.c.g("energy_detail", "select_old_config", str, new EventValuePair[0]);
    }

    public static void R(String str) {
        f00.c.g("energy_detail", "set_new_config", str, new EventValuePair[0]);
    }

    public static void S() {
        f00.c.i("device_icon", "device_setting_icon_click", new EventValuePair[0]);
    }

    public static void T() {
        f00.c.i("detail", "device_share_click", new EventValuePair[0]);
    }

    public static void U(String str, int i11) {
        f00.c.g("detail", "slide_to_change_brightness", str, new EventValuePair(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(i11)));
    }

    public static void V(String str, ThingRuleAwayMode thingRuleAwayMode, boolean z11, String str2) {
        if (thingRuleAwayMode == null) {
            return;
        }
        f00.c.g("away_mode", "start_away_mode", str, new EventValuePair("start_time_type", a(thingRuleAwayMode.getStartTimeType())), new EventValuePair("start_time", b(com.tplink.libbaseui.base.utils.z.b(thingRuleAwayMode.getStartTimeMin(), z11, str2))), new EventValuePair("end_time_type", a(thingRuleAwayMode.getEndTimeType())), new EventValuePair("end_time", b(com.tplink.libbaseui.base.utils.z.b(thingRuleAwayMode.getEndTimeMin(), z11, str2))), new EventValuePair("repeat_day", c(thingRuleAwayMode.getWeekOfDays())));
    }

    public static void W(String str, CountdownRuleBean countdownRuleBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (countdownRuleBean == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) {
            return;
        }
        char c11 = baseALIoTDeviceW0.isTapoProtocolPlug() ? (char) 1 : (baseALIoTDeviceW0.isTapoBulb() && so.a.f(str)) ? (char) 2 : (char) 3;
        int delay = countdownRuleBean.getDelay() / 60;
        com.google.gson.j jVar = new com.google.gson.j();
        if (countdownRuleBean.getFormatDesiredStates() != null) {
            DesiredStatesBean formatDesiredStates = countdownRuleBean.getFormatDesiredStates();
            jVar.r("device_on", f00.c.c(formatDesiredStates.isOn()));
            if (formatDesiredStates.isOn() && c11 != 1) {
                if (formatDesiredStates.isAuto()) {
                    jVar.p(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(formatDesiredStates.isAuto()));
                    jVar.r("auto_mode", formatDesiredStates.getAutoMode());
                } else {
                    jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(formatDesiredStates.getBrightness()));
                    if (c11 == 2) {
                        jVar.q("color_temperature", Integer.valueOf(formatDesiredStates.getColorTemp()));
                        jVar.q("hue", Integer.valueOf(formatDesiredStates.getHue()));
                        jVar.q("saturation", Integer.valueOf(formatDesiredStates.getSaturation()));
                    }
                }
            }
        } else {
            jVar.r("device_on", f00.c.c("on".equalsIgnoreCase(countdownRuleBean.getAction())));
        }
        f00.c.g("timer", "start_timer", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(delay)), new EventValuePair("state_info", jVar));
    }

    public static void X(String str) {
        f00.c.g("away_mode", "stop_away_mode_manually", str, new EventValuePair[0]);
    }

    public static void Y(String str) {
        f00.c.g("timer", "stop_timer", str, new EventValuePair[0]);
    }

    public static void Z(String str) {
        f00.c.g("energy_detail", "sync_price_config", str, new EventValuePair[0]);
    }

    public static String a(RuleTimeType ruleTimeType) {
        if (ruleTimeType == null) {
            return "none";
        }
        int i11 = a.f90946a[ruleTimeType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? "none" : "normal" : "sunrise" : "sunset";
    }

    public static void a0(String str) {
        f00.c.g("schedule", "view_schedule", str, new EventValuePair[0]);
    }

    public static String b(int i11) {
        StringBuilder sb2;
        String str;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i12);
        String string = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = "" + i13;
        }
        return string + SSLClient.COLON + str;
    }

    public static void b0(String str, boolean z11) {
        f00.c.g("detail", "on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static com.google.gson.e c(int i11) {
        com.google.gson.e eVar = new com.google.gson.e();
        for (int i12 = 0; i12 < 7; i12++) {
            if (((1 << i12) & i11) > 0) {
                eVar.p(Integer.valueOf(i12));
            }
        }
        return eVar;
    }

    public static void d(String str, ScheduleRuleBean scheduleRuleBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (scheduleRuleBean == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) {
            return;
        }
        char c11 = baseALIoTDeviceW0.isTapoPlug() ? (char) 1 : (baseALIoTDeviceW0.isTapoBulb() && so.a.f(str)) ? (char) 2 : (char) 3;
        boolean zIsEnable = scheduleRuleBean.isEnable();
        RuleTimeType startTimeType = scheduleRuleBean.getStartTimeType();
        int startTimeMin = scheduleRuleBean.getStartTimeMin();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r(PreviewAudio.AUDIO_ENABLE, f00.c.c(zIsEnable));
        jVar.r("start_time_type", a(startTimeType));
        jVar.q("start_time", Integer.valueOf(startTimeMin));
        if (scheduleRuleBean.getDesiredStates() != null) {
            DesiredStatesBean desiredStates = scheduleRuleBean.getDesiredStates();
            boolean zIsOn = desiredStates.isOn();
            jVar.r("device_on", f00.c.c(zIsOn));
            if (zIsOn && c11 != 1) {
                if (desiredStates.isAuto()) {
                    jVar.p(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(desiredStates.isAuto()));
                    jVar.r("auto_mode", desiredStates.getAutoMode());
                } else {
                    jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(desiredStates.getBrightness()));
                    if (c11 == 2) {
                        jVar.q("color_temperature", Integer.valueOf(desiredStates.getColorTemp()));
                        jVar.q("hue", Integer.valueOf(desiredStates.getHue()));
                        jVar.q("saturation", Integer.valueOf(desiredStates.getSaturation()));
                    }
                }
            }
        } else {
            jVar.r("device_on", f00.c.c(scheduleRuleBean.isActionOn()));
        }
        f00.c.g("schedule", "add_schedule", str, new EventValuePair("schedule_info", jVar));
    }

    public static void e(String str, boolean z11) {
        f00.c.g("detail", "bulb_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void f(String str, String str2) {
        f00.c.g("detail", "change_device_icon", str, new EventValuePair("device_icon", str2));
    }

    public static void g(String str, String str2) {
        f00.c.g("detail", "change_device_location", str, new EventValuePair("device_location", str2));
    }

    public static void h(String str, String str2) {
        f00.c.g("detail", "change_device_name", str, new EventValuePair("device_name", str2));
    }

    public static void i(String str, ScheduleRuleBean scheduleRuleBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (scheduleRuleBean == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) {
            return;
        }
        char c11 = baseALIoTDeviceW0.isTapoProtocolPlug() ? (char) 1 : (baseALIoTDeviceW0.isTapoBulb() && so.a.f(str)) ? (char) 2 : (char) 3;
        boolean zIsEnable = scheduleRuleBean.isEnable();
        RuleTimeType startTimeType = scheduleRuleBean.getStartTimeType();
        int startTimeMin = scheduleRuleBean.getStartTimeMin();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r(PreviewAudio.AUDIO_ENABLE, f00.c.c(zIsEnable));
        jVar.r("start_time_type", a(startTimeType));
        jVar.q("start_time", Integer.valueOf(startTimeMin));
        if (scheduleRuleBean.getDesiredStates() != null) {
            DesiredStatesBean desiredStates = scheduleRuleBean.getDesiredStates();
            boolean zIsOn = desiredStates.isOn();
            jVar.r("device_on", f00.c.c(zIsOn));
            if (zIsOn && c11 != 1) {
                if (desiredStates.isAuto()) {
                    jVar.p(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(desiredStates.isAuto()));
                    jVar.r("auto_mode", desiredStates.getAutoMode());
                } else {
                    jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(desiredStates.getBrightness()));
                    if (c11 == 2) {
                        jVar.q("color_temperature", Integer.valueOf(desiredStates.getColorTemp()));
                        jVar.q("hue", Integer.valueOf(desiredStates.getHue()));
                        jVar.q("saturation", Integer.valueOf(desiredStates.getSaturation()));
                    }
                }
            }
        } else {
            jVar.r("device_on", f00.c.c(scheduleRuleBean.isActionOn()));
        }
        f00.c.g("schedule", "change_schedule", str, new EventValuePair("schedule_info", jVar));
    }

    public static void j(String str) {
        f00.c.g("detail", "consumption_chart_past1y", str, new EventValuePair[0]);
    }

    public static void k(String str) {
        f00.c.g("detail", "consumption_chart_past30d", str, new EventValuePair[0]);
    }

    public static void l(String str) {
        f00.c.g("energy_detail", "power_chart_day", str, new EventValuePair[0]);
    }

    public static void m(String str) {
        f00.c.g("detail", "power_chart_past24h", str, new EventValuePair[0]);
    }

    public static void n(String str) {
        f00.c.g("detail", "power_chart_past7d", str, new EventValuePair[0]);
    }

    public static void o(String str) {
        f00.c.g("energy_detail", "power_chart_week", str, new EventValuePair[0]);
    }

    public static void p(String str) {
        f00.c.g("energy_detail", "usage_chart_day", str, new EventValuePair[0]);
    }

    public static void q(String str) {
        f00.c.g("energy_detail", "usage_chart_mon", str, new EventValuePair[0]);
    }

    public static void r(String str) {
        f00.c.g("energy_detail", "usage_chart_year", str, new EventValuePair[0]);
    }

    public static void s(String str, LightStateBean lightStateBean) {
        if (lightStateBean == null) {
            return;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(lightStateBean.getBrightness()));
        jVar.q("color_temperature", Integer.valueOf(lightStateBean.getColorTemp()));
        jVar.q("hue", Integer.valueOf(lightStateBean.getHue()));
        jVar.q("saturation", Integer.valueOf(lightStateBean.getSaturation()));
        f00.c.g("detail", "preset_click", str, new EventValuePair("state_info", jVar));
    }

    public static void t() {
        f00.c.i("device_icon", "device_icon_click", new EventValuePair[0]);
    }

    public static void u() {
        f00.c.i("device_info", "device_info_click", new EventValuePair[0]);
    }

    public static void v(String str, int i11) {
        f00.c.g("detail", "energy_usage_current_power_click", str, new EventValuePair("current_power", Integer.valueOf(i11)));
    }

    public static void w(String str, int i11) {
        f00.c.g("detail", "energy_usage_past30d_click", str, new EventValuePair("usage", Integer.valueOf(i11)));
    }

    public static void x(String str, int i11) {
        f00.c.g("detail", "energy_usage_today_click", str, new EventValuePair("usage", Integer.valueOf(i11)));
    }

    public static void y() {
        f00.c.i("away_mode", "enter_away_mode_page", new EventValuePair[0]);
    }

    public static void z() {
        f00.c.i("detail", "enter_detail", new EventValuePair[0]);
    }
}
