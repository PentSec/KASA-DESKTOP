package l00;

import f00.EventValuePair;

/* JADX INFO: compiled from: KasaMeAnalyticsUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static void a() {
        f00.c.i("me", "amazon_alexa_click", new EventValuePair[0]);
    }

    public static void b() {
        f00.c.i("me", "change_time_zone_success", new EventValuePair[0]);
    }

    public static void c(boolean z11) {
        f00.c.i("app_data", "crash_report_switch", new EventValuePair("status", f00.c.c(z11)));
    }

    public static void d() {
        f00.c.i("me", "feedback_send", new EventValuePair[0]);
    }

    public static void e() {
        f00.c.i("me", "google_assistant_click", new EventValuePair[0]);
    }

    public static void f() {
        f00.c.i("me", "enter_ifttt_service", new EventValuePair[0]);
    }

    public static void g(boolean z11) {
        f00.c.i("me", "market_communications_switch", new EventValuePair("status", f00.c.c(z11)));
    }

    public static void h(boolean z11) {
        f00.c.i("app_data", "privacy_switch", new EventValuePair("status", f00.c.c(z11)));
    }

    public static void i() {
        f00.c.i("me", "samsung_smartthings_click", new EventValuePair[0]);
    }
}
