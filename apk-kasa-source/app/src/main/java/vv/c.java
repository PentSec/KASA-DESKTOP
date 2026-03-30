package vv;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libtapocameranetwork.bean.DeviceModel;

/* JADX INFO: compiled from: DeviceModelUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static String A(DeviceModel deviceModel) {
        return V(deviceModel) ? q.c(R.string.cmaera_onboarding_wired_reset_the_camera_tips_common, 10) : q.b(z(deviceModel));
    }

    public static int B(DeviceModel deviceModel) {
        if (J(deviceModel)) {
            return 2131232245;
        }
        return K(deviceModel) ? R.drawable.c200_reset_ts : L(deviceModel) ? R.drawable.c220_reset_ts : R.drawable.c310_reset_ts;
    }

    public static int C(DeviceModel deviceModel) {
        return E(deviceModel) ? R.drawable.complete_done_h200 : R.drawable.c310_complete;
    }

    @StringRes
    public static int D(DeviceModel deviceModel) {
        return E(deviceModel) ? R.string.camera_hub_obd_wired_no_found_if_problem_exists_reset_hint : R.string.camera_onboarding_wired_no_find_reset_v2;
    }

    public static boolean E(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_HUB_H200;
    }

    public static boolean F(DeviceModel deviceModel) {
        return P(deviceModel) || O(deviceModel) || S(deviceModel);
    }

    public static boolean G(DeviceModel deviceModel) {
        return J(deviceModel) || K(deviceModel) || M(deviceModel) || N(deviceModel) || Q(deviceModel) || P(deviceModel) || O(deviceModel) || S(deviceModel) || R(deviceModel);
    }

    private static boolean H(DeviceModel deviceModel, String str) {
        return !ac0.b.d(str) && str.startsWith("1.0") && (deviceModel == DeviceModel.CAMERA_C100 || deviceModel == DeviceModel.CAMERA_C200 || deviceModel == DeviceModel.CAMERA_TC60 || deviceModel == DeviceModel.CAMERA_TC70);
    }

    public static boolean I(DeviceModel deviceModel) {
        return S(deviceModel);
    }

    public static boolean J(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C100 || deviceModel == DeviceModel.CAMERA_TC60 || deviceModel == DeviceModel.CAMERA_C110;
    }

    public static boolean K(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C200 || deviceModel == DeviceModel.CAMERA_TC70 || deviceModel == DeviceModel.CAMERA_C210;
    }

    public static boolean L(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C225;
    }

    public static boolean M(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C310 || deviceModel == DeviceModel.CAMERA_TC65 || deviceModel == DeviceModel.CAMERA_C320WS;
    }

    public static boolean N(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C325WB;
    }

    public static boolean O(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C400;
    }

    public static boolean P(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C420;
    }

    public static boolean Q(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C500;
    }

    public static boolean R(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C720;
    }

    public static boolean S(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_DOORBELL_D230 || deviceModel == DeviceModel.CAMERA_DOORBELL_D200;
    }

    public static boolean T(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C325WB;
    }

    public static boolean U(DeviceModel deviceModel) {
        return DeviceModel.CAMERA_C310 == deviceModel || DeviceModel.CAMERA_C320WS == deviceModel || DeviceModel.CAMERA_C325WB == deviceModel || DeviceModel.CAMERA_TC65 == deviceModel || DeviceModel.CAMERA_HUB_H200 == deviceModel;
    }

    public static boolean V(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C310 || deviceModel == DeviceModel.CAMERA_C320WS || deviceModel == DeviceModel.CAMERA_TC65 || deviceModel == DeviceModel.CAMERA_C325WB;
    }

    public static int a(DeviceModel deviceModel) {
        if (J(deviceModel)) {
            return R.drawable.c100_complete;
        }
        if (K(deviceModel)) {
            return 2131232248;
        }
        return E(deviceModel) ? R.drawable.complete_done_h200 : L(deviceModel) ? R.drawable.c220_complete : Q(deviceModel) ? R.drawable.c500_complete : R(deviceModel) ? R.drawable.c720_complete : R.drawable.c310_complete;
    }

    public static int b(DeviceModel deviceModel) {
        return J(deviceModel) ? R.drawable.camera_cute_c100_48 : K(deviceModel) ? R.drawable.camera_cute_c200_48 : P(deviceModel) ? R.drawable.camera_cute_c420_48 : O(deviceModel) ? R.drawable.camera_cute_c400_48 : L(deviceModel) ? R.drawable.camera_cute_c220_48 : Q(deviceModel) ? R.drawable.camera_cute_c500_48 : R(deviceModel) ? R.drawable.camera_cute_c720_48 : S(deviceModel) ? R.drawable.camera_cute_d230_48 : R.drawable.camera_cute_c310_48;
    }

    public static int c(DeviceModel deviceModel) {
        return J(deviceModel) ? R.drawable.detect_offline_c100 : K(deviceModel) ? R.drawable.detect_offline_c200 : L(deviceModel) ? R.drawable.detect_offline_c220 : Q(deviceModel) ? R.drawable.detect_offline_c500 : R(deviceModel) ? R.drawable.detect_offline_c720 : R.drawable.detect_offline_c310;
    }

    @StringRes
    public static int d(DeviceModel deviceModel) {
        return R.string.onboarding_new_ipc_check_led_blinking;
    }

    @StringRes
    public static int e(DeviceModel deviceModel) {
        return R(deviceModel) ? R.string.camera_onboarding_check_light_c720 : R.string.camera_onboarding_check_light;
    }

    public static int f(DeviceModel deviceModel) {
        return J(deviceModel) ? R.drawable.check_camera_status_c100 : K(deviceModel) ? R.drawable.check_camera_status : E(deviceModel) ? R.drawable.check_hub_status_h200 : L(deviceModel) ? R.drawable.check_camera_status_c220 : Q(deviceModel) ? R.drawable.check_camera_status_c500 : R(deviceModel) ? R.drawable.check_camera_status_c720 : T(deviceModel) ? R.drawable.check_camera_status_c325 : R.drawable.check_camera_status_c310;
    }

    @StringRes
    public static int g(DeviceModel deviceModel) {
        return R(deviceModel) ? R.string.subg_qs_check_led_title : R.string.onboarding_new_ipc_power_up_and_check_led;
    }

    public static int h(DeviceModel deviceModel) {
        return E(deviceModel) ? R.drawable.connect_router_h200 : T(deviceModel) ? R.drawable.connect_router_c325 : R.drawable.c310_connect_router;
    }

    public static int i(DeviceModel deviceModel) {
        if (J(deviceModel)) {
            return 2131232241;
        }
        if (K(deviceModel)) {
            return 2131232282;
        }
        if (E(deviceModel)) {
            return R.drawable.hub_h200_animate;
        }
        if (L(deviceModel)) {
            return R.drawable.camera_c220_animate;
        }
        if (Q(deviceModel)) {
            return R.drawable.camera_c500_animate;
        }
        if (R(deviceModel)) {
            return R.drawable.camera_c720_animate;
        }
        return 2131232284;
    }

    public static int j(DeviceModel deviceModel) {
        if (J(deviceModel)) {
            return 2131232244;
        }
        if (K(deviceModel)) {
            return 2131232249;
        }
        if (E(deviceModel)) {
            return R.drawable.h200_list;
        }
        if (P(deviceModel)) {
            return R.drawable.c420_list;
        }
        if (O(deviceModel)) {
            return R.drawable.c400_list;
        }
        if (L(deviceModel)) {
            return R.drawable.c220_list;
        }
        if (Q(deviceModel)) {
            return R.drawable.c500_list;
        }
        if (R(deviceModel)) {
            return R.drawable.c720_list;
        }
        if (S(deviceModel)) {
            return R.drawable.d230_list;
        }
        return 2131232258;
    }

    @DrawableRes
    public static int k(DeviceModel deviceModel) {
        if (E(deviceModel)) {
            return 2131233072;
        }
        if (Q(deviceModel)) {
            return R.drawable.c500_ssid_connect;
        }
        return 2131232308;
    }

    public static String l(DeviceModel deviceModel) {
        return E(deviceModel) ? "Tapo_Hub_XXXX" : "Tapo_Cam_XXXX";
    }

    public static int m(DeviceModel deviceModel) {
        if (J(deviceModel) || K(deviceModel) || E(deviceModel) || F(deviceModel)) {
            return R.string.no_sd_card_page_content_h200_c420;
        }
        L(deviceModel);
        return R.string.no_sd_card_page_content_h200_c420;
    }

    public static int n(DeviceModel deviceModel, String str) {
        return H(deviceModel, str) ? R.string.offline_troubleshooting_led_blink_green_slowly : R.string.offline_troubleshooting_led_blink_red_slowly;
    }

    @ColorRes
    public static int o(DeviceModel deviceModel, String str) {
        return H(deviceModel, str) ? R.color.led_green : R.color.led_red;
    }

    public static int p(DeviceModel deviceModel, String str) {
        return H(deviceModel, str) ? R.string.offline_troubleshooting_led_green : R.string.offline_troubleshooting_led_green_or_amber;
    }

    public static int q(DeviceModel deviceModel, String str) {
        return H(deviceModel, str) ? R.string.camera_onboarding_pair_failed_hint1 : R.string.camera_onboarding_pair_failed_hint1_new_led;
    }

    public static int r(DeviceModel deviceModel, String str) {
        return H(deviceModel, str) ? R.string.camera_onboarding_pair_failed_hint3_v2 : R.string.camera_onboarding_pair_failed_hint3_new_led;
    }

    public static int s(DeviceModel deviceModel, String str, boolean z11) {
        return H(deviceModel, str) ? z11 ? R.string.camera_onboarding_pair_failed_hint2_v2 : R.string.camera_onboarding_pair_failed_wpa3 : z11 ? R.string.camera_onboarding_pair_failed_hint2_v3 : R.string.camera_onboarding_pair_failed_wpa3_c310;
    }

    public static int t(DeviceModel deviceModel) {
        return J(deviceModel) ? R.drawable.reset_camera_c100 : K(deviceModel) ? R.drawable.reset_camera : E(deviceModel) ? R.drawable.reset_h200 : L(deviceModel) ? R.drawable.reset_camera_c220 : Q(deviceModel) ? R.drawable.reset_camera_c500 : R(deviceModel) ? R.drawable.reset_camera_c720 : T(deviceModel) ? R.drawable.reset_camera_c325 : R.drawable.reset_camera_c310;
    }

    @StringRes
    public static int u(DeviceModel deviceModel) {
        return R.string.led_red;
    }

    public static int v(DeviceModel deviceModel) {
        if (DeviceModel.CAMERA_C110 == deviceModel || DeviceModel.CAMERA_C210 == deviceModel || DeviceModel.CAMERA_C320WS == deviceModel || DeviceModel.CAMERA_C325WB == deviceModel || E(deviceModel) || F(deviceModel) || L(deviceModel)) {
            return 256;
        }
        return (Q(deviceModel) || R(deviceModel)) ? 512 : 128;
    }

    public static int w(DeviceModel deviceModel) {
        return J(deviceModel) ? R.drawable.sd_c100 : K(deviceModel) ? R.drawable.sd_c200 : (E(deviceModel) || F(deviceModel)) ? R.drawable.sd_h200 : L(deviceModel) ? R.drawable.sd_c220 : Q(deviceModel) ? R.drawable.sd_c500 : R(deviceModel) ? R.drawable.sd_c720 : R.drawable.sd_c310;
    }

    @StringRes
    public static int x(DeviceModel deviceModel) {
        return I(deviceModel) ? R.string.sub_camera_doorbell_sd_card_via_hub_hint : R.string.sub_camera_sd_card_via_hub_hint;
    }

    @StringRes
    public static int y(DeviceModel deviceModel) {
        return I(deviceModel) ? R.string.onboarding_sub_camera_doorbell_sd_card_hint_tip : R.string.onboarding_sub_camera_sd_card_hint_tip;
    }

    public static int z(DeviceModel deviceModel) {
        return (J(deviceModel) || R(deviceModel)) ? R.string.onboarding_new_ipc_reset_the_camera_tips : K(deviceModel) ? R.string.camera_onboarding_c100_reset : E(deviceModel) ? R.string.camera_hub_obd_reset_hint_V2 : L(deviceModel) ? R.string.camera_onboarding_c100_reset : R.string.cmaera_onboarding_wired_reset_the_camera_tips;
    }
}
