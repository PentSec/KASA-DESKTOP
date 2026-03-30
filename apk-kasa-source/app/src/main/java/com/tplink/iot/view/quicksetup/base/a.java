package com.tplink.iot.view.quicksetup.base;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: BulbQuickSetupResUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    @DrawableRes
    public static int a(@Nullable String str) {
        return i(str) ? R.drawable.bulb_configuration_off_l610 : R.mipmap.bulb_configuration_off;
    }

    @DrawableRes
    public static int b(@Nullable String str) {
        return i(str) ? R.drawable.bulb_configuration_on_l610 : R.mipmap.bulb_configuration_on;
    }

    @DrawableRes
    public static int c(@Nullable String str) {
        return i(str) ? R.drawable.bulb_install_l610 : R.mipmap.bulb_install;
    }

    @DrawableRes
    public static int d(@Nullable String str) {
        return i(str) ? R.drawable.bulb_power_up_off_l610 : R.mipmap.bulb_power_up_off;
    }

    @DrawableRes
    public static int e(@Nullable String str) {
        return i(str) ? R.drawable.bulb_power_up_on_l610 : R.mipmap.bulb_power_up_on;
    }

    @DrawableRes
    public static int f(@Nullable String str) {
        return i(str) ? R.drawable.complete_bulb_l610 : R.mipmap.complete_qs_done_bulb;
    }

    @DrawableRes
    public static int g(@Nullable String str) {
        return i(str) ? R.drawable.complete_update_fail_bulb_l610 : R.mipmap.complete_qs_update_fail_bulb;
    }

    @DrawableRes
    public static int h(@Nullable String str) {
        return i(str) ? R.drawable.complete_update_bulb_l610 : R.mipmap.complete_qs_update_bulb;
    }

    public static boolean i(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("L610") || str.contains("L630") || str.contains("TL31") || str.contains("TL33");
    }
}
