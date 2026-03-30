package uo;

import android.util.Pair;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import f00.EventValuePair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TapoCareFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class z {
    public static void A(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "click_tapo_care_ob_skip_button", tDPCameraDevice, b(pair));
    }

    public static void B(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "click_tapo_care_ob_start_trial_button", tDPCameraDevice, b(pair));
    }

    public static void C() {
        f00.c.i("tapocare", "click_tapo_care_preview", new EventValuePair[0]);
    }

    public static void D(String str) {
        if (str == null) {
            f00.c.i("tapocare", "click_tapo_care_trial_ipc_detail", new EventValuePair[0]);
        } else {
            f00.c.e("tapocare", "click_tapo_care_trial_ipc_detail", str, d(com.tplink.iot.Utils.iot.m.m(str), com.tplink.iot.Utils.iot.m.j(), null));
        }
    }

    public static void E(String str, boolean z11, int i11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = new EventValuePair("status", z11 ? "on" : "off");
        eventValuePairArr[1] = new EventValuePair("days_left", Integer.valueOf(i11));
        f00.c.g("tapocare", "click_tapo_care_trial_ipc_settings", str, eventValuePairArr);
    }

    public static void F() {
        f00.c.i("tapocare", "click_tapo_care_upgrade_now_ipc_detail", new EventValuePair[0]);
    }

    public static void G(String str) {
        f00.c.i("tapocare", "click_tapo_care_close_banner", new EventValuePair("page", str));
    }

    public static void H(String str, String str2) {
        if (str == null) {
            return;
        }
        List<EventValuePair> listE = e(com.tplink.iot.Utils.iot.m.m(str), com.tplink.iot.Utils.iot.m.j(), null);
        listE.add(new EventValuePair("page", str2));
        f00.c.e("tapocare", "click_tapo_care_close_banner", str, (EventValuePair[]) listE.toArray(new EventValuePair[listE.size()]));
    }

    public static void I(long j11) {
        f00.c.i("tapocare", "close_weekly_report_page", new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11)));
    }

    public static void J(String str) {
        f00.c.g("tapocare", "delete_cloud_video", str, new EventValuePair[0]);
    }

    public static void K(String str, long j11, String str2) {
        f00.c.g("tapocare", "download_clips", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11)), new EventValuePair("uuid", str2));
    }

    public static void L(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "enter_tapo_care_ob_page", tDPCameraDevice, b(pair));
    }

    public static void M(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair, long j11) {
        f00.c.d("tapocare", "exit_tapo_care_ob_page", tDPCameraDevice, c(pair, Long.valueOf(j11)));
    }

    public static void N() {
        f00.c.i("tapocare", "open_weekly_report_page", new EventValuePair[0]);
    }

    public static void O() {
        f00.c.i("tapocare", "open_weekly_report_privacy_page", new EventValuePair[0]);
    }

    public static void P(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("status", z11 ? "on" : "off");
        f00.c.g("tapocare", "pd", str, eventValuePairArr);
    }

    public static void Q(String str, long j11, String str2) {
        f00.c.g("tapocare", "play_clips", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11)), new EventValuePair("uuid", str2));
    }

    public static void R(String str, long j11) {
        f00.c.g("tapocare", "play_clips_me", str, new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(j11)));
    }

    public static void S() {
        f00.c.i("tapocare", "showed_subscription_entrance", new EventValuePair[0]);
    }

    public static void T(String str) {
        f00.c.g("tapocare", "showed_trial_entrance", str, new EventValuePair[0]);
    }

    public static void U(String str, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[1];
        eventValuePairArr[0] = new EventValuePair("status", z11 ? "on" : "off");
        f00.c.g("tapocare", "target_track", str, eventValuePairArr);
    }

    public static void V(String str) {
        f00.c.e("tapocare", "click_tapo_care_learn_more_button_welcom_page", str, new EventValuePair[0]);
    }

    private static boolean a(List<OrderInfo> list) {
        if (list == null) {
            return false;
        }
        for (OrderInfo orderInfo : list) {
            if (orderInfo != null && orderInfo.getTrial() == 0 && "active".equals(orderInfo.getStatus())) {
                return true;
            }
        }
        return false;
    }

    private static EventValuePair[] b(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        return c(pair, null);
    }

    private static EventValuePair[] c(Pair<DeviceCloudProductV2, List<OrderInfo>> pair, Long l11) {
        return d(pair != null ? (DeviceCloudProductV2) pair.first : null, pair != null ? (List) pair.second : null, l11);
    }

    private static EventValuePair[] d(DeviceCloudProductV2 deviceCloudProductV2, List<OrderInfo> list, Long l11) {
        List<EventValuePair> listE = e(deviceCloudProductV2, list, l11);
        return (EventValuePair[]) listE.toArray(new EventValuePair[listE.size()]);
    }

    private static List<EventValuePair> e(DeviceCloudProductV2 deviceCloudProductV2, List<OrderInfo> list, Long l11) {
        ArrayList arrayList = new ArrayList();
        if (deviceCloudProductV2 != null) {
            arrayList.add(new EventValuePair("trial_status", deviceCloudProductV2.getTrial() != null ? deviceCloudProductV2.getTrial().getStatus() : "noRecord"));
            arrayList.add(new EventValuePair("subscribe_status", deviceCloudProductV2.getStatus()));
        } else {
            arrayList.add(new EventValuePair("trial_status", "noRecord"));
            arrayList.add(new EventValuePair("subscribe_status", "noRecord"));
        }
        if (list != null) {
            arrayList.add(new EventValuePair("account_subscribe_status", a(list) ? "active" : TrialResult.TrialStatus.EXPIRED));
        } else {
            arrayList.add(new EventValuePair("account_subscribe_status", "noRecord"));
        }
        if (l11 != null) {
            arrayList.add(new EventValuePair(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, l11));
        }
        return arrayList;
    }

    public static void f(String str, boolean z11, String str2) {
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = new EventValuePair("status", z11 ? "on" : "off");
        eventValuePairArr[1] = new EventValuePair("sensitivity", str2);
        f00.c.g("tapocare", "bcd", str, eventValuePairArr);
    }

    public static void g(String str, boolean z11, int i11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = new EventValuePair("number", Integer.valueOf(i11));
        eventValuePairArr[1] = new EventValuePair("status", z11 ? "on" : "off");
        f00.c.g("tapocare", "block_zone", str, eventValuePairArr);
    }

    public static void h(boolean z11) {
        f00.c.i("tapocare", "change_weekly_report_switch", new EventValuePair("is_on", Boolean.valueOf(z11)));
    }

    public static void i(String str) {
        f00.c.g("tapocare", "click_tapo_care_subscribe_ai_detection", str, new EventValuePair[0]);
    }

    public static void j(String str) {
        f00.c.g("tapocare", "click_tapo_care_trial_ai_detection", str, new EventValuePair[0]);
    }

    public static void k() {
        f00.c.i("tapocare", "click_tapo_care_cloud_video_me", new EventValuePair[0]);
    }

    public static void l(String str) {
        f00.c.g("tapocare", "click_tapo_care_subscribe_motion_tracking", str, new EventValuePair[0]);
    }

    public static void m(String str) {
        f00.c.g("tapocare", "click_tapo_care_trial_motion_tracking", str, new EventValuePair[0]);
    }

    public static void n(String str) {
        f00.c.g("tapocare", "click_tapo_care_subscribe_privacy_mask", str, new EventValuePair[0]);
    }

    public static void o(String str) {
        f00.c.g("tapocare", "click_tapo_care_trial_privacy_mask", str, new EventValuePair[0]);
    }

    public static void p(String str) {
        f00.c.g("tapocare", "click_tapo_care_subscribe_rich_notification", str, new EventValuePair[0]);
    }

    public static void q(String str) {
        f00.c.g("tapocare", "click_tapo_care_trial_rich_notification", str, new EventValuePair[0]);
    }

    public static void r(String str) {
        f00.c.g("tapocare", "click_tapo_care_cloud_service_ipc_setting", str, new EventValuePair[0]);
    }

    public static void s() {
        f00.c.i("tapocare", "click_tapo_care_cloud_video_list", new EventValuePair[0]);
    }

    public static void t(String str) {
        f00.c.g("tapocare", "click_tapo_care_control_button_ipc_detail", str, new EventValuePair[0]);
    }

    public static void u() {
        f00.c.i("tapocare", "click_tapo_care_ipc_detail", new EventValuePair[0]);
    }

    public static void v() {
        f00.c.i("tapocare", "click_tapo_care_manage_subscription_ipc_detail", new EventValuePair[0]);
    }

    public static void w() {
        f00.c.i("tapocare", "click_tapo_care_me", new EventValuePair[0]);
    }

    public static void x(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "click_tapo_care_ob_close_h5_page", tDPCameraDevice, b(pair));
    }

    public static void y(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "click_tapo_care_ob_manage_button", tDPCameraDevice, b(pair));
    }

    public static void z(TDPCameraDevice tDPCameraDevice, Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        f00.c.d("tapocare", "click_tapo_care_ob_purchase_button", tDPCameraDevice, b(pair));
    }
}
