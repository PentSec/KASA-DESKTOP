package r10;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.gson.j;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: SP.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends zb0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f87435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile d f87436e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private xb0.a f87437c;

    /* JADX INFO: compiled from: SP.java */
    class a extends com.google.gson.reflect.a<Map<String, Pair<String, Long>>> {
        a() {
        }
    }

    private d() {
        super(f87435d, "aria_sp");
        Q0();
    }

    public static d H0() {
        if (f87436e == null) {
            synchronized (d.class) {
                if (f87436e == null) {
                    f87436e = new d();
                }
            }
        }
        return f87436e;
    }

    private void Q0() {
        xb0.b bVarC = xb0.b.c();
        if (bVarC.f("deco_sp_file_key") && a("deco_sp_key") && a("deco_sp_vector")) {
            String strF = super.f("deco_sp_key", "");
            String strF2 = super.f("deco_sp_vector", "");
            if (strF.isEmpty() || strF2.isEmpty()) {
                this.f87437c = x(bVarC);
                return;
            }
            String strA = bVarC.a(strF, "deco_sp_file_key");
            String strA2 = bVarC.a(strF2, "deco_sp_file_key");
            if (strA == null || strA.isEmpty() || strA2 == null || strA2.isEmpty()) {
                this.f87437c = x(bVarC);
                return;
            } else {
                this.f87437c = new xb0.a(strA, strA2);
                return;
            }
        }
        bVarC.e(f87435d, "deco_sp_file_key");
        if (a("deco_sp_key") || a("deco_sp_vector")) {
            t();
        }
        HashMap map = new HashMap();
        xb0.a aVar = new xb0.a();
        this.f87437c = aVar;
        String strH = aVar.h();
        String strG = this.f87437c.g();
        String strB = bVarC.b(strH, "deco_sp_file_key");
        String strB2 = bVarC.b(strG, "deco_sp_file_key");
        if (strB == null || strB.isEmpty() || strB2 == null || strB2.isEmpty()) {
            this.f87437c = null;
            return;
        }
        map.put("deco_sp_key", strB);
        map.put("deco_sp_vector", strB2);
        l(map);
    }

    private void t() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : b().entrySet()) {
            if (entry.getValue() instanceof String) {
                arrayList.add(entry.getKey());
            }
        }
        n(arrayList);
    }

    private xb0.a x(xb0.b bVar) {
        t();
        xb0.a aVar = new xb0.a();
        String strH = aVar.h();
        String strG = aVar.g();
        String strB = bVar.b(strH, "deco_sp_file_key");
        String strB2 = bVar.b(strG, "deco_sp_file_key");
        if (strB == null || strB.isEmpty() || strB2 == null || strB2.isEmpty()) {
            return null;
        }
        super.k("deco_sp_key", strB);
        super.k("deco_sp_vector", strB2);
        return aVar;
    }

    public static void y1(Context context) {
        f87435d = context;
    }

    public boolean A(String str) {
        return c("SP_ACCOUNT_MFA_CONFIG_ENABLE_STATE" + ac0.a.h(str), false);
    }

    public boolean A0(String str) {
        if (str == null) {
            return false;
        }
        return c("sp_storage_services_three_has_show_" + ac0.a.h(str), false);
    }

    public void A1(String str, String str2) {
        k("custom_msg_push_schedule_" + str, str2);
    }

    public String B(String str) {
        return f("SP_ACCOUNT_MFA_GRAY_CONFIG_NAME" + ac0.a.h(str), null);
    }

    public boolean B0() {
        return c("sp_switch_vibrate_key", true);
    }

    public void B1(String str, String str2) {
        k("custom_patrol_schedule_" + str, str2);
    }

    public int C(String str) {
        return d("SP_ACCOUNT_MFA_GRAY_CONFIG_VERSION" + ac0.a.h(str), 0);
    }

    public String C0(@NonNull String str) {
        return f("sp_trv_cache_temperature" + str, null);
    }

    public void C1(String str, boolean z11) {
        h("detection_rect_switch_" + str, z11);
    }

    public String D(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f("ACCOUNT_NICKNAME_PREFIX_" + ac0.a.h(str), "");
    }

    public boolean D0(String str) {
        if (str == null) {
            return false;
        }
        return c("sp_un_favorite_device_in_all_" + ac0.a.h(str), false);
    }

    public void D1(String str, boolean z11) {
        h("detection_rect_text_switch_" + str, z11);
    }

    public String E(String str) {
        if (str == null) {
            return null;
        }
        return f("sp_choose_region_" + ac0.a.h(str), null);
    }

    public Boolean E0(@NonNull String str) {
        return Boolean.valueOf(c("sp_user_window_tip_shown" + str, true));
    }

    public void E1(String str, boolean z11) {
        if (str != null) {
            h("sp_email_topic_has_subscribe_" + ac0.a.h(str), z11);
        }
    }

    public boolean F() {
        return c("accountRememberMe", true);
    }

    public Boolean F0(@NonNull String str) {
        return Boolean.valueOf(c("sp_window_tip_shown" + str, false));
    }

    public void F1(String str, int i11) {
        if (str != null) {
            i("sp_email_topic_has_show_times_" + ac0.a.h(str), i11);
        }
    }

    public String G(String str) {
        return f("SP_ACCOUNT_SERVER_URL" + ac0.a.h(str), "");
    }

    public boolean G0(String str) {
        return a("sp_geofencing_status_" + ac0.a.h(str));
    }

    public void G1(String str, boolean z11) {
        h("sp_geofencing_status_" + ac0.a.h(str), z11);
    }

    public boolean H() {
        return c("first_time_active_login_user", false);
    }

    public void H1(String str) {
        k("sp_has_show_new_function_guidance_version", str);
    }

    public boolean I(String str) {
        return c("sp_robot_advanced_clean_used_" + str, false);
    }

    public boolean I0() {
        return c("first_time_apply_camera_permission", true);
    }

    public void I1(String str, String str2) {
        k("home_custom_alarm_schedule_" + str, str2);
    }

    public String J(String str) {
        return f("away_custom_alarm_schedule_" + str, "");
    }

    public boolean J0() {
        return c("LIVE_ICON_VISIBLE", false);
    }

    public void J1(String str, String str2) {
        k("home_custom_msg_push_schedule_" + str, str2);
    }

    public String K(String str) {
        return f("away_custom_msg_push_schedule_" + str, "");
    }

    public boolean K0(String str, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sp_robot_clean_record_showed");
        sb2.append(str);
        return i11 > d(sb2.toString(), -1);
    }

    public void K1(String str, String str2) {
        k("sp_hub_ring_custom_schedule_" + str, str2);
    }

    public String L(String str) {
        return f("sp_camera_need_pay_function_list" + str, null);
    }

    public boolean L0(String str) {
        return c("sp_robot_first_clean" + str, true);
    }

    public void L1(boolean z11) {
        h("sp_is_first_open_music_rhyme", z11);
    }

    public boolean M(String str) {
        return c("sp_check_kasa_device_existence_" + ac0.a.h(str), false);
    }

    public boolean M0(String str) {
        return c("sp_robot_pause_clean_ignore_confirm" + str, false);
    }

    public void M1(boolean z11) {
        h("is_first_show_home_tips", z11);
    }

    public boolean N(@NonNull String str) {
        return c("sp_child_has_shown_hub_version_lower_remind_dialog" + str, false);
    }

    public boolean N0() {
        return c("SPEED_ICON_VISIBLE", false);
    }

    public void N1(String str) {
        if (str != null) {
            k("last_post_fcm_token", str);
        }
    }

    public long O(String str, int i11) {
        return e("sp_robot_close_display_error_status_id" + str + i11, -20009L);
    }

    public boolean O0(String str) {
        return c("sp_showed_subscription_entrance_" + ac0.a.h(str), false);
    }

    public void O1(String str, long j11) {
        if (str != null) {
            j("sp_last_time_email_topic_show_" + ac0.a.h(str), j11);
        }
    }

    public boolean P(String str) {
        return c("sp_cloud_video_has_show_" + ac0.a.h(str), false);
    }

    public boolean P0(String str, String str2) {
        return c("sp_showed_subscription_entrance_" + ac0.a.h(str + str2), false);
    }

    public void P1(String str, String str2) {
        k("latest_iot_device_cache_" + str, str2);
    }

    public boolean Q() {
        return c("sp_color_bulb_guide_set_preset_key", false);
    }

    public void Q1(boolean z11) {
        h("sp_light_strip_guide_set_preset_key", z11);
    }

    public String R(String str) {
        return f("custom_alarm_schedule_" + str, "");
    }

    public void R0(String str) {
        h("sp_robot_advanced_clean_used_" + str, true);
    }

    public void R1(boolean z11) {
        h("LIVE_ICON_VISIBLE", z11);
    }

    public boolean S(String str) {
        return c("sp_robot_custom_clean_used_" + str, false);
    }

    public void S0(String str, int i11) {
        i("sp_robot_area_unit_" + str, i11);
    }

    public void S1(long j11) {
        j("SP_MFA_GUIDE_SHOWN_LATEST_TIME", j11);
    }

    public String T(String str) {
        return f("custom_msg_push_schedule_" + str, "");
    }

    public void T0(String str, int i11, long j11) {
        j("sp_robot_close_display_error_status_id" + str + i11, j11);
    }

    public void T1(String str, int i11, String str2) {
        k("patrol_viewpoint_image_uri_" + str + "_" + i11, str2);
    }

    public String U(String str) {
        return f("custom_patrol_schedule_" + str, "0900-1800,62");
    }

    public void U0(String str) {
        h("sp_robot_custom_clean_used_" + str, true);
    }

    public void U1(long j11) {
        j("sp_sys_notification_disabled_timestamp", j11);
    }

    public boolean V(String str) {
        return c("detection_rect_switch_" + str, true);
    }

    public void V0(String str, int i11, long j11) {
        j("sp_robot_displayed_prompt_status_id" + str + i11, j11);
    }

    public void V1(boolean z11) {
        h("SPEED_ICON_VISIBLE", z11);
    }

    public boolean W(String str) {
        return c("detection_rect_text_switch_" + str, true);
    }

    public void W0(String str, int i11) {
        i("sp_robot_clean_record_showed" + str, i11);
    }

    public void W1(String str, boolean z11) {
        if (str != null) {
            h("sp_storage_services_one_has_show_" + ac0.a.h(str), z11);
        }
    }

    public long X(String str, int i11) {
        return e("sp_robot_displayed_prompt_status_id" + str + i11, -20009L);
    }

    public void X0() {
        h("sp_robot_detail_about_map", true);
    }

    public void X1(String str, boolean z11) {
        if (str != null) {
            h("sp_storage_services_seven_has_show_" + ac0.a.h(str), z11);
        }
    }

    public boolean Y(String str) {
        if (str == null) {
            return false;
        }
        return c("sp_email_topic_has_subscribe_" + ac0.a.h(str), false);
    }

    public void Y0(String str) {
        h("sp_robot_first_clean" + str, false);
    }

    public void Y1(String str, boolean z11) {
        if (str != null) {
            h("sp_storage_services_three_has_show_" + ac0.a.h(str), z11);
        }
    }

    public int Z(String str) {
        if (str == null) {
            return 0;
        }
        return d("sp_email_topic_has_show_times_" + ac0.a.h(str), 0);
    }

    public void Z0(String str, int i11) {
        i("sp_robot_last_clean_mode" + str, i11);
    }

    public void Z1(boolean z11) {
        h("sp_switch_vibrate_key", z11);
    }

    public boolean a0(String str) {
        return c("sp_ffmpeg_feature_canary_" + str, false);
    }

    public void a1() {
        h("sp_robot_map_no_go_zones_management", true);
    }

    public void a2(String str, boolean z11) {
        if (str != null) {
            h("sp_un_favorite_device_in_all_" + ac0.a.h(str), z11);
        }
    }

    public boolean b0(String str) {
        return c("sp_geofencing_status_" + ac0.a.h(str), false);
    }

    public void b1() {
        h("sp_robot_map_room_management", true);
    }

    public void b2(String str) {
        h("sp_showed_subscription_entrance_" + ac0.a.h(str), true);
    }

    public String c0(String str) {
        return f("home_custom_alarm_schedule_" + str, "");
    }

    public void c1(String str) {
        h("sp_robot_pause_clean_ignore_confirm" + str, true);
    }

    public void c2(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sp_showed_subscription_entrance_");
        sb2.append(ac0.a.h(str + str2));
        h(sb2.toString(), true);
    }

    public String d0(String str) {
        return f("home_custom_msg_push_schedule_" + str, "");
    }

    public void d1(String str, String str2) {
        k("SP_ACCOUNT_MFA_CONFIG" + ac0.a.h(str), str2);
    }

    public void d2(String str, boolean z11) {
        h("sp_robot_do_not_disturb_" + str, z11);
    }

    public String e0(String str) {
        return f("sp_hub_ring_custom_schedule_" + str, "0900-1800,62");
    }

    public void e1(String str, boolean z11) {
        h("SP_ACCOUNT_MFA_CONFIG_ENABLE_STATE" + ac0.a.h(str), z11);
    }

    public void e2(String str, boolean z11) {
        h("sp_robot_maintenance_" + str, z11);
    }

    @Override // zb0.a
    public String f(String str, String str2) {
        if (this.f87437c == null) {
            return super.f(str, str2);
        }
        if (ac0.b.c(str)) {
            str = ac0.a.h(str);
        }
        if (!a(str)) {
            return str2;
        }
        try {
            return this.f87437c.a(super.f(str, str2));
        } catch (Exception e11) {
            qb0.a.e(e11.toString());
            return str2;
        }
    }

    public boolean f0() {
        return c("sp_is_first_open_music_rhyme", true);
    }

    public void f1(String str, int i11) {
        i("SP_ACCOUNT_MFA_GRAY_CONFIG_VERSION" + ac0.a.h(str), i11);
    }

    public boolean g0() {
        return c("is_first_show_home_tips", true);
    }

    public void g1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        k("ACCOUNT_NICKNAME_PREFIX_" + ac0.a.h(str), str2);
    }

    public TCAccountBean h0() {
        String strF = f("LAST_LOGIN_ACCOUNT_KEY", "");
        if (TextUtils.isEmpty(strF)) {
            return null;
        }
        try {
            org.json.b bVar = new org.json.b(strF);
            String strOptString = bVar.optString("cloudUserName", "");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            String strOptString2 = bVar.optString("cloudPassword");
            TCAccountBean tCAccountBean = new TCAccountBean();
            xb0.a aVar = new xb0.a(ac0.a.g(PlainEncryptKeyDelegate.a(f87435d).getBytes("utf-8")), null, "AES");
            tCAccountBean.setCloudUserName(new String(aVar.b(ac0.a.k(strOptString))));
            if (!TextUtils.isEmpty(strOptString2)) {
                tCAccountBean.setPassword(new String(aVar.b(ac0.a.k(strOptString2))));
            }
            tCAccountBean.setEmail(bVar.optString("email"));
            tCAccountBean.setUserName(bVar.optString(Device.USERNAME));
            tCAccountBean.setAvatarUrl(bVar.optString("avatarUrl"));
            tCAccountBean.setPhone(bVar.optString("phone"));
            tCAccountBean.setNickName(bVar.optString("nickname"));
            tCAccountBean.setRegTime(bVar.optString("regTime"));
            tCAccountBean.setAccountStatus(EnumAccountStatus.getStatusByInt(bVar.optInt("status")));
            String strOptString3 = bVar.optString("token");
            String strOptString4 = bVar.optString(Device.APP_SERVER_URL);
            String strOptString5 = bVar.optString("countryCode");
            String strOptString6 = bVar.optString("appServerConfigs");
            if (!TextUtils.isEmpty(strOptString6)) {
                Map<String, Pair<String, Long>> map = (Map) xc0.b.d(strOptString6, new a().getType());
                qb0.a.k("DataPartition", "getLastAccountInfo " + xc0.b.i(map));
                if (map != null && !map.isEmpty()) {
                    tCAccountBean.setAppServerMap(map);
                }
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                tCAccountBean.setToken(new String(aVar.b(ac0.a.k(strOptString3))));
            }
            String strOptString7 = bVar.optString("refreshToken");
            if (!TextUtils.isEmpty(strOptString7)) {
                tCAccountBean.setRefreshToken(new String(aVar.b(ac0.a.k(strOptString7))));
            }
            String strOptString8 = bVar.optString("accountId");
            if (!TextUtils.isEmpty(strOptString8)) {
                tCAccountBean.setAccountId(new String(aVar.b(ac0.a.k(strOptString8))));
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                tCAccountBean.setAppServerUrl(strOptString4);
            }
            if (!TextUtils.isEmpty(strOptString5)) {
                tCAccountBean.setCountryCode(strOptString5);
            }
            return tCAccountBean;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public void h1(String str, String str2) {
        k("SP_ACCOUNT_SERVER_URL" + ac0.a.h(str), str2);
    }

    public long i0(String str) {
        return e("last_control_summer_mode" + str, 0L);
    }

    public void i1(TCAccountBean tCAccountBean) {
        if (tCAccountBean == null) {
            return;
        }
        org.json.b bVar = new org.json.b();
        try {
            if (!TextUtils.isEmpty(tCAccountBean.getEmail())) {
                bVar.put("email", tCAccountBean.getEmail());
            }
            if (!TextUtils.isEmpty(tCAccountBean.getUserName())) {
                bVar.put(Device.USERNAME, tCAccountBean.getUserName());
            }
            if (!TextUtils.isEmpty(tCAccountBean.getAvatarUrl())) {
                bVar.put("avatarUrl", tCAccountBean.getAvatarUrl());
            }
            if (!TextUtils.isEmpty(tCAccountBean.getPhone())) {
                bVar.put("phone", tCAccountBean.getPhone());
            }
            xb0.a aVar = new xb0.a(ac0.a.g(PlainEncryptKeyDelegate.a(f87435d).getBytes("utf-8")), null, "AES");
            if (!TextUtils.isEmpty(tCAccountBean.getCloudUserName())) {
                bVar.put("cloudUserName", ac0.a.m(aVar.d(tCAccountBean.getCloudUserName().getBytes())));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getPassword())) {
                bVar.put("cloudPassword", ac0.a.m(aVar.d(tCAccountBean.getPassword().getBytes())));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getNickName())) {
                bVar.put("nickname", tCAccountBean.getNickName());
            }
            if (!TextUtils.isEmpty(tCAccountBean.getRegTime())) {
                bVar.put("regTime", tCAccountBean.getRegTime());
            }
            bVar.put("status", tCAccountBean.getAccountStatus().getValue());
            if (!TextUtils.isEmpty(tCAccountBean.getToken())) {
                bVar.put("token", ac0.a.m(aVar.d(tCAccountBean.getToken().getBytes())));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getRefreshToken())) {
                bVar.put("refreshToken", ac0.a.m(aVar.d(tCAccountBean.getRefreshToken().getBytes())));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getAppServerUrl())) {
                bVar.put(Device.APP_SERVER_URL, tCAccountBean.getAppServerUrl());
            }
            if (tCAccountBean.getAppServerMap() != null && !tCAccountBean.getAppServerMap().isEmpty()) {
                qb0.a.f("DataPartition", "SP saveLastAccountInfo " + xc0.b.i(tCAccountBean.getAppServerMap()));
                bVar.put("appServerConfigs", xc0.b.i(tCAccountBean.getAppServerMap()));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getAccountId())) {
                bVar.put("accountId", ac0.a.m(aVar.d(tCAccountBean.getAccountId().getBytes())));
            }
            if (!TextUtils.isEmpty(tCAccountBean.getCountryCode())) {
                bVar.put("countryCode", tCAccountBean.getCountryCode());
            }
            k("LAST_LOGIN_ACCOUNT_KEY", bVar.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public String j0() {
        return f("last_post_fcm_token", "");
    }

    public void j1(int i11) {
        i("sp_smart_fragment_index", i11);
    }

    @Override // zb0.a
    public void k(String str, String str2) {
        String strC;
        if (this.f87437c == null) {
            super.k(str, str2);
            return;
        }
        if (ac0.b.c(str)) {
            str = ac0.a.h(str);
        }
        if (str2 == null) {
            strC = null;
        } else {
            try {
                strC = this.f87437c.c(str2);
            } catch (Exception e11) {
                qb0.a.e(e11.toString());
                return;
            }
        }
        super.k(str, strC);
    }

    public long k0(String str) {
        return e("last_temp_control_time" + str, 0L);
    }

    public void k1(boolean z11) {
        h("SP_ACCOUNT_HAS_SHOWN_MFA_HOME_GUIDE", z11);
    }

    public long l0(String str) {
        if (str == null) {
            return 0L;
        }
        return e("sp_last_time_email_topic_show_" + ac0.a.h(str), 0L);
    }

    public void l1(String str, String str2) {
        k("SP_ACCOUNT_MFA_GRAY_CONFIG_NAME" + ac0.a.h(str), str2);
    }

    public String m0(String str) {
        return f("latest_iot_device_cache_" + str, "");
    }

    public void m1(String str, boolean z11) {
        h("SP_ACCOUNT_NEED_CHECK_REGION_CODE_CONFLICT" + ac0.a.h(str), z11);
    }

    public boolean n0() {
        return c("sp_light_strip_guide_set_preset_key", false);
    }

    public void n1(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        k("sp_choose_region_" + ac0.a.h(str), str2);
    }

    public void o(String str) {
        j("last_control_summer_mode" + str, System.currentTimeMillis());
    }

    public long o0() {
        return e("SP_MFA_GUIDE_SHOWN_LATEST_TIME", 0L);
    }

    public void o1(boolean z11) {
        h("accountRememberMe", z11);
    }

    public void p(@NonNull String str, String str2) {
        k("sp_trv_cache_temperature" + str, str2);
    }

    public String p0(String str, int i11) {
        return f("patrol_viewpoint_image_uri_" + str + "_" + i11, "");
    }

    public void p1(boolean z11) {
        h("first_time_active_login_user", z11);
    }

    public void q(String str) {
        j("last_temp_control_time" + str, System.currentTimeMillis());
    }

    public boolean q0() {
        return c("sp_robot_detail_about_map", true);
    }

    public void q1(String str, String str2) {
        k("away_custom_alarm_schedule_" + str, str2);
    }

    public void r(@NonNull String str, Boolean bool) {
        h("sp_user_window_tip_shown" + str, bool.booleanValue());
    }

    public boolean r0(String str) {
        return c("sp_robot_do_not_disturb_" + str, false);
    }

    public void r1(String str, String str2) {
        k("away_custom_msg_push_schedule_" + str, str2);
    }

    public void s(@NonNull String str, Boolean bool) {
        h("sp_window_tip_shown" + str, bool.booleanValue());
    }

    public boolean s0(String str) {
        return c("sp_robot_maintenance_" + str, false);
    }

    public void s1(String str, String str2) {
        k("sp_camera_need_pay_function_list" + str, str2);
    }

    public boolean t0() {
        return c("sp_robot_map_no_go_zones_management", true);
    }

    public void t1() {
        h("first_time_apply_camera_permission", false);
    }

    public void u() {
        String strF = f("LAST_LOGIN_ACCOUNT_KEY", "");
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        try {
            org.json.b bVar = new org.json.b(strF);
            bVar.put("cloudPassword", "");
            bVar.put("token", "");
            bVar.put("refreshToken", "");
            k("LAST_LOGIN_ACCOUNT_KEY", bVar.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public boolean u0() {
        return c("sp_robot_map_room_management", true);
    }

    public void u1(String str, boolean z11) {
        h("sp_check_kasa_device_existence_" + ac0.a.h(str), z11);
    }

    public void v() {
        u();
        if (F()) {
            return;
        }
        k("LAST_LOGIN_ACCOUNT_KEY", new j().toString());
    }

    public int v0(String str) {
        return d("sp_robot_area_unit_" + str, 0);
    }

    public void v1(@NonNull String str) {
        h("sp_child_has_shown_hub_version_lower_remind_dialog" + str, true);
    }

    public void w() {
        h("SP_ACCOUNT_HAS_SHOWN_MFA_HOME_GUIDE", false);
        S1(0L);
    }

    public long w0() {
        return e("sp_sys_notification_disabled_timestamp", 0L);
    }

    public void w1(String str, boolean z11) {
        h("sp_cloud_video_has_show_" + ac0.a.h(str), z11);
    }

    public int x0() {
        return d("sp_smart_fragment_index", 0);
    }

    public void x1(boolean z11) {
        h("sp_color_bulb_guide_set_preset_key", z11);
    }

    public boolean y() {
        return c("SP_ACCOUNT_HAS_SHOWN_MFA_HOME_GUIDE", false);
    }

    public boolean y0(String str) {
        if (str == null) {
            return false;
        }
        return c("sp_storage_services_one_has_show_" + ac0.a.h(str), false);
    }

    public String z(String str) {
        return f("SP_ACCOUNT_MFA_CONFIG" + ac0.a.h(str), "");
    }

    public boolean z0(String str) {
        if (str == null) {
            return false;
        }
        return c("sp_storage_services_seven_has_show_" + ac0.a.h(str), false);
    }

    public void z1(String str, String str2) {
        k("custom_alarm_schedule_" + str, str2);
    }
}
