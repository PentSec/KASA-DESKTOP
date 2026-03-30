package uo;

import f00.EventValuePair;

/* JADX INFO: compiled from: CameraDetectionFirebaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static void a(String str, boolean z11, boolean z12) {
        g("change_alert", str, z11, z12);
    }

    public static void b(String str, int i11, boolean z11) {
        f00.c.e("camera_detection", "change_area_intrusion_region", str, new EventValuePair("number", Integer.valueOf(i11)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void c(String str, boolean z11, boolean z12) {
        g("area_intrusion_switch", str, z11, z12);
    }

    public static void d(String str, Object obj, boolean z11) {
        Object jVar;
        try {
            jVar = xc0.b.j(obj);
        } catch (Exception unused) {
            jVar = new com.google.gson.j();
        }
        f00.c.e("camera_detection", "change_area_intrusion_schedule", str, new EventValuePair("area_intrusion_schedule_config", jVar), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void e(String str, Object obj, boolean z11) {
        Object jVar;
        try {
            jVar = xc0.b.j(obj);
        } catch (Exception unused) {
            jVar = new com.google.gson.j();
        }
        f00.c.e("camera_detection", "change_line_crossing_region", str, new EventValuePair("change_line_crossing_schedule", jVar), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void f(String str, boolean z11, boolean z12) {
        f00.c.e("camera_detection", "change_notification", str, new EventValuePair("status", f00.c.c(z11)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z12)));
    }

    private static void g(String str, String str2, boolean z11, boolean z12) {
        f00.c.e("camera_detection", str, str2, new EventValuePair("status", f00.c.c(z11)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z12)));
    }

    public static void h(String str, int i11, boolean z11) {
        f00.c.e("camera_detection", "change_line_crossing_region", str, new EventValuePair("number", Integer.valueOf(i11)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void i(String str, boolean z11, boolean z12) {
        g("line_crossing_switch", str, z11, z12);
    }

    public static void j(String str, int i11, boolean z11) {
        f00.c.e("camera_detection", "change_activity_zone_succeed", str, new EventValuePair("number", Integer.valueOf(i11)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void k(String str, String str2, boolean z11) {
        f00.c.e("camera_detection", "change_motion_sensitivity", str, new EventValuePair("sensitivity", str2), new EventValuePair("is_home_away_mode", Boolean.valueOf(z11)));
    }

    public static void l(String str, boolean z11, boolean z12) {
        g("change_motion_detection", str, z11, z12);
    }

    public static void m(String str, boolean z11, boolean z12) {
        g("msg_notification_switch", str, z11, z12);
    }

    public static void n(String str, boolean z11, boolean z12) {
        g("msg_rich_notification_switch", str, z11, z12);
    }

    public static void o(String str, boolean z11, int i11, int i12, int i13, boolean z12) {
        f00.c.e("camera_detection", "msg_notification_schedule", str, new EventValuePair("start_time", i.b(i11)), new EventValuePair("end_time", i.b(i12)), new EventValuePair("is_home_away_mode", Boolean.valueOf(z12)), new EventValuePair("repeat_day", i.c(i13)));
    }

    public static void p(String str, boolean z11, boolean z12) {
        g("tampering_switch", str, z11, z12);
    }
}
