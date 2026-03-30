package zo;

import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.libbaseui.base.core.m;
import f00.EventValuePair;
import f00.c;

/* JADX INFO: compiled from: KasaSmartFirebaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static boolean a() {
        return m.i();
    }

    public static void b() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "add_menu_scene_selected", new EventValuePair[0]);
        }
    }

    public static void c() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "add_menu_smart_action_selected", new EventValuePair[0]);
        }
    }

    public static void d() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "add_button_click", new EventValuePair[0]);
        }
    }

    public static void e() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "edit_scene_saved", new EventValuePair[0]);
        }
    }

    public static void f() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "edit_smart_action_saved", new EventValuePair[0]);
        }
    }

    public static void g() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "enter_smart_page", new EventValuePair[0]);
        }
    }

    public static void h() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_actions_tab_click", new EventValuePair[0]);
        }
    }

    public static void i(String str) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_scenes_apply", new EventValuePair("recommend_name", str));
        }
    }

    public static void j(String str) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_scenes_click", new EventValuePair("recommend_name", str));
        }
    }

    public static void k(String str) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_scenes_edit", new EventValuePair("recommend_name", str));
        }
    }

    public static void l(String str) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_smart_actions_click", new EventValuePair("recommend_name", str));
        }
    }

    public static void m(String str) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "featured_smart_actions_done", new EventValuePair("recommend_name", str));
        }
    }

    public static void n() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "reorder_scenes_enter", new EventValuePair[0]);
        }
    }

    public static void o() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "reorder_scenes_finished", new EventValuePair[0]);
        }
    }

    public static void p() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "run_scene", new EventValuePair[0]);
        }
    }

    public static void q() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "scene_deleted", new EventValuePair[0]);
        }
    }

    public static void r() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "scene_empty_add_click", new EventValuePair[0]);
        }
    }

    public static void s() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "scene_tab_click", new EventValuePair[0]);
        }
    }

    public static void t() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "smart_action_deleted", new EventValuePair[0]);
        }
    }

    public static void u() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "smart_action_empty_add_click", new EventValuePair[0]);
        }
    }

    public static void v() {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "smart_action_tab_click", new EventValuePair[0]);
        }
    }

    public static void w(boolean z11) {
        if (a()) {
            c.i(SummaryConfig.STRATEGE_SMART, "smart_action_toggled", new EventValuePair("switch_status", z11 ? "on" : "off"));
        }
    }
}
