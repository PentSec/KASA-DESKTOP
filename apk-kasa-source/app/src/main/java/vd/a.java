package vd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import java.util.Date;
import java.util.TimeZone;
import u7.p;
import yc0.c;

/* JADX INFO: compiled from: SensorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String a(@Nullable Context context, @Nullable String str) {
        return (context == null || str == null) ? "" : "motion".equals(str) ? context.getString(p.home_log_triggered_title) : "open".equals(str) ? context.getString(p.event_log_opened) : "close".equals(str) ? context.getString(p.closed) : "singleClick".equals(str) ? context.getString(p.smart_trigger_single_tap) : "doubleClick".equals(str) ? context.getString(p.smart_trigger_double_tap) : "keepOpen".equals(str) ? context.getString(p.home_trigger_log_keep_open_title, 1) : "waterLeak".equals(str) ? context.getString(p.water_leak) : "waterDry".equals(str) ? context.getString(p.water_leak_solved) : "lowBattery".equals(str) ? context.getString(p.switch_low_battery) : context.getString(p.home_log_triggered_title);
    }

    public static String b(@Nullable Context context, @Nullable BaseALIoTDevice baseALIoTDevice, @Nullable Long l11) {
        if (baseALIoTDevice == null || l11 == null || context == null) {
            return "";
        }
        TimeZone timeZoneD = z.d(baseALIoTDevice.getDeviceRegion());
        Date date = new Date(l11.longValue() * 1000);
        return e00.a.q(date, a0.l(date, new Date(), timeZoneD) ? y.u(context) ? "H:mm" : "h:mm a" : y.u(context) ? "MM/dd H:mm" : "MM/dd h:mm a", timeZoneD);
    }

    public static String c(@Nullable Context context, @Nullable BaseALIoTDevice baseALIoTDevice, Long l11) {
        if (baseALIoTDevice == null || l11 == null || l11.longValue() == 0 || context == null) {
            return "";
        }
        TimeZone timeZoneD = z.d(baseALIoTDevice.getDeviceRegion());
        Date date = new Date(l11.longValue() * 1000);
        return e00.a.q(date, a0.l(date, new Date(), timeZoneD) ? y.u(context) ? "H:mm" : "h:mm a" : y.u(context) ? "MM/dd H:mm" : "MM/dd h:mm a", timeZoneD);
    }

    public static String d(@Nullable Context context, double d11) {
        return d11 < 0.0d ? context.getString(p.smart_trigger_rotate_anticlockwise) : context.getString(p.smart_trigger_rotate_clockwise);
    }

    public static boolean e(@NonNull TriggerLog triggerLog) {
        return "rotation".equals(triggerLog.getEvent());
    }

    public static boolean f(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return h(baseALIoTDevice.getDeviceModel());
    }

    public static boolean g(@Nullable BaseALIoTDevice baseALIoTDevice, EnumWaterLeakStatus enumWaterLeakStatus) {
        if (f(baseALIoTDevice)) {
            return TextUtils.equals(enumWaterLeakStatus.getValue(), ((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getWaterLeakStatus());
        }
        return false;
    }

    public static boolean h(@Nullable String str) {
        return c.B(str);
    }

    public static double i(@NonNull TriggerLog triggerLog) {
        try {
            return Double.parseDouble(String.valueOf(triggerLog.getParams() != null ? triggerLog.getParams().get("rotate_deg") : null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0.0d;
        }
    }
}
