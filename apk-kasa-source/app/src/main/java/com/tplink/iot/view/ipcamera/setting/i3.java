package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.annotation.DrawableRes;
import com.tplink.kasa_android.R;
import java.util.Locale;

/* JADX INFO: compiled from: DeviceAvatarUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f54413a = {R.string.onBoarding_set_location_baby_room, R.string.onBoarding_set_location_balcony, R.string.onBoarding_set_location_bathroom, R.string.onBoarding_set_location_bedroom, R.string.onBoarding_set_location_cat_tree, R.string.onBoarding_set_location_coat_room, R.string.onBoarding_set_location_dining_room, R.string.onBoarding_set_location_dog_house, R.string.onBoarding_set_location_entrance, R.string.onBoarding_set_location_fireplace, R.string.onBoarding_set_location_garage, R.string.onBoarding_set_location_gym, R.string.onBoarding_set_location_home, R.string.onBoarding_set_location_kitchen, R.string.onBoarding_set_location_living_room, R.string.onBoarding_set_location_office, R.string.onBoarding_set_location_outdoor, R.string.onBoarding_set_location_safe, R.string.onBoarding_set_location_shop, R.string.onBoarding_set_location_study, R.string.onBoarding_set_location_swimming_pool, R.string.onBoarding_set_location_warehouse, R.string.onBoarding_set_location_window, R.string.icon_c100_like, R.string.icon_c200_like, R.string.icon_c300_like, R.string.icon_c420_like, R.string.icon_c400_like, R.string.icon_d230_like, R.string.icon_c500_like, R.string.icon_c720_like};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f54414b = {R.mipmap.baby, R.mipmap.tree, R.mipmap.bathroom, R.mipmap.bed, R.mipmap.cat_tree, R.mipmap.coat_room, R.mipmap.dining_room, R.mipmap.dog_house, R.mipmap.entrance, R.mipmap.fireplace, R.mipmap.garage, R.mipmap.gym, R.mipmap.iot_house_36, R.mipmap.kitchen, R.mipmap.living_room, R.mipmap.office, R.mipmap.outdoor, R.mipmap.safe, R.mipmap.shop, R.mipmap.study, R.mipmap.swimming_pool, R.mipmap.warehouse, R.mipmap.window, R.mipmap.icon_outlook_c100, R.mipmap.icon_outlook_c200, R.mipmap.icon_outlook_c310, R.mipmap.icon_outlook_c420, R.mipmap.icon_outlook_c400, R.mipmap.icon_outlook_d230, R.mipmap.icon_outlook_c500, R.mipmap.icon_outlook_c720};

    @DrawableRes
    public static int a(Context context, String str) {
        int i11;
        e(context);
        int length = f54413a.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i11 = R.mipmap.iot_house_36;
                break;
            }
            if (str.equals(context.getString(f54413a[i12]))) {
                i11 = f54414b[i12];
                break;
            }
            i12++;
        }
        d(context);
        return i11;
    }

    public static String b(Context context, int i11) {
        e(context);
        String string = context.getString(f54413a[i11]);
        d(context);
        return string;
    }

    public static String c(Context context, String str, boolean z11) {
        if (!z11) {
            return str;
        }
        e(context);
        int length = f54413a.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (context.getString(f54413a[i11]).equals(str)) {
                break;
            }
            i11++;
        }
        d(context);
        return i11 != -1 ? context.getString(f54413a[i11]) : str;
    }

    public static void d(Context context) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(Locale.getDefault());
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public static void e(Context context) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(Locale.ENGLISH);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
