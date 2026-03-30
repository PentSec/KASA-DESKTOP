package gx;

import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.tplink.iot.view.quicksetup.base.c;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import ix.b;

/* JADX INFO: compiled from: BleOnboardingUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: gx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BleOnboardingUtils.java */
    static /* synthetic */ class C0509a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76784a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f76784a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76784a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76784a[EnumDeviceType.TAPO_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76784a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int a(String str) {
        return C0509a.f76784a[b.l(str).ordinal()] != 3 ? 1000 : 500;
    }

    public static int[] b(String str) {
        int i11 = C0509a.f76784a[b.l(str).ordinal()];
        if (i11 == 1 || i11 == 2) {
            return l.f(str);
        }
        if (i11 == 3 || i11 == 4) {
            return new int[]{c.t(str)};
        }
        return null;
    }

    @LayoutRes
    public static int c(String str) {
        int i11 = C0509a.f76784a[b.l(str).ordinal()];
        return (i11 == 1 || i11 == 2) ? R.layout.layout_ble_no_find_tips_switch : R.layout.layout_ble_no_find_tips_plug;
    }

    @LayoutRes
    public static int d(@Nullable String str, @Nullable String str2) {
        int i11 = C0509a.f76784a[b.m(str, str2).ordinal()];
        return (i11 == 1 || i11 == 2) ? R.layout.layout_softap_pairing_failed_tips_wifi_switch : R.layout.layout_ble_pairing_failed_tips_plug;
    }

    @LayoutRes
    public static int e(@Nullable String str) {
        int i11 = C0509a.f76784a[b.l(str).ordinal()];
        return R.layout.layout_ble_switch_reset_hint;
    }

    public static boolean f(String str) {
        if (str == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.EP25.equals(str);
    }
}
