package sx;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.g0;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: SubDeviceModelUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<SubDeviceModel> f89466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<SubDeviceModel> f89467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<SubDeviceModel> f89468c;

    /* JADX INFO: compiled from: SubDeviceModelUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f89469a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            f89469a = iArr;
            try {
                iArr[SubDeviceModel.SENSOR_T100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89469a[SubDeviceModel.SENSOR_T110.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89469a[SubDeviceModel.BUTTON_S200B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f89469a[SubDeviceModel.BUTTON_S200D.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f89469a[SubDeviceModel.SENSOR_T300.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f89469a[SubDeviceModel.SENSOR_T310.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f89469a[SubDeviceModel.SENSOR_T315.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f89469a[SubDeviceModel.SWITCH_S210.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f89469a[SubDeviceModel.SWITCH_S220.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f89469a[SubDeviceModel.CAMERA_C420.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f89469a[SubDeviceModel.CAMERA_C400.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f89469a[SubDeviceModel.CAMERA_DOORBELL_D230.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f89469a[SubDeviceModel.DOORBELL_D200.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    static {
        SubDeviceModel subDeviceModel = SubDeviceModel.SENSOR_T100;
        SubDeviceModel subDeviceModel2 = SubDeviceModel.SENSOR_T110;
        SubDeviceModel subDeviceModel3 = SubDeviceModel.BUTTON_S200B;
        SubDeviceModel subDeviceModel4 = SubDeviceModel.BUTTON_S200D;
        f89466a = Arrays.asList(subDeviceModel, subDeviceModel2, subDeviceModel3, subDeviceModel4);
        f89467b = Arrays.asList(subDeviceModel, subDeviceModel2, subDeviceModel3, subDeviceModel4);
        f89468c = Arrays.asList(subDeviceModel, subDeviceModel2, subDeviceModel3, subDeviceModel4);
    }

    @NonNull
    public static Bundle a(@Nullable String str) {
        Bundle bundle = new Bundle();
        bundle.putString("Arg.SubDeviceModel", str);
        return bundle;
    }

    @NonNull
    public static SubDeviceModel b(@Nullable Bundle bundle, @NonNull SubDeviceModel subDeviceModel) {
        SubDeviceModel subDeviceModelFromValue;
        return (bundle == null || (subDeviceModelFromValue = SubDeviceModel.fromValue(bundle.getString("Arg.SubDeviceModel"))) == SubDeviceModel.SENSOR_OTHER) ? subDeviceModel : subDeviceModelFromValue;
    }

    @DrawableRes
    public static int c(@NonNull String str) {
        EnumCountry enumCountryA = com.tplink.iot.view.quicksetup.base.f.a();
        str.hashCode();
        if (str.equals("S200D")) {
            return enumCountryA == EnumCountry.US ? R.drawable.s200d_category_new_us : R.drawable.s200d_category_new_eu;
        }
        return 2131235520;
    }

    @DrawableRes
    public static int d(@Nullable String str) {
        return TextUtils.isEmpty(str) ? R.mipmap.h100_animate : yc0.c.h(str) ? R.drawable.hub_h200_animate : str.equals(DeviceRegistry.Hub.KH100) ? R.drawable.ic_kasa_kh100 : R.mipmap.h100_animate;
    }

    @DrawableRes
    public static int e(@Nullable String str) {
        if (yc0.c.h(str)) {
            return 2131233070;
        }
        return R.mipmap.h100_animate_led_blue;
    }

    @DrawableRes
    public static int f(@NonNull SubDeviceModel subDeviceModel) {
        switch (a.f89469a[subDeviceModel.ordinal()]) {
            case 2:
                return R.mipmap.iot_sensor_t110_36;
            case 3:
                return R.mipmap.iot_button_s200b_36;
            case 4:
                return 2131234764;
            case 5:
                return R.mipmap.iot_sensor_t300_36;
            case 6:
                return R.mipmap.iot_sensor_t310_36;
            case 7:
                return R.mipmap.iot_sensor_t315_36;
            case 8:
                return R.mipmap.iot_switch_s210_36;
            case 9:
                return R.mipmap.iot_switch_36;
            case 10:
                return R.mipmap.icon_outlook_c420;
            case 11:
                return R.mipmap.icon_outlook_c400;
            case 12:
            case 13:
                return R.mipmap.icon_outlook_d230;
            default:
                return R.mipmap.iot_sensor_36;
        }
    }

    public static int g(SubDeviceModel subDeviceModel, @Nullable EnumCountry enumCountry) {
        if (enumCountry == null) {
            enumCountry = com.tplink.iot.view.quicksetup.base.f.a();
        }
        if (SubDeviceModel.SENSOR_T100 == subDeviceModel) {
            return R.drawable.ic_t100;
        }
        if (SubDeviceModel.SENSOR_T110 == subDeviceModel) {
            return R.drawable.ic_t110;
        }
        if (SubDeviceModel.SENSOR_T300 == subDeviceModel) {
            return R.drawable.ic_t300;
        }
        if (SubDeviceModel.SENSOR_T310 == subDeviceModel) {
            return R.drawable.ic_t310;
        }
        if (SubDeviceModel.SENSOR_T315 == subDeviceModel) {
            return R.drawable.ic_t315;
        }
        if (SubDeviceModel.SWITCH_S220 == subDeviceModel) {
            return R.mipmap.ic_fw_s220;
        }
        if (SubDeviceModel.BUTTON_S200B == subDeviceModel) {
            return R.drawable.ic_s200b;
        }
        if (SubDeviceModel.BUTTON_S200D == subDeviceModel) {
            return enumCountry == EnumCountry.US ? R.drawable.ic_s200d_us : R.drawable.ic_s200d_eu;
        }
        if (SubDeviceModel.SWITCH_S210 == subDeviceModel) {
            return R.mipmap.ic_fw_s210;
        }
        if (SubDeviceModel.TRV_E100 == subDeviceModel || SubDeviceModel.TRV_KE100 == subDeviceModel) {
            return R.drawable.trv_e100_animate;
        }
        return 2131235675;
    }

    public static boolean h(@NonNull SubDeviceModel subDeviceModel) {
        return f89466a.contains(subDeviceModel);
    }

    public static boolean i(@NonNull SubDeviceModel subDeviceModel) {
        return f89468c.contains(subDeviceModel);
    }

    public static boolean j(@NonNull SubDeviceModel subDeviceModel) {
        return f89467b.contains(subDeviceModel);
    }

    public static boolean k(SubDeviceModel subDeviceModel) {
        return subDeviceModel == SubDeviceModel.SENSOR_T100 || subDeviceModel == SubDeviceModel.SENSOR_T110 || subDeviceModel == SubDeviceModel.BUTTON_S200B || subDeviceModel == SubDeviceModel.BUTTON_S200D || subDeviceModel == SubDeviceModel.SENSOR_T310;
    }

    public static boolean l(SubDeviceModel subDeviceModel) {
        return subDeviceModel == SubDeviceModel.SENSOR_T300;
    }

    public static boolean m(SubDeviceModel subDeviceModel) {
        return subDeviceModel == SubDeviceModel.SENSOR_T315;
    }

    public static void n(@Nullable Activity activity, @NonNull SubDeviceModel subDeviceModel) {
        int i11 = a.f89469a[subDeviceModel.ordinal()];
        if (i11 == 1) {
            g0.f(activity, "u6Q5gHofMTU");
            return;
        }
        if (i11 == 2) {
            g0.f(activity, "X_kIQraOig8");
        } else if (i11 == 3 || i11 == 4) {
            g0.f(activity, "UZPXsXZQqNw");
        }
    }

    public static void o(@Nullable Activity activity, @NonNull SubDeviceModel subDeviceModel) {
        int i11 = a.f89469a[subDeviceModel.ordinal()];
        if (i11 == 1) {
            g0.f(activity, "fYaMAlFZSOs");
            return;
        }
        if (i11 == 2) {
            g0.f(activity, "VjRz3HtSBco");
        } else if (i11 == 3 || i11 == 4) {
            g0.f(activity, "tHhtZLPjWzs");
        }
    }

    public static void p(@Nullable Activity activity, @NonNull SubDeviceModel subDeviceModel) {
        int i11 = a.f89469a[subDeviceModel.ordinal()];
        if (i11 == 1) {
            g0.f(activity, "oap7fJJzHUc");
            return;
        }
        if (i11 == 2) {
            g0.f(activity, "P2D5ewe942A");
        } else if (i11 == 3 || i11 == 4) {
            g0.f(activity, "U97IRn9m7V0");
        }
    }
}
