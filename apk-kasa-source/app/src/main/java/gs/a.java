package gs;

import androidx.annotation.LayoutRes;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: compiled from: KasaSoftApOnboardingUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: gs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaSoftApOnboardingUtils.java */
    static /* synthetic */ class C0508a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76760a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f76760a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @LayoutRes
    public static int a(String str) {
        int i11 = C0508a.f76760a[ix.b.l(str).ordinal()];
        return R.layout.layout_softap_no_find_tips_kasa_hub;
    }

    @LayoutRes
    public static int b(String str) {
        int i11 = C0508a.f76760a[ix.b.l(str).ordinal()];
        return R.layout.layout_softap_pairing_failed_tips_kasa_hub;
    }

    public static int c(String str) {
        int i11 = C0508a.f76760a[ix.b.l(str).ordinal()];
        return R.drawable.kasa_hub_ssid_connect;
    }
}
