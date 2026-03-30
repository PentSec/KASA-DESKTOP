package com.tplink.iot.view.quicksetup.base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: WiFiSwitchQuickSetupResUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class l {
    @SuppressLint({"SupportAnnotationUsage"})
    public static String a(@Nullable String str) {
        return o(str) ? "lottie/installguide/dimmer/ble/install_guide_check_wifi_animation.json" : (!p(str) && n(str)) ? "lottie/installguide/fan/install_guide_check_wifi_led_light.json" : "lottie/installguide/smartswitch/ble/install_guide_check_wifi_led_light.json";
    }

    @SuppressLint({"SupportAnnotationUsage"})
    public static String b(@Nullable String str) {
        return o(str) ? "lottie/installguide/dimmer/ble/install_guide_check_wifi_animation.json" : (!p(str) && n(str)) ? "lottie/installguide/fan/install_guide_check_wifi_led_light.json" : "lottie/installguide/smartswitch/ble/install_guide_check_wifi_led_light.json";
    }

    @DrawableRes
    public static int c(@Nullable String str) {
        return m.i() ? o(str) ? R.drawable.check_status_switch_ks225 : R.drawable.check_status_switch_ks205 : o(str) ? R.drawable.check_status_switch_s500d : R.drawable.check_status_switch_s500;
    }

    @DrawableRes
    public static int d(@Nullable String str) {
        return o(str) ? 2131235529 : 2131235525;
    }

    public static int[] e(String str) {
        return o(str) ? new int[]{2131235530} : new int[]{2131235526};
    }

    public static int[] f(@Nullable String str) {
        return o(str) ? new int[]{2131235530, 2131235531} : new int[]{2131235526, 2131235527};
    }

    public static int[] g(@Nullable String str) {
        return o(str) ? new int[]{2131235530, 2131235531} : new int[]{2131235526, 2131235527};
    }

    @SuppressLint({"SupportAnnotationUsage"})
    public static String h(@Nullable String str) {
        return o(str) ? "lottie/installguide/dimmer/ble/install_guide_reset_device_animation.json" : (!p(str) && n(str)) ? "lottie/installguide/fan/install_guide_reset_device_animation.json" : "lottie/installguide/smartswitch/ble/reset_smart_switch.json";
    }

    @DrawableRes
    public static int i(@Nullable String str) {
        return m.i() ? o(str) ? R.drawable.reset_switch_ks225 : R.drawable.reset_switch_ks205 : o(str) ? R.drawable.reset_switch_s500d : R.drawable.reset_switch_s500;
    }

    @SuppressLint({"SupportAnnotationUsage"})
    public static String j(@Nullable String str) {
        return o(str) ? "lottie/installguide/dimmer/ble/install_guide_reset_device_animation.json" : (!p(str) && n(str)) ? "lottie/installguide/fan/install_guide_reset_device_animation.json" : "lottie/installguide/smartswitch/ble/reset_smart_switch.json";
    }

    @DrawableRes
    public static int k(@Nullable String str) {
        return m.i() ? o(str) ? R.drawable.complete_qs_done_switch_ks225 : n(str) ? R.drawable.complete_qs_done_switch_ks240 : R.drawable.complete_qs_done_switch_ks205 : o(str) ? R.drawable.complete_qs_done_switch_s500d : R.drawable.complete_qs_done_switch_s500;
    }

    @DrawableRes
    public static int l(@Nullable String str) {
        return m.i() ? o(str) ? R.drawable.complete_qs_fail_switch_ks225 : n(str) ? R.drawable.complete_qs_fail_switch_ks240 : R.drawable.complete_qs_fail_switch_ks205 : o(str) ? 2131232639 : 2131232638;
    }

    @DrawableRes
    public static int m(@Nullable String str) {
        return m.i() ? o(str) ? R.drawable.complete_qs_update_switch_ks225 : n(str) ? R.drawable.complete_qs_update_switch_ks240 : R.drawable.complete_qs_update_switch_ks205 : o(str) ? R.drawable.complete_qs_update_switch_s500d : R.drawable.complete_qs_update_switch_s500;
    }

    public static boolean n(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(DeviceRegistry.SmartPlug.KS240);
    }

    public static boolean o(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("S500D") || str.contains("S505D") || str.contains(DeviceRegistry.SmartPlug.KS225) || str.contains(DeviceRegistry.SmartPlug.HS220);
    }

    public static boolean p(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("S500") || str.contains("S505") || str.contains(DeviceRegistry.SmartPlug.KS205) || str.contains(DeviceRegistry.SmartPlug.HS200);
    }

    public static void q(@NonNull Context context, @Nullable View view) {
        String string = context.getString(R.string.offline_troubleshooting_reset);
        w0.f(view, context.getString(R.string.offline_troubleshooting_press_and_hold_reset_button_to_reset_hint, string, 5), string, ContextCompat.getColor(context, R.color.common_iot_red));
    }
}
