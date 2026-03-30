package com.tplink.iot.Utils.iot;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity;
import com.tplink.iot.view.bulb.BulbDetailActivity;
import com.tplink.iot.view.colorbulb.ColorBulbDetailActivity;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;

/* JADX INFO: compiled from: BulbUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: com.tplink.iot.Utils.iot.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BulbUtils.java */
    static /* synthetic */ class C0361a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23457a;

        static {
            int[] iArr = new int[EnumBulbAvatarType.values().length];
            f23457a = iArr;
            try {
                iArr[EnumBulbAvatarType.BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23457a[EnumBulbAvatarType.TABLE_LAMP_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23457a[EnumBulbAvatarType.TABLE_LAMP_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23457a[EnumBulbAvatarType.TABLE_LAMP_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23457a[EnumBulbAvatarType.TABLE_LAMP_4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23457a[EnumBulbAvatarType.TABLE_LAMP_5.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23457a[EnumBulbAvatarType.FLOOR_LAMP_1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23457a[EnumBulbAvatarType.FLOOR_LAMP_2.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23457a[EnumBulbAvatarType.FLOOR_LAMP_3.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23457a[EnumBulbAvatarType.HANG_LAMP_1.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23457a[EnumBulbAvatarType.HANG_LAMP_2.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23457a[EnumBulbAvatarType.HANG_LAMP_3.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private static int a(@Nullable String str, int i11) {
        int i12 = i11 == 1 ? R.mipmap.iot_bulb_36 : i11 == 2 ? R.mipmap.iot_bulb_48 : R.mipmap.iot_bulb_70;
        if (k(str) || l(str)) {
            return i11 == 1 ? R.mipmap.iot_bulb_l610_36 : i11 == 2 ? R.mipmap.iot_bulb_l610_48 : R.mipmap.iot_bulb_l610_70;
        }
        return i12;
    }

    @DrawableRes
    public static int b(@Nullable String str) {
        return k(str) ? R.mipmap.bulb_animate_l610 : l(str) ? R.mipmap.bulb_animate_l630 : R.mipmap.bulb;
    }

    @DrawableRes
    public static int c(String str) {
        return TextUtils.isEmpty(str) ? R.mipmap.ic_fw_bulb_l510e : str.contains("L520") ? R.mipmap.ic_fw_l520 : str.contains("L530") ? R.mipmap.ic_fw_bulb_l530e : (str.contains("L610") || str.contains("TL31")) ? R.mipmap.ic_fw_bulb_l610 : (str.contains("L630") || str.contains("TL33")) ? R.mipmap.ic_fw_bulb_l630 : R.mipmap.ic_fw_bulb_l510e;
    }

    private static int d(EnumBulbAvatarType enumBulbAvatarType, @Nullable String str, int i11) {
        int i12;
        int iA = a(str, i11);
        if (enumBulbAvatarType == null) {
            return iA;
        }
        switch (C0361a.f23457a[enumBulbAvatarType.ordinal()]) {
            case 1:
                return a(str, i11);
            case 2:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_1_70 : R.mipmap.iot_table_lamp_1_48 : R.mipmap.iot_table_lamp_1_36;
                break;
            case 3:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_2_70 : R.mipmap.iot_table_lamp_2_48 : R.mipmap.iot_table_lamp_2_36;
                break;
            case 4:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_3_70 : R.mipmap.iot_table_lamp_3_48 : R.mipmap.iot_table_lamp_3_36;
                break;
            case 5:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_4_70 : R.mipmap.iot_table_lamp_4_48 : R.mipmap.iot_table_lamp_4_36;
                break;
            case 6:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_5_70 : R.mipmap.iot_table_lamp_5_48 : R.mipmap.iot_table_lamp_5_36;
                break;
            case 7:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_1_70 : R.mipmap.iot_floor_lamp_1_48 : R.mipmap.iot_floor_lamp_1_36;
                break;
            case 8:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_2_70 : R.mipmap.iot_floor_lamp_2_48 : R.mipmap.iot_floor_lamp_2_36;
                break;
            case 9:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_3_70 : R.mipmap.iot_floor_lamp_3_48 : R.mipmap.iot_floor_lamp_3_36;
                break;
            case 10:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_hang_lamp_1_70 : R.mipmap.iot_hang_lamp_1_48 : R.mipmap.iot_hang_lamp_1_36;
                break;
            case 11:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_hang_lamp_2_70 : R.mipmap.iot_hang_lamp_2_48 : R.mipmap.iot_hang_lamp_2_36;
                break;
            case 12:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_hang_lamp_3_70 : R.mipmap.iot_hang_lamp_3_48 : R.mipmap.iot_hang_lamp_3_36;
                break;
            default:
                return iA;
        }
        return i12;
    }

    public static int e(EnumBulbAvatarType enumBulbAvatarType, @Nullable String str) {
        return d(enumBulbAvatarType, str, 1);
    }

    public static int f(EnumBulbAvatarType enumBulbAvatarType, @Nullable String str) {
        return d(enumBulbAvatarType, str, 2);
    }

    public static int g(EnumBulbAvatarType enumBulbAvatarType, @Nullable String str) {
        return d(enumBulbAvatarType, str, 3);
    }

    public static int h(boolean z11) {
        if (z11) {
            return 0;
        }
        return Color.parseColor("#D4E2EE");
    }

    public static int i() {
        return -1275077491;
    }

    public static void j(Context context, String str) {
        if (jr.b.h(str)) {
            LightStripDetailActivity.Ei(context, str);
        } else if (so.a.f(str)) {
            ColorBulbDetailActivity.ai(context, str);
        } else {
            BulbDetailActivity.Eh(context, str);
        }
    }

    public static boolean k(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("L610") || str.contains("TL31");
    }

    public static boolean l(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("L630") || str.contains("TL33");
    }
}
