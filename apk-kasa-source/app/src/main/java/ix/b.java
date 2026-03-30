package ix;

import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.c;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.bulb.utils.EnumOnboardingType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SoftApOnboardingUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: compiled from: SoftApOnboardingUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f79631a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f79631a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_HUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f79631a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @StringRes
    public static int a(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                return jr.b.i(str) ? R.string.light_strip_obd_not_orange_and_green : R.string.quicksetup_first_introduce_btn_bottom_content;
            case 2:
            case 3:
                return c.e1(str);
            case 4:
            case 5:
                return yc0.c.z(str) ? R.string.quicksetup_led_not_blinking_white_and_red : R.string.quicksetup_led_not_blinking_orange_and_green;
            case 6:
            case 7:
                return R.string.hub_qs_led_not_blink_orange_and_blue;
            default:
                return R.string.quicksetup_first_introduce_btn_bottom_content;
        }
    }

    @StringRes
    public static int b(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                if (jr.b.i(str)) {
                    return R.string.quicksetup_first_introduce_btn_content;
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return yc0.c.z(str) ? R.string.quicksetup_first_introduce_btn_white_and_red : R.string.quicksetup_first_introduce_btn_content;
            case 6:
            case 7:
                return R.string.onboarding_check_led_already_orange_blue;
            default:
                return R.string.common_next;
        }
        return c.d1(str);
    }

    @DrawableRes
    public static int c(String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return i11 != 1 ? (i11 == 4 || i11 == 5) ? l.c(str) : (i11 == 6 || i11 == 7) ? R.drawable.check_hub_status_h100 : R.mipmap.bulb_power_up_off : jr.b.i(str) ? R.drawable.check_status_light_strip : R.mipmap.bulb_power_up_off;
    }

    public static String d(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                return jr.b.j(str) ? AppContext.f64084c.getString(R.string.light_strip_obd_guide_desc_l920) : jr.b.g(str) ? AppContext.f64084c.getString(R.string.light_strip_obd_guide_desc_l900) : AppContext.f64084c.getString(R.string.qs_bulb_introduce_second_content_v2);
            case 2:
            case 3:
                return AppContext.f64084c.getString(c.f1(str));
            case 4:
            case 5:
                if (yc0.c.z(str)) {
                    return AppContext.f64084c.getString(R.string.onboarding_check_wifi_switch_led_blink_white_and_red);
                }
                if (!yc0.c.C(str)) {
                    return AppContext.f64084c.getString(R.string.onboarding_check_wifi_switch_led_blink_orange_and_green);
                }
                AppContext appContext = AppContext.f64084c;
                return appContext.getString(R.string.device_check_led_light_msg, appContext.getString(R.string.smart_dimmer));
            case 6:
            case 7:
                return AppContext.f64084c.getString(R.string.onboarding_check_led_blink_orange_and_blue);
            default:
                return AppContext.f64084c.getString(R.string.qs_bulb_introduce_second_content_v2);
        }
    }

    public static String e(String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return i11 != 1 ? (i11 == 4 || i11 == 5) ? AppContext.f64084c.getString(R.string.offline_troubleshooting_press_and_hold_reset_button_to_reset_hint) : (i11 == 6 || i11 == 7) ? AppContext.f64084c.getString(R.string.onboarding_reset_hub_hint_V3, 5) : AppContext.f64084c.getString(R.string.qs_bulb_introduce_second_content_v2) : jr.b.j(str) ? AppContext.f64084c.getString(R.string.light_strip_obd_reset_hint_l920) : jr.b.g(str) ? AppContext.f64084c.getString(R.string.light_strip_obd_reset_hint_l900) : AppContext.f64084c.getString(R.string.light_strip_obd_reset_hint_l900);
    }

    @DrawableRes
    public static int f(String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return i11 != 1 ? (i11 == 4 || i11 == 5) ? l.i(str) : (i11 == 6 || i11 == 7) ? R.drawable.reset_hub_h100 : R.mipmap.bulb_configuration_off : jr.b.i(str) ? R.drawable.reset_light_strip : R.drawable.reset_hub_h100;
    }

    @StringRes
    public static int g(String str) {
        return (a.f79631a[l(str).ordinal()] == 1 && jr.b.i(str)) ? R.string.light_strip_obd_reset_title : R.string.camera_onboarding_reset_tapo;
    }

    public static String h(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                if (!jr.b.i(str)) {
                }
                break;
        }
        return AppContext.f64084c.getString(R.string.quicksetup_keep_phone_close_device);
    }

    @StringRes
    public static int i(String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? R.string.quicksetup_first_introduce_title : (i11 == 4 || i11 == 5) ? R.string.subg_qs_check_led_title : R.string.onboarding_new_ipc_power_up_and_check_led : jr.b.i(str) ? R.string.light_strip_obd_guide_title : R.string.onboarding_new_ipc_power_up_and_check_led;
    }

    @StringRes
    public static int j(@Nullable String str, @Nullable String str2) {
        switch (a.f79631a[m(str, str2).ordinal()]) {
            case 1:
                if (jr.b.i(str2)) {
                }
                break;
        }
        return R.string.smart_bulb;
    }

    public static int k(@Nullable String str, @Nullable String str2) {
        switch (a.f79631a[m(str, str2).ordinal()]) {
            case 1:
                return jr.b.i(str2) ? R.mipmap.light_strip_anim_white : com.tplink.iot.Utils.iot.a.b(str2);
            case 2:
            case 3:
                return c.i(str2);
            case 4:
            case 5:
                return l.d(str2);
            case 6:
            case 7:
                return R.mipmap.h100_animate;
            default:
                return R.mipmap.bulb;
        }
    }

    public static EnumDeviceType l(String str) {
        return q.j(str);
    }

    public static EnumDeviceType m(@Nullable String str, @Nullable String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        return enumDeviceTypeFromType == EnumDeviceType.UNKNOWN ? l(str2) : enumDeviceTypeFromType;
    }

    public static List<String> n(@Nullable String str, @Nullable String str2) {
        EnumDeviceType enumDeviceTypeM = m(str, str2);
        ArrayList arrayList = new ArrayList();
        switch (a.f79631a[enumDeviceTypeM.ordinal()]) {
            case 1:
                boolean zI = jr.b.i(str2);
                int i11 = 0;
                if (zI) {
                    EnumLightStripAvatarType[] enumLightStripAvatarTypeArrValues = EnumLightStripAvatarType.values();
                    int length = enumLightStripAvatarTypeArrValues.length;
                    while (i11 < length) {
                        arrayList.add(enumLightStripAvatarTypeArrValues[i11].getValue());
                        i11++;
                    }
                } else {
                    EnumBulbAvatarType[] enumBulbAvatarTypeArrValues = EnumBulbAvatarType.values();
                    int length2 = enumBulbAvatarTypeArrValues.length;
                    while (i11 < length2) {
                        arrayList.add(enumBulbAvatarTypeArrValues[i11].getName());
                        i11++;
                    }
                }
                return arrayList;
            case 2:
            case 3:
                if (z.n(str2)) {
                    Iterator<EnumIoTAvatarType> it = EnumIoTAvatarType.getCommonPlugAvatarValues().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getName());
                    }
                } else if (wq.c.e(str2)) {
                    arrayList.addAll(wq.c.c(str2));
                } else {
                    for (EnumIoTAvatarType enumIoTAvatarType : EnumIoTAvatarType.getCommonPlugAvatarValues()) {
                        if (!n0.b() || !"P105".equals(str2) || n0.e(enumIoTAvatarType)) {
                            arrayList.add(enumIoTAvatarType.getName());
                        }
                    }
                }
                return arrayList;
            case 4:
            case 5:
                arrayList.addAll(com.tplink.iot.devices.wifiswitch.utils.a.d(str2));
                return arrayList;
            case 6:
                arrayList.addAll(EnumHubAvatarType.getIoTHubAvatarNames());
                return arrayList;
            case 7:
                arrayList.addAll(EnumKasaHubAvatarType.getKasaIoTHubAvatarNames());
                return arrayList;
            default:
                Iterator<EnumIoTAvatarType> it2 = EnumIoTAvatarType.getCommonPlugAvatarValues().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getName());
                }
                return arrayList;
        }
    }

    public static List<String> o(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ArrayList arrayList = new ArrayList();
        if (z(str2)) {
            EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(str3);
            if (EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN == enumIoTCategoryFromString) {
                arrayList.addAll(EnumSwitchAvatarType.getKS240FanAvatarValues());
                return arrayList;
            }
            if (EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER == enumIoTCategoryFromString) {
                arrayList.addAll(EnumSwitchAvatarType.getS500DAvatarValues());
                return arrayList;
            }
        }
        return n(str, str2);
    }

    public static int p(@Nullable String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return (i11 == 6 || i11 == 7) ? 500 : 1000;
    }

    public static int[] q(@Nullable String str, @Nullable String str2) {
        switch (a.f79631a[m(str, str2).ordinal()]) {
            case 1:
                if (jr.b.i(str2)) {
                    return new int[]{R.mipmap.light_strip_anim_green};
                }
                return null;
            case 2:
            case 3:
                return new int[]{c.t(str2)};
            case 4:
            case 5:
                return l.e(str2);
            case 6:
            case 7:
                return new int[]{R.mipmap.h100_animate_led_blue};
            default:
                return null;
        }
    }

    public static int[] r(@Nullable String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                if (jr.b.i(str)) {
                    return new int[]{R.mipmap.light_strip_anim_green, R.mipmap.light_strip_anim_orange};
                }
                return null;
            case 2:
            case 3:
                return new int[]{c.t(str), c.k(str)};
            case 4:
            case 5:
                return l.f(str);
            case 6:
            case 7:
                return new int[]{R.mipmap.h100_animate_led_orange};
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int[] s(@Nullable String str, @Nullable String str2) {
        switch (a.f79631a[m(str, str2).ordinal()]) {
            case 1:
                if (jr.b.i(str2)) {
                    return new int[]{R.mipmap.light_strip_anim_green, R.mipmap.light_strip_anim_orange};
                }
                return null;
            case 2:
            case 3:
                if ("P115".equals(str2)) {
                    return null;
                }
                return new int[]{c.t(str2), c.k(str2)};
            case 4:
            case 5:
                return l.g(str2);
            case 6:
            case 7:
                return new int[]{R.mipmap.h100_animate_led_orange, R.mipmap.h100_animate_led_blue};
            default:
                return null;
        }
    }

    @LayoutRes
    public static int t(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                if (jr.b.i(str)) {
                }
                break;
        }
        return R.layout.layout_softap_no_find_tips_bulb;
    }

    @LayoutRes
    public static int u(@Nullable String str, @Nullable String str2) {
        switch (a.f79631a[m(str, str2).ordinal()]) {
            case 1:
                if (jr.b.i(str2)) {
                }
                break;
        }
        return R.layout.layout_softap_pairing_failed_tips_bulb;
    }

    @LayoutRes
    public static int v(@Nullable String str) {
        int i11 = a.f79631a[l(str).ordinal()];
        return (i11 == 4 || i11 == 5) ? R.layout.layout_softap_switch_reset_hint : R.layout.layout_softap_common_reset_hint;
    }

    @Deprecated
    public static EnumOnboardingType w(@Nullable String str, @Nullable String str2) {
        EnumDeviceType enumDeviceTypeM = m(str, str2);
        EnumOnboardingType enumOnboardingType = EnumOnboardingType.BULB_SOFT_AP;
        switch (a.f79631a[enumDeviceTypeM.ordinal()]) {
            case 2:
            case 3:
                return EnumOnboardingType.PLUG_SOFT_AP;
            case 4:
            case 5:
                return EnumOnboardingType.SWITCH_SOFT_AP;
            case 6:
            case 7:
                return EnumOnboardingType.HUB_SOFT_AP;
            default:
                return enumOnboardingType;
        }
    }

    public static int x(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                return jr.b.i(str) ? R.mipmap.light_strip_ssid_connect : R.mipmap.bulb_ssid_connect;
            case 2:
            case 3:
                return R.mipmap.plug_ssid_connect;
            case 4:
            case 5:
                return R.drawable.switch_ssid_connect;
            case 6:
            case 7:
                return 2131233072;
            default:
                return R.mipmap.bulb_ssid_connect;
        }
    }

    public static String y(String str) {
        switch (a.f79631a[l(str).ordinal()]) {
            case 1:
                if (jr.b.i(str)) {
                }
                break;
        }
        return "Tapo_Bulb_XXXX";
    }

    public static boolean z(String str) {
        return l(str) == EnumDeviceType.TAPO_SWITCH || l(str) == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH;
    }
}
