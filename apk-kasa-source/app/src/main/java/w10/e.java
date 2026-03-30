package w10;

import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;

/* JADX INFO: compiled from: TapoCameraSPUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static void A(String str, boolean z11) {
        r10.d.H0().h("sp_tapo_care_advanced_guide_dialog_showed" + c.k() + str, z11);
    }

    public static Boolean a(String str) {
        return Boolean.valueOf(r10.d.H0().c("sp_baby_cry_opened" + c.k() + str, false));
    }

    public static int b(String str) {
        return r10.d.H0().d("sp_camera_bind_tapo_care_status" + c.k() + str, 0);
    }

    public static boolean c(String str, String str2) {
        return r10.d.H0().c("sp_new_weekly_report_clicked" + str + str2, false);
    }

    public static long d(String str) {
        return r10.d.H0().e("sp_camera_tapo_care_bind_time" + c.k() + str, -1L);
    }

    public static boolean e(String str) {
        return r10.d.H0().c("sp_doorbell_call_status" + str, true);
    }

    public static boolean f(String str) {
        return r10.d.H0().c("sp_whitelamp_first_close" + c.k() + str, true);
    }

    public static boolean g(String str) {
        return r10.d.H0().c("sp_is_first_open_camera" + c.k() + str, true);
    }

    public static boolean h(String str) {
        return r10.d.H0().c("sp_whitelamp_first_open" + c.k() + str, true);
    }

    public static boolean i(String str) {
        return r10.d.H0().c("sp_c420_day_night_first_close" + c.k() + str, true);
    }

    public static String j(String str) {
        return r10.d.H0().f("sp_live_bg_image" + str, "");
    }

    public static boolean k(String str) {
        return r10.d.H0().c("sp_motion_tracking_opened" + c.k() + str, false);
    }

    public static boolean l(String str) {
        return r10.d.H0().c("sp_private_zone_opened" + c.k() + str, false);
    }

    public static boolean m(String str) {
        return r10.d.H0().c("sp_tapo_care_advanced_guide_dialog_showed" + c.k() + str, false);
    }

    public static void n(String str, boolean z11) {
        r10.d.H0().h("sp_baby_cry_opened" + c.k() + str, z11);
    }

    public static void o(String str, int i11) {
        r10.d.H0().i("sp_camera_bind_tapo_care_status" + c.k() + str, i11);
    }

    public static void p(String str, String str2) {
        r10.d.H0().h("sp_new_weekly_report_clicked" + str + str2, true);
    }

    public static void q(String str, DeviceCloudProductV2 deviceCloudProductV2) {
        if (m(str)) {
            return;
        }
        if (deviceCloudProductV2.getStatus() == null || !"active".equals(deviceCloudProductV2.getStatus())) {
            if (b(str) == 0) {
                o(str, -1);
            }
        } else if (b(str) == -1) {
            r(str, System.currentTimeMillis());
            o(str, 2);
        } else {
            if (b(str) == 2) {
                return;
            }
            A(str, true);
            o(str, 1);
        }
    }

    public static void r(String str, long j11) {
        r10.d.H0().j("sp_camera_tapo_care_bind_time" + c.k() + str, j11);
    }

    public static void s(String str, boolean z11) {
        r10.d.H0().h("sp_doorbell_call_status" + str, z11);
    }

    public static void t(String str, boolean z11) {
        r10.d.H0().h("sp_whitelamp_first_close" + c.k() + str, z11);
    }

    public static void u(String str, boolean z11) {
        r10.d.H0().h("sp_is_first_open_camera" + c.k() + str, z11);
    }

    public static void v(String str, boolean z11) {
        r10.d.H0().h("sp_whitelamp_first_open" + c.k() + str, z11);
    }

    public static void w(String str, boolean z11) {
        r10.d.H0().h("sp_c420_day_night_first_close" + c.k() + str, z11);
    }

    public static void x(String str, String str2) {
        r10.d.H0().k("sp_live_bg_image" + str, str2);
    }

    public static void y(String str, boolean z11) {
        r10.d.H0().h("sp_motion_tracking_opened" + c.k() + str, z11);
    }

    public static void z(String str, boolean z11) {
        r10.d.H0().h("sp_private_zone_opened" + c.k() + str, z11);
    }
}
