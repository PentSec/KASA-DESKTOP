package com.tplink.iot.view.quicksetup.base;

import androidx.annotation.NonNull;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: QuickSetupResUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f55560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f55561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f55562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f55563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f55564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f55565f;

    /* JADX INFO: compiled from: QuickSetupResUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55566a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f55566a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55566a[EnumDeviceType.TAPO_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55566a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55566a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55566a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f55560a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f55561b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f55562c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        f55563d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        f55564e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        f55565f = arrayList6;
        arrayList.add("US");
        arrayList.add("CA");
        arrayList.add("MX");
        arrayList.add("TW");
        arrayList.add("TH");
        arrayList.add("PH");
        arrayList2.add("GB");
        arrayList2.add("HK");
        arrayList2.add("SG");
        arrayList2.add("MY");
        arrayList3.add("FR");
        arrayList3.add("PL");
        arrayList3.add("CZ");
        arrayList3.add("SK");
        arrayList4.add("JP");
        arrayList5.add("AU");
        arrayList5.add("NZ");
        arrayList6.add("IT");
    }

    @NonNull
    public static EnumCountry a() {
        Locale locale = Locale.getDefault();
        return locale == null ? EnumCountry.EU : f55560a.contains(locale.getCountry()) ? EnumCountry.US : f55561b.contains(locale.getCountry()) ? EnumCountry.UK : f55562c.contains(locale.getCountry()) ? EnumCountry.FR : f55563d.contains(locale.getCountry()) ? EnumCountry.JP : f55564e.contains(locale.getCountry()) ? EnumCountry.AU : f55565f.contains(locale.getCountry()) ? EnumCountry.IT : EnumCountry.EU;
    }

    public static int b(EnumDeviceType enumDeviceType, String str) {
        if (enumDeviceType == null) {
            return c.b0(str);
        }
        int i11 = a.f55566a[enumDeviceType.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? R.mipmap.complete_qs_update_fail_hub : (i11 == 4 || i11 == 5) ? l.l(str) : c.b0(str) : jr.b.i(str) ? R.mipmap.complete_qs_update_fail_light_strip : com.tplink.iot.view.quicksetup.base.a.g(str);
    }

    public static int c(EnumDeviceType enumDeviceType, String str) {
        if (enumDeviceType == null) {
            return c.j0(str);
        }
        int i11 = a.f55566a[enumDeviceType.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? R.mipmap.complete_qs_update_hub : (i11 == 4 || i11 == 5) ? l.m(str) : c.j0(str) : jr.b.i(str) ? R.mipmap.complete_qs_update_light_strip : com.tplink.iot.view.quicksetup.base.a.h(str);
    }

    public static int d(EnumDeviceType enumDeviceType, String str) {
        if (enumDeviceType == null) {
            return c.I(str);
        }
        int i11 = a.f55566a[enumDeviceType.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? R.mipmap.complete_qs_done_hub : (i11 == 4 || i11 == 5) ? l.k(str) : c.I(str) : jr.b.i(str) ? R.mipmap.complete_qs_done_light_strip : com.tplink.iot.view.quicksetup.base.a.f(str);
    }

    public static int e(EnumDeviceType enumDeviceType, String str) {
        if (enumDeviceType == null) {
            return c.I(str);
        }
        int i11 = a.f55566a[enumDeviceType.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? R.mipmap.complete_qs_done_hub : (i11 == 4 || i11 == 5) ? l.k(str) : c.I(str) : jr.b.i(str) ? R.mipmap.complete_qs_done_light_strip : com.tplink.iot.view.quicksetup.base.a.f(str);
    }

    public static int f(int i11) {
        return i11 >= 3 ? R.mipmap.wifi_3 : i11 == 2 ? R.mipmap.wifi_2 : R.mipmap.wifi_1;
    }
}
