package uo;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import f00.EventValuePair;
import java.util.List;

/* JADX INFO: compiled from: MeFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {
    public static void A() {
        f00.c.i("me", "samsung_smartthings_click", new EventValuePair[0]);
    }

    public static void B() {
        f00.c.i("me", "voice_control_click", new EventValuePair[0]);
    }

    public static void C() {
        f00.c.i("me", "widget_click", new EventValuePair[0]);
    }

    public static void a() {
        f00.c.i("me", "about_click", new EventValuePair[0]);
    }

    public static void b() {
        f00.c.i("me", "yandex_alice_click", new EventValuePair[0]);
    }

    public static void c() {
        f00.c.i("me", "amazon_alexa_click", new EventValuePair[0]);
    }

    public static void d() {
        f00.c.i("me", "camera_memory_click", new EventValuePair[0]);
    }

    public static void e() {
        f00.c.i("me", "filter_click", new EventValuePair[0]);
    }

    public static void f() {
        f00.c.i("camera_preference", "camera_preference_click", new EventValuePair[0]);
    }

    public static void g(boolean z11) {
        f00.c.i("camera_preference", "camera_preference_live_tag_click", new EventValuePair("status", f00.c.c(z11)));
    }

    public static void h(boolean z11) {
        f00.c.i("camera_preference", "camera_preference_speed_tag_click", new EventValuePair("status", f00.c.c(z11)));
    }

    public static void i() {
        f00.c.i("me", "enter_clova_service", new EventValuePair[0]);
    }

    public static void j(zy.n<Void> nVar) {
        if (nVar == null) {
            return;
        }
        f00.c.i(FirebaseAnalytics.Event.SHARE, "share_click_fail", new EventValuePair("error_code", Integer.valueOf(nVar.b())));
    }

    public static void k(List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.google.gson.e eVar = new com.google.gson.e();
        for (int i11 = 0; i11 < list.size(); i11++) {
            BaseALIoTDevice baseALIoTDevice = list.get(i11);
            String deviceType = baseALIoTDevice.getDeviceType();
            String deviceModel = baseALIoTDevice.getDeviceModel();
            String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
            com.google.gson.j jVar = new com.google.gson.j();
            jVar.r("type", deviceType);
            jVar.r("model", deviceModel);
            jVar.r("device_id", deviceIdMD5);
            eVar.o(jVar);
        }
        f00.c.i(FirebaseAnalytics.Event.SHARE, "share_click_success", new EventValuePair("device_list", eVar));
    }

    public static void l() {
        f00.c.i("me", "discover_kasa_click", new EventValuePair[0]);
    }

    public static void m() {
        f00.c.i("me", "google_assistant_click", new EventValuePair[0]);
    }

    public static void n() {
        f00.c.i("me", "help_click", new EventValuePair[0]);
    }

    public static void o() {
        f00.c.i("me", "enter_ifttt_service", new EventValuePair[0]);
    }

    public static void p() {
        f00.c.i("me", "kasacare_click", new EventValuePair[0]);
    }

    public static void q() {
        f00.c.i("me", "mail_ru_click", new EventValuePair[0]);
    }

    public static void r() {
        f00.c.i("me", "me_click", new EventValuePair[0]);
    }

    public static void s() {
        f00.c.i("me", "notifications_click", new EventValuePair[0]);
    }

    public static void t(boolean z11, String str) {
        f00.c.i("me", "notification_switch", new EventValuePair("on", Boolean.valueOf(z11)), new EventValuePair("type", str));
    }

    public static void u() {
        f00.c.i(FirebaseAnalytics.Event.SHARE, "remove_accept_share", new EventValuePair[0]);
    }

    public static void v() {
        f00.c.i("me", "settings_click", new EventValuePair[0]);
    }

    public static void w() {
        f00.c.i("me", "share_blacklist_add", new EventValuePair[0]);
    }

    public static void x() {
        f00.c.i("me", "device_share_blacklist_click", new EventValuePair[0]);
    }

    public static void y() {
        f00.c.i(FirebaseAnalytics.Event.SHARE, "remove_all_share", new EventValuePair[0]);
    }

    public static void z() {
        f00.c.i(FirebaseAnalytics.Event.SHARE, "remove_single_share", new EventValuePair[0]);
    }
}
