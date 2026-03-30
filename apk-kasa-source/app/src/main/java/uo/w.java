package uo;

import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import f00.EventValuePair;

/* JADX INFO: compiled from: SmartFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {
    public static void a(String str) {
        f00.c.i(SummaryConfig.STRATEGE_SMART, "recommend_apply", new EventValuePair("recommend_name", str));
    }

    public static void b(String str) {
        f00.c.i(SummaryConfig.STRATEGE_SMART, "recommend_click", new EventValuePair("recommend_name", str));
    }

    public static void c() {
        f00.c.i(SummaryConfig.STRATEGE_SMART, "my_action_add_click", new EventValuePair[0]);
    }

    public static void d() {
        f00.c.i(SummaryConfig.STRATEGE_SMART, "my_action_save_click", new EventValuePair[0]);
    }

    public static void e() {
        f00.c.i(SummaryConfig.STRATEGE_SMART, "run_a_shortcut_click", new EventValuePair[0]);
    }

    public static void f(String str) {
        f00.c.g("smart_action", "smart_action_explore_apply_template", str, new EventValuePair[0]);
    }

    public static void g(String str) {
        f00.c.g("smart_action", "smart_action_explore", str, new EventValuePair[0]);
    }

    public static void h(String str, String str2) {
        f00.c.g("smart_action", "smart_action_explore_click_template", str, new EventValuePair("template_type", str2));
    }

    public static void i(String str) {
        f00.c.g("smart_action", "smart_action_explore_create_template", str, new EventValuePair[0]);
    }

    public static void j() {
        f00.c.i("smart_action", "smart_action_explore_save_template", new EventValuePair[0]);
    }
}
