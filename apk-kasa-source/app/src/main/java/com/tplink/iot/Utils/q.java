package com.tplink.iot.Utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: NextEventUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {
    private static String a(Context context, NextEvent nextEvent, DesiredStatesBean desiredStatesBean, String str) {
        int type = nextEvent.getType();
        String string = "";
        if (type == 1) {
            String strC = c(context, nextEvent.getStartTime(), str);
            if (desiredStatesBean.isFanSleepModeOn()) {
                return context.getString(R.string.thing_next_event_schedule_enter_sleep_mode, strC);
            }
            if (desiredStatesBean.getFanSpeedLevel() != 0) {
                return context.getString(R.string.thing_next_event_schedule_speed_level, Integer.valueOf(desiredStatesBean.getFanSpeedLevel()), strC);
            }
        } else if (type == 2) {
            String strG = com.tplink.libbaseui.base.utils.y.g(nextEvent.getEndTime());
            if (desiredStatesBean.isFanSleepModeOn()) {
                string = context.getString(R.string.thing_next_event_timer_enter_sleep_mode);
            } else if (desiredStatesBean.getFanSpeedLevel() != 0) {
                string = context.getString(R.string.thing_next_event_timer_speed_level, Integer.valueOf(desiredStatesBean.getFanSpeedLevel()));
            }
            return strG + SSLClient.WHITE_SPACE + string;
        }
        return "";
    }

    @DrawableRes
    public static int b(int i11) {
        return com.tplink.libbaseui.base.utils.m.a(i11);
    }

    private static String c(Context context, long j11, String str) {
        Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(str));
        long j12 = 1000 * j11;
        calendar.setTime(new Date(j12));
        int i11 = calendar.get(11);
        int i12 = calendar.get(12);
        String strF = j12 > h() ? f(context, j11) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(com.tplink.libbaseui.base.utils.z.a(context, (i11 * 60) + i12));
        if (!TextUtils.isEmpty(strF)) {
            strF = SSLClient.WHITE_SPACE + strF;
        }
        sb2.append(strF);
        sb2.append(com.tplink.libbaseui.base.utils.z.e(str));
        return sb2.toString();
    }

    public static int d(NextEvent nextEvent) {
        Map<String, Object> desiredStates;
        if (nextEvent == null) {
            return Integer.MAX_VALUE;
        }
        int type = nextEvent.getType();
        if ((type == 1 || type == 2) && (desiredStates = nextEvent.getDesiredStates()) != null) {
            DesiredStatesBean desiredStatesBean = (DesiredStatesBean) xc0.b.a(xc0.b.j(desiredStates), DesiredStatesBean.class);
            if (desiredStatesBean.isOn()) {
                if (desiredStatesBean.isAuto()) {
                    return 0;
                }
                Object obj = desiredStates.get("color_temp");
                Object obj2 = desiredStates.get("hue");
                if (obj != null || obj2 != null) {
                    if (desiredStatesBean.getColorTemp() == 0) {
                        return com.tplink.libbaseui.base.utils.b.a(desiredStatesBean.getHue(), desiredStatesBean.getSaturation());
                    }
                    return -2147483647;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static String e(Context context, NextEvent nextEvent, String str) {
        String string;
        if (context == null || nextEvent == null) {
            return "";
        }
        int type = nextEvent.getType();
        boolean z11 = type == 3 && ((long) nextEvent.getStartTime()) < System.currentTimeMillis() / 1000;
        if (type != 1 && type != 2) {
            if (type != 3) {
                return "";
            }
            String string2 = context.getResources().getString(z11 ? R.string.thing_next_event_away_mode_end_format : R.string.thing_next_event_away_mode_starts_format);
            Object[] objArr = new Object[1];
            objArr[0] = c(context, z11 ? nextEvent.getEndTime() : nextEvent.getStartTime(), str);
            return String.format(string2, objArr);
        }
        Map<String, Object> desiredStates = nextEvent.getDesiredStates();
        Object obj = desiredStates != null ? desiredStates.get("on") : null;
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        if (desiredStates != null) {
            DesiredStatesBean desiredStatesBean = (DesiredStatesBean) xc0.b.a(xc0.b.j(desiredStates), DesiredStatesBean.class);
            if (desiredStatesBean.isAuto() && desiredStatesBean.isOn()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(type == 1 ? c(context, nextEvent.getStartTime(), str) : com.tplink.libbaseui.base.utils.y.g(nextEvent.getEndTime()));
                sb2.append(SSLClient.WHITE_SPACE);
                sb2.append(com.tplink.libbaseui.base.utils.b.b(context, desiredStatesBean.getAutoMode()));
                return sb2.toString();
            }
        }
        if (type == 1) {
            string = String.format(context.getResources().getString(zBooleanValue ? R.string.thing_next_event_turn_on_format : R.string.thing_next_event_turn_off_format), c(context, nextEvent.getStartTime(), str));
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(com.tplink.libbaseui.base.utils.y.g(nextEvent.getEndTime()));
            sb3.append(SSLClient.WHITE_SPACE);
            sb3.append(context.getResources().getString(zBooleanValue ? R.string.turn_device_on : R.string.turn_device_off));
            string = sb3.toString();
        }
        if (desiredStates != null && zBooleanValue) {
            Object obj2 = desiredStates.get(DefaultStatesBean.KEY_BRIGHTNESS);
            Object obj3 = desiredStates.get("color_temp");
            Object obj4 = desiredStates.get("fan_speed_level");
            Object obj5 = desiredStates.get("fan_sleep_mode_on");
            LightingEffectData lightingEffectDataResolveObject = LightingEffectData.resolveObject(desiredStates.get("lighting_effect"));
            if (lightingEffectDataResolveObject != null && lightingEffectDataResolveObject.brightness != null) {
                string = string + SSLClient.WHITE_SPACE + lightingEffectDataResolveObject.brightness + "%";
            } else if (obj2 != null) {
                string = string + SSLClient.WHITE_SPACE + obj2 + "%" + (obj3 != null ? com.tplink.libbaseui.base.utils.b.e(((DesiredStatesBean) xc0.b.a(xc0.b.j(desiredStates), DesiredStatesBean.class)).getColorTemp()) : "");
            } else if ((obj4 != null && ((Number) obj4).intValue() > 0) || (obj5 != null && ((Boolean) obj5).booleanValue())) {
                string = a(context, nextEvent, (DesiredStatesBean) xc0.b.a(xc0.b.j(desiredStates), DesiredStatesBean.class), str);
            }
        } else if (desiredStates != null && desiredStates.containsKey("frost_protection_on")) {
            return g(context, nextEvent, (DesiredStatesBean) xc0.b.a(xc0.b.j(desiredStates), DesiredStatesBean.class), str);
        }
        return string;
    }

    private static String f(Context context, long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j11 * 1000));
        return com.tplink.iot.Utils.iot.q.p(context, calendar.get(7));
    }

    private static String g(Context context, NextEvent nextEvent, DesiredStatesBean desiredStatesBean, String str) {
        int type = nextEvent.getType();
        if (type == 1) {
            String strC = c(context, nextEvent.getStartTime(), str);
            return !desiredStatesBean.isFrostProtectionOn() ? context.getString(R.string.trv_schedule_set_temperature_to_from_time, tr.a.e(desiredStatesBean.getTargetTemp(), desiredStatesBean.getTempUnit()), strC) : context.getString(R.string.thing_next_event_turn_off_format, strC);
        }
        if (type != 2) {
            return "";
        }
        return com.tplink.libbaseui.base.utils.y.g(nextEvent.getEndTime()) + SSLClient.WHITE_SPACE + (!desiredStatesBean.isFrostProtectionOn() ? context.getString(R.string.smart_action_set_temperature_to_temp, tr.a.e(desiredStatesBean.getTargetTemp(), desiredStatesBean.getTempUnit())) : context.getString(R.string.smart_action_device_turn_off));
    }

    private static long h() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 23, 59, 59);
        return calendar.getTimeInMillis();
    }

    public static boolean i(@Nullable NextEvent nextEvent) {
        return (nextEvent == null || nextEvent.getDesiredStates() == null || nextEvent.getDesiredStates().get("lighting_effect") == null) ? false : true;
    }

    public static boolean j(int i11) {
        return com.tplink.libbaseui.base.utils.m.b(i11);
    }

    public static boolean k(ThingNextEvent thingNextEvent, String str) {
        long jN;
        if (thingNextEvent == null || thingNextEvent.getNextEvent() == null || !j(thingNextEvent.getNextEvent().getType())) {
            return false;
        }
        NextEvent nextEvent = thingNextEvent.getNextEvent();
        if (nextEvent.getType() == 3) {
            jN = com.tplink.libbaseui.base.utils.y.n(nextEvent.getEndTime() != 0 ? nextEvent.getEndTime() : nextEvent.getStartTime(), str);
        } else {
            jN = com.tplink.libbaseui.base.utils.y.n(nextEvent.getStartTime(), str);
        }
        return jN > System.currentTimeMillis();
    }
}
