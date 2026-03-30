package uo;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapocameraapi.repo.RecordPlanRepository;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import f00.EventValuePair;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CameraSettingsFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    public static void A(String str, boolean z11) {
        o("record_audio_switch", str, z11);
    }

    public static void B(String... strArr) {
        com.google.gson.e eVar = new com.google.gson.e();
        for (String str : strArr) {
            eVar.o(f00.b.c(str));
        }
        f00.c.i("camera_settings", "remove_camera_complete", new EventValuePair("device_list", eVar));
    }

    public static void C(String... strArr) {
        com.google.gson.e eVar = new com.google.gson.e();
        for (String str : strArr) {
            eVar.o(f00.b.c(str));
        }
        f00.c.i("camera_settings", "remove_camera", new EventValuePair("device_list", eVar));
    }

    public static void D(String str, boolean z11) {
        o("change_upnp", str, z11);
    }

    public static void a(String str, boolean z11, String str2) {
        f00.c.e("camera_settings", "change_auto_reboot", str, new EventValuePair("is_on", Boolean.valueOf(z11)), new EventValuePair("auto_reboot_time", str2));
    }

    public static void b(String str, String str2) {
        f00.c.e("camera_settings", "change_power_save_mode", str, new EventValuePair("battery_power_save_mode", str2));
    }

    public static void c(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("enable_auto_privacy_mode", z11 ? "on" : "off");
        f00.c.e("camera_settings", "change_auto_privacy_mode_status", str, eventValuePairArr);
    }

    public static void d(String str, int i11, int i12, int i13) {
        f00.c.e("camera_settings", "change_clips_settings", str, new EventValuePair("retrigger_time", Integer.valueOf(i11)), new EventValuePair("record_buffer", Integer.valueOf(i12)), new EventValuePair("maxmium_clips_length", Integer.valueOf(i13)));
    }

    public static void e(String str, String str2) {
        f00.c.e("camera_settings", "change_device_location", str, new EventValuePair(FirebaseAnalytics.Param.LOCATION, str2));
    }

    public static void f(String str) {
        f00.c.e("camera_settings", "change_device_name", str, new EventValuePair[0]);
    }

    public static void g(String str) {
        f00.c.e("camera_settings", "change_device_timezone", str, new EventValuePair[0]);
    }

    public static void h(String str, boolean z11) {
        o("change_LED", str, z11);
    }

    public static void i(String str, boolean z11) {
        o("change_local_recording", str, z11);
    }

    public static void j(String str, String str2, String str3) {
        f00.c.e("camera_settings", "change_night_vision_setting", str, new EventValuePair("night_vision_mode", str2), new EventValuePair("night_vision_distance", str3));
    }

    public static void k(String str, boolean z11) {
        o("change_rotation", str, z11);
    }

    @SuppressLint({"DefaultLocale"})
    public static void l(String str, Map<DayOfWeek, List<Schedule>> map) {
        com.google.gson.j jVar = new com.google.gson.j();
        com.google.gson.j jVar2 = new com.google.gson.j();
        jVar2.p("isEnabled", Boolean.valueOf(TextUtils.equals("on", RecordPlanRepository.G(map).getEnabled())));
        jVar2.q("maxPlansPerDay", 10);
        for (Map.Entry<DayOfWeek, List<Schedule>> entry : map.entrySet()) {
            if (entry.getValue().size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                for (Schedule schedule : entry.getValue()) {
                    sb2.append("(");
                    sb2.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(schedule.getStartHour())));
                    sb2.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(schedule.getStartMinute())));
                    sb2.append("-");
                    sb2.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(schedule.getEndHour())));
                    sb2.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(schedule.getEndMinute())));
                    sb2.append("-");
                    sb2.append(schedule.getType() == 2 ? "detection" : "continuous");
                    sb2.append(")");
                }
                jVar2.r(String.valueOf(entry.getKey().ordinal() + 1), sb2.toString());
            }
        }
        jVar.o("schedule_config", jVar2);
        f00.c.e("camera_settings", "change_record_schedule", str, new EventValuePair("schedule_config", jVar2));
    }

    public static void m(String str, int i11) {
        f00.c.e("camera_settings", "change_white_lamp_brightness", str, new EventValuePair("white_lamp_brightness", Integer.valueOf(i11)));
    }

    public static void n(String str) {
        f00.c.e("camera_settings", "click_connected_hub", str, new EventValuePair[0]);
    }

    private static void o(String str, String str2, boolean z11) {
        f00.c.e("camera_settings", str, str2, new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void p(String str, String str2, boolean z11, int i11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = new EventValuePair("status", z11 ? "on" : "off");
        eventValuePairArr[1] = new EventValuePair("sensitivity", Integer.valueOf(i11));
        f00.c.e("tapocare", str2, str, eventValuePairArr);
    }

    public static void q(String str, boolean z11) {
        o("diagnostics_switch", str, z11);
    }

    public static void r(String str, boolean z11) {
        o("distortion_correction_switch", str, z11);
    }

    public static void s(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("enable_battery_status_show_on_live_view", z11 ? "on" : "off");
        f00.c.e("camera_settings", "show_battery_on_live_view", str, eventValuePairArr);
    }

    public static void t(String str) {
        f00.c.e("firmware_update", "firmware_update_click", str, new EventValuePair[0]);
    }

    public static void u(String... strArr) {
        com.google.gson.e eVar = new com.google.gson.e();
        for (String str : strArr) {
            eVar.o(f00.b.c(str));
        }
        f00.c.i("firmware_update", "firmware_update_complete", new EventValuePair("success_upgrade_device_list", eVar));
    }

    public static void v(String str, boolean z11) {
        f00.c.e("camera_settings", "osd_log_click", str, new EventValuePair("isOn", Boolean.valueOf(z11)));
    }

    public static void w(String str, boolean z11) {
        f00.c.e("camera_settings", "osd_text_click", str, new EventValuePair("isOn", Boolean.valueOf(z11)));
    }

    public static void x(String str, boolean z11) {
        f00.c.e("camera_settings", "osd_timestamp_click", str, new EventValuePair("isOn", Boolean.valueOf(z11)));
    }

    public static void y(String str) {
        f00.c.e("camera_settings", "pt_correction_click", str, new EventValuePair[0]);
    }

    public static void z(String str, boolean z11, int i11, boolean z12, String str2) {
        EventValuePair[] eventValuePairArr = new EventValuePair[4];
        eventValuePairArr[0] = new EventValuePair("patrol_mode_status", z11 ? "on" : "off");
        eventValuePairArr[1] = new EventValuePair(NotificationEventType.EVENT_TYPE_PATROL_POINT, Integer.valueOf(i11));
        eventValuePairArr[2] = new EventValuePair("patrol_schedule_status", z12 ? "on" : "off");
        eventValuePairArr[3] = new EventValuePair("schedule_plan", str2);
        f00.c.e("camera_settings", "change_patrol_mode_status", str, eventValuePairArr);
    }
}
