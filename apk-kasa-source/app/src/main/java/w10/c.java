package w10;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: compiled from: SPV2.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static long A() {
        return r10.d.H0().e("SP_LINKIE_ON_REQ_LATEST_TIME" + k(), 0L);
    }

    public static void A0(int i11) {
        r10.d.H0().i("sp_enable_location_frequency_" + k(), i11);
    }

    public static String B(String str) {
        return r10.d.H0().f("sp_matter_setup_code_" + str, "");
    }

    public static void B0(int i11) {
        r10.d.H0().i("sp_enhance_location_priority_" + k(), i11);
    }

    public static String C(String str) {
        return r10.d.H0().f("sp_matter_setup_payload_" + str, "");
    }

    public static void C0(boolean z11) {
        r10.d.H0().h("sp_enhance_location_status_" + k(), z11);
    }

    public static boolean D() {
        return r10.d.H0().c("sp_need_show_data_migration_dialog_" + k(), true);
    }

    public static void D0(String str, boolean z11) {
        r10.d.H0().h("sp_event_log_filter_enabled" + k() + str, z11);
    }

    public static long E() {
        return r10.d.H0().e("sp_preview_banner_close_time_" + k(), 0L);
    }

    public static void E0() {
        r10.d.H0().h("sp_first_edit_away_mode" + k(), false);
    }

    public static Boolean F() {
        return Boolean.valueOf(r10.d.H0().c("sp_schedule_preview_btn_bubble_shown" + k(), false));
    }

    public static void F0() {
        r10.d.H0().h("sp_first_edit_home_mode" + k(), false);
    }

    private static int G(String str) {
        return r10.d.H0().d("sp_sleep_mode_operation_dialog_shown_" + str, 0);
    }

    public static void G0(long j11) {
        r10.d.H0().j("sp_first_enter_ke110_detail_time" + k(), j11);
    }

    public static boolean H() {
        return r10.d.H0().c("SP_LINK_TAPO_WITH_KASA_GUIDE" + k(), true);
    }

    public static void H0() {
        r10.d.H0().h("sp_has_click_geofencing_", true);
    }

    public static boolean I(String str) {
        r10.d dVarH0 = r10.d.H0();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sp_sleep_mode_operation_dialog_shown_");
        sb2.append(str);
        return dVarH0.d(sb2.toString(), 0) >= 3;
    }

    public static void I0() {
        r10.d.H0().h("sp_voice_control_guide_key_kasa_" + k(), true);
    }

    public static boolean J() {
        return r10.d.H0().c("sp_subscribe_msg_device_share_" + k(), true);
    }

    public static void J0() {
        r10.d.H0().h("sp_voice_control_guide_key_" + k(), true);
    }

    public static boolean K() {
        return r10.d.H0().c("sp_subscribe_msg_firmware_" + k(), true);
    }

    public static void K0() {
        r10.d.H0().h("sp_subscribe_msg_init_flag_" + k(), true);
    }

    public static boolean L() {
        return r10.d.H0().c("sp_subscribe_msg_iac_market_promotion_" + k(), true);
    }

    public static void L0() {
        r10.d.H0().h("key_region_different_utc_" + k(), true);
    }

    public static boolean M() {
        return r10.d.H0().c("sp_subscribe_msg_init_flag_" + k(), false);
    }

    public static void M0(Set<String> set) {
        r10.d.H0().m("sp_home_mode_can_show_device" + k(), set);
    }

    public static boolean N() {
        return r10.d.H0().c("sp_subscribe_msg_new_device_found_" + k(), true);
    }

    public static void N0(String str, String str2) {
        r10.d.H0().k("sp_homekit_setup_code_" + str, str2);
    }

    public static boolean O() {
        return r10.d.H0().c("sp_subscribe_msg_sdcard_" + k(), true);
    }

    public static void O0(String str, String str2) {
        r10.d.H0().k("sp_homekit_setup_payload_" + str, str2);
    }

    public static String P() {
        return r10.d.H0().f("sp_weekly_report_timezone" + k(), "");
    }

    public static void P0(boolean z11) {
        r10.d.H0().h("sp_is_acl_auth_first_time" + k(), z11);
    }

    public static boolean Q() {
        return r10.d.H0().c("sp_has_click_geofencing_", false);
    }

    public static void Q0(boolean z11) {
        r10.d.H0().h("debug_sp_is_canary_user_enabled" + k(), z11);
    }

    public static boolean R() {
        return r10.d.H0().c("sp_empty_smart_tips" + k(), false);
    }

    public static void R0(boolean z11) {
        r10.d.H0().h("sp_is_geofencing_canary_user_" + k(), z11);
    }

    public static boolean S() {
        return r10.d.H0().c("sp_is_acl_auth_first_time" + k(), true);
    }

    public static void S0(int i11) {
        r10.d.H0().i("sp_kasa_data_migration_status_" + k(), i11);
    }

    public static boolean T() {
        return r10.d.H0().c("sp_after_click_boost_guide_shown" + k(), false);
    }

    public static void T0(long j11) {
        r10.d.H0().j("sp_last_time_get_geofencing_canary_user_status_" + k(), j11);
    }

    public static boolean U() {
        return r10.d.H0().c("sp_check_google_service" + k(), false);
    }

    public static void U0(long j11) {
        r10.d.H0().j("SP_LINKIE_ON_REQ_LATEST_TIME" + k(), j11);
    }

    public static boolean V(String str, String str2) {
        return r10.d.H0().c("sp_daily_summary_clips_not_enough" + k() + str + str2, false);
    }

    public static void V0(Integer num) {
        r10.d.H0().i("sp_linkie_on_status_enabled" + k(), num.intValue());
    }

    public static boolean W(String str, String str2) {
        return r10.d.H0().c("sp_daily_summary_red_point_record" + k() + str + str2, false);
    }

    public static void W0(String str, String str2) {
        r10.d.H0().k("sp_matter_setup_code_" + str, str2);
    }

    public static boolean X() {
        return r10.d.H0().c("sp_daily_summary_first_work" + k(), true);
    }

    public static void X0(String str, String str2) {
        r10.d.H0().k("sp_matter_setup_payload_" + str, str2);
    }

    public static boolean Y() {
        return r10.d.H0().c("debug_sp_is_canary_user_enabled" + k(), false);
    }

    public static void Y0(boolean z11) {
        r10.d.H0().h("sp_need_show_data_migration_dialog_" + k(), z11);
    }

    public static boolean Z() {
        return r10.d.H0().c("sp_double_click_enabled_remind_dialog_shown" + k(), false);
    }

    public static void Z0(long j11) {
        r10.d.H0().j("sp_preview_banner_close_time_" + k(), j11);
    }

    public static boolean a() {
        return r10.d.H0().c("SP_ACCOUNT_HAS_SHOWN_RISK_DETECTED_ALERT" + k(), false);
    }

    public static boolean a0(String str) {
        return r10.d.H0().c("sp_event_log_filter_enabled" + k() + str, false);
    }

    public static void a1(boolean z11) {
        r10.d.H0().h("sp_first_click_preview_mode_" + k(), z11);
    }

    public static boolean b() {
        return r10.d.H0().c("sp_subscribe_msg_all_devices_" + k(), true);
    }

    public static boolean b0() {
        return r10.d.H0().c("sp_first_click_preview_mode_" + k(), true);
    }

    public static void b1(boolean z11) {
        r10.d.H0().h("SP_LINK_TAPO_WITH_KASA_GUIDE" + k(), z11);
    }

    public static Set<String> c() {
        return r10.d.H0().g("sp_away_mode_can_show_device" + k());
    }

    public static boolean c0() {
        return r10.d.H0().c("sp_first_edit_away_mode" + k(), true);
    }

    public static void c1(String str) {
        int iG = G(str);
        r10.d.H0().i("sp_sleep_mode_operation_dialog_shown_" + str, iG + 1);
    }

    public static boolean d() {
        return r10.d.H0().a("sp_first_enter_ke110_detail_time" + k());
    }

    public static boolean d0() {
        return r10.d.H0().c("sp_first_edit_home_mode" + k(), true);
    }

    public static void d1(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_device_share_" + k(), z11);
    }

    public static String e() {
        return "key_has_connected_ap_list" + u10.a.g().e().getCloudUserName();
    }

    public static boolean e0() {
        return r10.d.H0().c("sp_is_geofencing_canary_user_" + k(), false);
    }

    public static void e1(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_firmware_" + k(), z11);
    }

    public static boolean f(@Nullable String str) {
        return r10.d.H0().c("SP_CAMERA_HUB_HAS_SHOWN_FORMAT_SDCARD_FOR_OTHER_DATA_DIALOG" + k() + str, false);
    }

    public static boolean f0() {
        return r10.d.H0().c("sp_voice_control_guide_key_kasa_" + k(), false);
    }

    public static void f1(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_iac_market_promotion_" + k(), z11);
    }

    public static boolean g(String str) {
        return r10.d.H0().c("sp_showed_conflict_flag_" + ac0.a.h(k() + str), true);
    }

    public static boolean g0() {
        return r10.d.H0().c("sp_voice_control_guide_key_" + k(), false);
    }

    public static void g1(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_new_device_found_" + k(), z11);
    }

    public static int h() {
        return 2;
    }

    public static int h0() {
        return r10.d.H0().d("sp_linkie_on_status_enabled" + k(), -1);
    }

    public static void h1(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_sdcard_" + k(), z11);
    }

    public static String i() {
        return r10.d.H0().f("sp_canary_user_last_app_event_" + k(), "");
    }

    public static void i0() {
        r10.d.H0().h("sp_after_click_boost_guide_shown" + k(), true);
    }

    public static void i1(@NonNull String str) {
        r10.d.H0().k("sp_weekly_report_timezone" + k(), str);
    }

    public static String j() {
        return r10.d.H0().f("sp_canary_user_last_cloud_event_" + k(), "");
    }

    public static void j0() {
        r10.d.H0().h("sp_schedule_preview_btn_bubble_shown" + k(), true);
    }

    public static String k() {
        String cloudUserName = u10.a.g().e().getCloudUserName();
        return !TextUtils.isEmpty(cloudUserName) ? ac0.a.h(cloudUserName) : "";
    }

    public static void k0() {
        r10.d.H0().h("sp_daily_summary_first_work" + k(), false);
    }

    public static long l() {
        return r10.d.H0().e("sp_detail_banner_close_time_" + k(), 0L);
    }

    public static void l0() {
        r10.d.H0().h("SP_ACCOUNT_HAS_SHOWN_RISK_DETECTED_ALERT" + k(), true);
    }

    public static long m() {
        return r10.d.H0().e("sp_detail_banner_close_time_" + k(), 0L);
    }

    public static void m0(boolean z11) {
        r10.d.H0().h("sp_subscribe_msg_all_devices_" + k(), z11);
    }

    public static long n() {
        return r10.d.H0().e("sp_downgrade_timestamp_" + k(), 0L);
    }

    public static void n0(Set<String> set) {
        r10.d.H0().m("sp_away_mode_can_show_device" + k(), set);
    }

    public static int o() {
        return r10.d.H0().d("sp_downgrade_handel_show_times_" + k(), 0);
    }

    public static void o0(@Nullable String str, boolean z11) {
        r10.d.H0().h("SP_CAMERA_HUB_HAS_SHOWN_FORMAT_SDCARD_FOR_OTHER_DATA_DIALOG" + k() + str, z11);
    }

    public static int p() {
        return r10.d.H0().d("sp_enable_location_frequency_" + k(), 0);
    }

    public static void p0(String str, boolean z11) {
        r10.d dVarH0 = r10.d.H0();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sp_showed_conflict_flag_");
        sb2.append(ac0.a.h(k() + str));
        dVarH0.h(sb2.toString(), z11);
    }

    public static int q() {
        return r10.d.H0().d("sp_enhance_location_priority_" + k(), 0);
    }

    public static void q0(int i11) {
        r10.d.H0().i("sp_canary_user_data_migration_status_" + k(), i11);
    }

    public static Boolean r() {
        return Boolean.valueOf(r10.d.H0().c("sp_enhance_location_status_" + k(), false));
    }

    public static void r0() {
        r10.d.H0().h("sp_check_google_service" + k(), true);
    }

    public static long s() {
        return r10.d.H0().e("sp_first_enter_ke110_detail_time" + k(), 0L);
    }

    public static void s0(String str, String str2) {
        r10.d.H0().h("sp_daily_summary_clips_not_enough" + k() + str + str2, true);
    }

    public static boolean t() {
        return r10.d.H0().c("key_region_different_utc_" + k(), false);
    }

    public static void t0(String str, String str2) {
        r10.d.H0().h("sp_daily_summary_red_point_record" + k() + str + str2, true);
    }

    public static Set<String> u() {
        return r10.d.H0().g("sp_home_mode_can_show_device" + k());
    }

    public static void u0(long j11) {
        r10.d.H0().j("sp_detail_banner_close_time_" + k(), j11);
    }

    public static String v(String str) {
        return r10.d.H0().f("sp_homekit_setup_code_" + str, "");
    }

    public static void v0(long j11) {
        r10.d.H0().j("sp_detail_banner_close_time_" + k(), j11);
    }

    public static String w(String str) {
        return r10.d.H0().f("sp_homekit_setup_payload_" + str, "");
    }

    public static void w0(boolean z11) {
        r10.d.H0().h("sp_double_click_enabled_remind_dialog_shown" + k(), z11);
    }

    public static boolean x() {
        return true;
    }

    public static void x0(long j11) {
        r10.d.H0().j("sp_downgrade_timestamp_" + k(), j11);
    }

    public static int y() {
        return r10.d.H0().d("sp_kasa_data_migration_status_" + k(), -1);
    }

    public static void y0(int i11) {
        r10.d.H0().i("sp_downgrade_handel_show_times_" + k(), i11);
    }

    public static long z() {
        return r10.d.H0().e("sp_last_time_get_geofencing_canary_user_status_" + k(), 0L);
    }

    public static void z0() {
        r10.d.H0().h("sp_empty_smart_tips" + k(), true);
    }
}
