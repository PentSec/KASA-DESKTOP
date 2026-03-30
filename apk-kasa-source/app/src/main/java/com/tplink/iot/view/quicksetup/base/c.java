package com.tplink.iot.view.quicksetup.base;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.Utils.iot.r;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.q;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: PlugQuickSetupResUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: compiled from: PlugQuickSetupResUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55536a;

        static {
            int[] iArr = new int[EnumCountry.values().length];
            f55536a = iArr;
            try {
                iArr[EnumCountry.FR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55536a[EnumCountry.JP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55536a[EnumCountry.UK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55536a[EnumCountry.US.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55536a[EnumCountry.AU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55536a[EnumCountry.IT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55536a[EnumCountry.EU.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static int A() {
        return m.i() ? R.drawable.plug_update_p125_us_kasa_style : R.mipmap.plug_update_p125_us;
    }

    public static int A0(String str) {
        return TextUtils.isEmpty(str) ? B0() : G1(str) ? R.drawable.ic_kp125m_orange : H1(str) ? C0() : I1(str) ? I0() : J1(str) ? D0() : K1(str) ? E0() : L1(str) ? F0() : M1(str) ? G0() : N1(str) ? H0() : B0();
    }

    private static int A1() {
        return m.i() ? R.drawable.plug_reset_led_orange_p125_us_kasa_style : R.mipmap.plug_reset_led_orange_p125_us;
    }

    private static int B() {
        return R.mipmap.plug_update_p135_us;
    }

    private static int B0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.led_orange_eu : R.mipmap.led_orange_au : R.mipmap.led_orange_usa : R.mipmap.led_orange_uk : R.mipmap.led_orange_jp : R.mipmap.led_orange_fr;
    }

    private static int B1() {
        return R.mipmap.plug_led_orange_p135_us;
    }

    private static int C() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_update_p300_eu;
    }

    private static int C0() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.led_p105_us_orange_kasa_style : R.drawable.plug_led_orange_p105_it_kasa_style : R.drawable.led_orange_uk_kasa_style : R.drawable.led_p105_jp_orange_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 3 ? i12 != 6 ? R.mipmap.led_p105_orange : R.mipmap.plug_led_orange_p105_it : R.mipmap.led_orange_uk;
    }

    private static int C1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_orange_p300_eu;
    }

    private static int D() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_update_p306_eu;
    }

    private static int D0() {
        return m.i() ? R.drawable.plug_led_orange_p125_us_kasa_style : R.mipmap.plug_led_orange_p125_us;
    }

    private static int D1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.reset_p306_orange;
    }

    private static int E() {
        return R.drawable.ic_update_ep40m;
    }

    private static int E0() {
        return R.mipmap.plug_led_orange_p135_us;
    }

    private static int E1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_reset_led_pink_p115_eu;
    }

    public static int F(String str) {
        EnumCountry enumCountryA = f.a();
        if (H1(str)) {
            if (enumCountryA == EnumCountry.IT) {
                return R.string.led_blue;
            }
        } else {
            if (I1(str) || J1(str)) {
                return R.string.led_blue;
            }
            if (!K1(str) && (L1(str) || M1(str))) {
                return R.string.led_white;
            }
        }
        return R.string.led_green;
    }

    private static int F0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_orange_p300_eu;
    }

    private static int F1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.reset_p306_white;
    }

    public static int G(String str) {
        EnumCountry enumCountryA = f.a();
        if (H1(str)) {
            return enumCountryA == EnumCountry.IT ? R.string.quicksetup_solid_blue : R.string.quicksetup_solid_green;
        }
        if (J1(str)) {
            return R.string.quicksetup_solid_blue;
        }
        K1(str);
        return R.string.quicksetup_solid_green;
    }

    private static int G0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_led_orange_p306;
    }

    public static boolean G1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(DeviceRegistry.SmartPlug.KP125M) || str.contains(DeviceRegistry.SmartPlug.EP25);
    }

    public static int H(String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? R.string.quicksetup_not_solid_blue : R.string.quicksetup_not_solid_green : (J1(str) || K1(str)) ? R.string.quicksetup_not_solid_blue : R.string.quicksetup_not_solid_green;
    }

    private static int H0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.ic_orange_ep40m;
    }

    public static boolean H1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P105") || str.contains("TP10");
    }

    public static int I(String str) {
        return TextUtils.isEmpty(str) ? a() : G1(str) ? R.drawable.ic_kp125m_complete : H1(str) ? b() : I1(str) ? c() : J1(str) ? d() : K1(str) ? e() : L1(str) ? f() : M1(str) ? g() : N1(str) ? h() : a();
    }

    private static int I0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_pink_p115_eu;
    }

    public static boolean I1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P115");
    }

    private static int J() {
        return K(f.a());
    }

    private static int J0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_white_p300_eu;
    }

    public static boolean J1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P125") || str.contains(DeviceRegistry.SmartPlug.KP125M) || str.contains(DeviceRegistry.SmartPlug.EP25) || str.contains("P125M");
    }

    private static int K(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_animate_p115_eu;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_animate_p115_eu;
    }

    private static int K0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_led_white_p306;
    }

    public static boolean K1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P135");
    }

    private static int L() {
        return m.i() ? N(f.a()) : M(f.a());
    }

    public static int L0(String str) {
        return TextUtils.isEmpty(str) ? M0() : G1(str) ? R.drawable.ic_kp125m_led_error : H1(str) ? N0() : L1(str) ? g0() : M1(str) ? h0() : N1(str) ? i0() : M0();
    }

    public static boolean L1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P300");
    }

    private static int M(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_animate_p125_us;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_animate_p125_us;
    }

    private static int M0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.plug_error_led_eu : R.mipmap.plug_error_led_au : R.mipmap.plug_error_led_us : R.mipmap.plug_error_led_uk : R.mipmap.plug_error_led_jp : R.mipmap.plug_error_led_fr;
    }

    public static boolean M1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P306");
    }

    private static int N(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.drawable.plug_animate_p125_us_kasa_style;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.drawable.plug_animate_p125_us_kasa_style;
    }

    private static int N0() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.p105_error_led_us_kasa_style : R.drawable.plug_reset_led_none_p105_it_kasa_style : R.drawable.plug_error_led_uk_kasa_style : R.drawable.p105_error_led_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 2 ? i12 != 3 ? i12 != 6 ? R.mipmap.p105_error_led_us : R.mipmap.plug_reset_led_blue_p105_it : R.mipmap.plug_error_led_uk : R.mipmap.p105_error_led_jp;
    }

    public static boolean N1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("P400M") || str.contains(DeviceRegistry.SmartPlug.EP40M);
    }

    private static int O() {
        return P(f.a());
    }

    public static int O0(String str) {
        return TextUtils.isEmpty(str) ? o1() : G1(str) ? R.drawable.ic_kp125m_reset_blue : H1(str) ? p1() : I1(str) ? k1() : J1(str) ? l1() : K1(str) ? m1() : L1(str) ? n1() : M1(str) ? F1() : N1(str) ? P0() : o1();
    }

    public static boolean O1(@Nullable String str) {
        String strH = r.h(str);
        f.a();
        return (yc0.c.u(strH) || "TP10".equals(strH) || "P306".equals(strH) || DeviceRegistry.SmartPlug.EP25.equals(strH)) ? false : true;
    }

    private static int P(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_animate_p135_us;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_animate_p135_us;
    }

    private static int P0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.ic_led_green_reset_ep40m;
    }

    public static boolean P1(@Nullable String str) {
        String strH = r.h(str);
        f.a();
        return yc0.c.y(strH);
    }

    private static int Q() {
        return R(f.a());
    }

    public static int Q0(String str) {
        return TextUtils.isEmpty(str) ? q1() : G1(str) ? R.drawable.ic_kp125m_reset : H1(str) ? r1() : I1(str) ? s1() : J1(str) ? t1() : K1(str) ? u1() : L1(str) ? v1() : M1(str) ? w1() : N1(str) ? x1() : q1();
    }

    private static int R(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_animate_p300_eu;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_animate_p300_eu;
    }

    public static int R0(String str) {
        return TextUtils.isEmpty(str) ? y1() : G1(str) ? R.drawable.ic_kp125m_reset_orange : H1(str) ? z1() : I1(str) ? E1() : J1(str) ? A1() : K1(str) ? B1() : L1(str) ? C1() : M1(str) ? D1() : N1(str) ? S0() : y1();
    }

    private static int S() {
        return T(f.a());
    }

    private static int S0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.ic_led_orange_reset_ep40m;
    }

    private static int T(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.drawable.plug_animate_p306_eu;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.drawable.plug_animate_p306_eu;
    }

    private static int T0(@NonNull EnumCountry enumCountry) {
        int i11 = a.f55536a[enumCountry.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.plug_select_eu_new : R.mipmap.plug_select_au_new : R.mipmap.plug_select_us_new : R.mipmap.plug_select_uk_new : R.mipmap.plug_select_jp_new : R.mipmap.plug_select_fr_new;
    }

    private static int U() {
        return V(f.a());
    }

    public static int U0(String str) {
        return V0(str, f.a());
    }

    private static int V(EnumCountry enumCountry) {
        return R.drawable.icon_ep40m;
    }

    public static int V0(String str, @NonNull EnumCountry enumCountry) {
        return TextUtils.isEmpty(str) ? T0(enumCountry) : H1(str) ? W0(enumCountry) : I1(str) ? X0(enumCountry) : J1(str) ? Y0(enumCountry) : K1(str) ? Z0(enumCountry) : L1(str) ? a1(enumCountry) : M1(str) ? b1(enumCountry) : N1(str) ? c1(enumCountry) : T0(enumCountry);
    }

    private static int W() {
        return X(f.a());
    }

    private static int W0(@NonNull EnumCountry enumCountry) {
        int i11 = a.f55536a[enumCountry.ordinal()];
        return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.mipmap.plug_p105_select_us : R.mipmap.plug_category_new_p105_it : R.mipmap.plug_category_new_p105_uk : R.mipmap.plug_p105_select_jp;
    }

    private static int X(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_eu;
        }
        if (m.i()) {
            int i11 = a.f55536a[enumCountry.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.drawable.ic_p100_eu_on : R.drawable.ic_p100_au_on : R.drawable.ic_p105_us_2_on : R.drawable.ic_p100_uk_on : R.drawable.ic_p100_jp_on : R.drawable.ic_p100_fr_on;
        }
        int i12 = a.f55536a[enumCountry.ordinal()];
        return i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? i12 != 5 ? R.mipmap.plug_eu : R.mipmap.plug_au : R.mipmap.plug_us : R.mipmap.plug_uk : R.mipmap.plug_jp : R.mipmap.plug_fr;
    }

    private static int X0(@NonNull EnumCountry enumCountry) {
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_category_new_p115_eu;
    }

    private static int Y() {
        return m.i() ? a0(f.a()) : Z(f.a());
    }

    private static int Y0(@NonNull EnumCountry enumCountry) {
        return R.mipmap.plug_category_new_p125_us;
    }

    private static int Z(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.mipmap.plug_p105_us;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.mipmap.plug_p105_us : R.mipmap.plug_animate_p105_it : R.mipmap.plug_uk : R.mipmap.plug_p105_jp;
    }

    private static int Z0(@NonNull EnumCountry enumCountry) {
        return R.mipmap.plug_category_new_p135_us;
    }

    private static int a() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.complete_plug_done_eu : R.mipmap.complete_plug_done_au : R.mipmap.complete_plug_done_us : R.mipmap.complete_plug_done_uk : R.mipmap.complete_plug_done_jp : R.mipmap.complete_plug_done_fr;
    }

    private static int a0(EnumCountry enumCountry) {
        if (enumCountry == null) {
            return R.drawable.plug_p105_us_kasa_style;
        }
        int i11 = a.f55536a[enumCountry.ordinal()];
        return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.plug_p105_us_kasa_style : R.drawable.plug_animate_p105_it_kasa_style : R.drawable.ic_p100_uk_on : R.drawable.plug_p105_jp_kasa_style;
    }

    private static int a1(@NonNull EnumCountry enumCountry) {
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_category_new_p300_eu;
    }

    private static int b() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.complete_p105_done_us_kasa_style : R.drawable.plug_done_p105_it_kasa_style : R.drawable.complete_plug_done_uk_kasa_style : R.drawable.complete_p105_done_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 2 ? i12 != 3 ? i12 != 6 ? R.mipmap.complete_p105_done_us : R.mipmap.plug_done_p105_it : R.mipmap.complete_plug_done_uk : R.mipmap.complete_p105_done_jp;
    }

    public static int b0(String str) {
        return TextUtils.isEmpty(str) ? j0(str) : G1(str) ? R.drawable.ic_kp125m_failed : H1(str) ? c0() : I1(str) ? d0() : J1(str) ? e0() : K1(str) ? f0() : L1(str) ? g0() : M1(str) ? h0() : N1(str) ? i0() : j0(str);
    }

    private static int b1(EnumCountry enumCountry) {
        int i11 = a.f55536a[enumCountry.ordinal()];
        return R.mipmap.plug_category_new_p306_eu;
    }

    private static int c() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_done_p115_eu;
    }

    private static int c0() {
        return f.a() == EnumCountry.IT ? m.i() ? R.drawable.plug_fail_p105_it_kasa_style : R.mipmap.plug_fail_p105_it : y();
    }

    private static int c1(@NonNull EnumCountry enumCountry) {
        return R.mipmap.plug_category_new_p400_eu;
    }

    private static int d() {
        return m.i() ? R.drawable.plug_done_p125_us_kasa_style : R.mipmap.plug_done_p125_us;
    }

    private static int d0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_fail_p115_eu;
    }

    public static int d1(String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? R.string.onboarding_check_led_already_orange_blue : R.string.quicksetup_first_introduce_btn_content : I1(str) ? R.string.quicksetup_first_introduce_btn_pink_and_blue : J1(str) ? R.string.onboarding_check_led_already_orange_blue : K1(str) ? R.string.quicksetup_first_introduce_btn_content : (L1(str) || M1(str)) ? R.string.quicksetup_first_introduce_btn_white_and_orange : R.string.quicksetup_first_introduce_btn_content;
    }

    private static int e() {
        return R.mipmap.plug_done_p135_us;
    }

    private static int e0() {
        return m.i() ? R.drawable.plug_fail_p125_us_kasa_style : R.mipmap.plug_fail_p125_us;
    }

    public static int e1(String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? R.string.hub_qs_led_not_blink_orange_and_blue : R.string.quicksetup_led_not_blinking_orange_and_green : I1(str) ? R.string.quicksetup_led_not_blinking_pink_and_blue : J1(str) ? R.string.hub_qs_led_not_blink_orange_and_blue : K1(str) ? R.string.quicksetup_led_not_blinking_orange_and_green : (L1(str) || M1(str)) ? R.string.quicksetup_led_not_blinking_white_and_orange : R.string.quicksetup_led_not_blinking_orange_and_green;
    }

    private static int f() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_done_p300_eu;
    }

    private static int f0() {
        return R.mipmap.plug_fail_p135_us;
    }

    public static int f1(String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? R.string.quicksetup_first_introduce_content_orange_and_blue : R.string.quicksetup_first_introduce_content_new : I1(str) ? R.string.quicksetup_first_introduce_content_pink_and_blue : J1(str) ? R.string.quicksetup_first_introduce_content_orange_and_blue : K1(str) ? R.string.quicksetup_first_introduce_content_new : (L1(str) || M1(str)) ? R.string.quicksetup_first_introduce_content_white_and_orange : G1(str) ? R.string.quicksetup_first_introduce_content_orange_and_blue : R.string.quicksetup_first_introduce_content_new;
    }

    private static int g() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_done_p306_eu;
    }

    private static int g0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_fail_p300_eu;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String g1(java.lang.String r4) {
        /*
            com.tplink.iot.view.quicksetup.base.EnumCountry r0 = com.tplink.iot.view.quicksetup.base.f.a()
            boolean r1 = H1(r4)
            r2 = 2131957025(0x7f131521, float:1.9550622E38)
            r3 = 2131957026(0x7f131522, float:1.9550624E38)
            if (r1 == 0) goto L15
            com.tplink.iot.view.quicksetup.base.EnumCountry r4 = com.tplink.iot.view.quicksetup.base.EnumCountry.IT
            if (r0 != r4) goto L3a
            goto L3f
        L15:
            boolean r0 = I1(r4)
            if (r0 == 0) goto L1f
            r2 = 2131957027(0x7f131523, float:1.9550626E38)
            goto L3f
        L1f:
            boolean r0 = J1(r4)
            if (r0 == 0) goto L26
            goto L3f
        L26:
            boolean r0 = K1(r4)
            if (r0 == 0) goto L2d
            goto L3a
        L2d:
            boolean r0 = L1(r4)
            if (r0 != 0) goto L3c
            boolean r4 = M1(r4)
            if (r4 == 0) goto L3a
            goto L3c
        L3a:
            r2 = r3
            goto L3f
        L3c:
            r2 = 2131957035(0x7f13152b, float:1.9550643E38)
        L3f:
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r0 = 0
            java.lang.String r1 = com.tplink.libbaseui.base.utils.q.b(r2)
            r4[r0] = r1
            r0 = 2131955146(0x7f130dca, float:1.9546811E38)
            java.lang.String r4 = com.tplink.libbaseui.base.utils.q.c(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.base.c.g1(java.lang.String):java.lang.String");
    }

    private static int h() {
        return R.drawable.ic_complete_ep40m;
    }

    private static int h0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_fail_p306_eu;
    }

    public static String h1(Context context, String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_orange_and_blue_do) : context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_orange_do) : I1(str) ? context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_pink_and_blue_do) : J1(str) ? context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_orange_and_blue_do) : K1(str) ? context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_orange_do) : L1(str) ? context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_white_and_orange_do) : M1(str) ? context.getString(R.string.quicksetup_first_introduce_p306_not_blinking, 5) : N1(str) ? context.getString(R.string.quicksetup_first_introduce_p400_not_blinking, 5) : context.getString(R.string.quicksetup_first_introduce_content_help_blink_not_orange_do);
    }

    public static int i(String str) {
        return TextUtils.isEmpty(str) ? W() : H1(str) ? Y() : I1(str) ? J() : J1(str) ? L() : K1(str) ? O() : L1(str) ? Q() : M1(str) ? S() : N1(str) ? U() : W();
    }

    private static int i0() {
        return R.drawable.ic_failed_ep40m;
    }

    public static String i1(String str) {
        return q.c(R.string.led_if_the_led_is_blinking, q.b(F(str)));
    }

    private static int j() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.plug_green_eu : R.mipmap.plug_green_au : R.mipmap.plug_green_us : R.mipmap.plug_green_uk : R.mipmap.plug_green_jp : R.mipmap.plug_green_fr;
    }

    public static int j0(String str) {
        return TextUtils.isEmpty(str) ? x() : G1(str) ? R.drawable.ic_kp125m_update : H1(str) ? y() : I1(str) ? z() : J1(str) ? A() : K1(str) ? B() : L1(str) ? C() : M1(str) ? D() : N1(str) ? E() : x();
    }

    public static int j1(String str) {
        return H1(str) ? f.a() == EnumCountry.IT ? R.string.quicksetup_first_introduce_content_help_blink_not_blue : R.string.quicksetup_first_introduce_content_help_blink_not_green : (I1(str) || J1(str)) ? R.string.quicksetup_first_introduce_content_help_blink_not_blue : K1(str) ? R.string.quicksetup_first_introduce_content_help_blink_not_green : (L1(str) || M1(str)) ? R.string.quicksetup_first_introduce_content_help_blink_not_white : R.string.quicksetup_first_introduce_content_help_blink_not_green;
    }

    public static int k(String str) {
        if (TextUtils.isEmpty(str)) {
            return j();
        }
        if (G1(str)) {
            return R.drawable.ic_kp125m_blue;
        }
        if (H1(str)) {
            return l();
        }
        if (I1(str)) {
            return m();
        }
        if (J1(str)) {
            return n();
        }
        if (K1(str)) {
            return o();
        }
        if (!L1(str)) {
            if (L1(str)) {
                return p();
            }
            if (M1(str)) {
                return q();
            }
            if (N1(str)) {
                return r();
            }
        }
        return j();
    }

    private static int k0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_blue_p115_eu;
    }

    private static int k1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_reset_led_blue_p115_eu;
    }

    private static int l() {
        int i11 = a.f55536a[f.a().ordinal()];
        if (i11 == 3) {
            return R.mipmap.plug_green_uk;
        }
        if (i11 != 6) {
            return R.mipmap.p105_green;
        }
        return 0;
    }

    private static int l0() {
        return m.i() ? R.drawable.plug_led_blue_p125_us_kasa_style : R.mipmap.plug_led_blue_p125_us;
    }

    private static int l1() {
        return m.i() ? R.drawable.plug_reset_led_blue_p125_us_kasa_style : R.mipmap.plug_reset_led_blue_p125_us;
    }

    private static int m() {
        return R.mipmap.plug_animate_p115_eu;
    }

    private static int m0() {
        return R.mipmap.plug_led_blue_p135_us;
    }

    private static int m1() {
        return R.mipmap.plug_led_blue_p135_us;
    }

    private static int n() {
        return m.i() ? R.drawable.plug_animate_p125_us_kasa_style : R.mipmap.plug_animate_p125_us;
    }

    public static int n0(String str) {
        return TextUtils.isEmpty(str) ? o0() : G1(str) ? R.drawable.ic_kp125m_blue : H1(str) ? p0() : I1(str) ? k0() : J1(str) ? l0() : K1(str) ? m0() : L1(str) ? J0() : M1(str) ? K0() : N1(str) ? q0() : o0();
    }

    private static int n1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_white_p300_eu;
    }

    private static int o() {
        return R.mipmap.plug_animate_p135_us;
    }

    private static int o0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.led_green_eu : R.mipmap.led_green_au : R.mipmap.led_green_usa : R.mipmap.led_green_uk : R.mipmap.led_green_jp : R.mipmap.led_green_fr;
    }

    private static int o1() {
        EnumCountry enumCountryA = f.a();
        if (enumCountryA == null) {
            return R.mipmap.reset_green_eu;
        }
        int i11 = a.f55536a[enumCountryA.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.reset_green_eu : R.mipmap.reset_green_au : R.mipmap.reset_green_usa : R.mipmap.reset_green_uk : R.mipmap.reset_green_jp : R.mipmap.reset_green_fr;
    }

    private static int p() {
        return 0;
    }

    private static int p0() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.led_p105_us_green_kasa_style : R.drawable.plug_led_blue_p105_it_kasa_style : R.drawable.led_green_uk_kasa_style : R.drawable.led_p105_jp_green_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 3 ? i12 != 6 ? R.mipmap.led_p105_green : R.mipmap.plug_led_blue_p105_it : R.mipmap.led_green_uk;
    }

    private static int p1() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.led_p105_green_kasa_style : R.drawable.plug_reset_led_blue_p105_it_kasa_style : R.drawable.reset_green_uk_kasa_style : R.drawable.plug_reset_led_green_p105_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 3 ? i12 != 6 ? R.mipmap.reset_p105_green : R.mipmap.plug_reset_led_blue_p105_it : R.mipmap.reset_green_uk;
    }

    private static int q() {
        return 0;
    }

    private static int q0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.ic_green_ep40m;
    }

    private static int q1() {
        EnumCountry enumCountryA = f.a();
        if (enumCountryA == null) {
            return R.mipmap.reset_eu;
        }
        int i11 = a.f55536a[enumCountryA.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.reset_eu : R.mipmap.reset_au : R.mipmap.reset_usa : R.mipmap.reset_uk : R.mipmap.reset_jp : R.mipmap.reset_fr;
    }

    private static int r() {
        return 0;
    }

    private static int r0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.led_eu : R.mipmap.led_au : R.mipmap.led_us : R.mipmap.led_uk : R.mipmap.led_jp : R.mipmap.led_fr;
    }

    private static int r1() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            if (enumCountryA == null) {
                return R.drawable.reset_p105_us_kasa_style;
            }
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.reset_p105_us_kasa_style : R.drawable.plug_reset_led_none_p105_it_kasa_style : R.drawable.reset_uk_kasa_style : R.drawable.reset_p105_jp_kasa_style;
        }
        if (enumCountryA == null) {
            return R.mipmap.reset_p105_us;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 2 ? i12 != 3 ? i12 != 6 ? R.mipmap.reset_p105_us : R.mipmap.plug_reset_led_none_p105_it : R.mipmap.reset_uk : R.mipmap.reset_p105_jp;
    }

    private static int s() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.plug_orange_eu : R.mipmap.plug_orange_au : R.mipmap.plug_orange_us : R.mipmap.plug_orange_uk : R.mipmap.plug_orange_jp : R.mipmap.plug_orange_fr;
    }

    public static int s0(String str) {
        return TextUtils.isEmpty(str) ? r0() : G1(str) ? R.drawable.ic_kp125m_none : H1(str) ? t0() : I1(str) ? u0() : J1(str) ? v0() : K1(str) ? w0() : L1(str) ? x0() : M1(str) ? y0() : N1(str) ? z0() : r0();
    }

    private static int s1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_reset_led_pink_p115_eu;
    }

    public static int t(String str) {
        return TextUtils.isEmpty(str) ? s() : G1(str) ? R.drawable.ic_kp125m_orange : H1(str) ? u() : I1(str) ? v() : J1(str) ? n() : K1(str) ? w() : L1(str) ? p() : M1(str) ? q() : N1(str) ? r() : s();
    }

    private static int t0() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.led_p105_us_kasa_style : R.drawable.plug_led_none_p105_it_kasa_style : R.drawable.led_uk_kasa_style : R.drawable.led_p105_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 2 ? i12 != 3 ? i12 != 6 ? R.mipmap.led_p105_us : R.mipmap.plug_led_none_p105_it : R.mipmap.led_uk : R.mipmap.led_p105_jp;
    }

    private static int t1() {
        return m.i() ? R.drawable.plug_reset_led_none_p125_us_kasa_style : R.mipmap.plug_reset_led_none_p125_us;
    }

    private static int u() {
        int i11 = a.f55536a[f.a().ordinal()];
        if (i11 == 3) {
            return R.mipmap.plug_orange_uk;
        }
        if (i11 != 6) {
            return R.mipmap.p105_orange;
        }
        return 0;
    }

    private static int u0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_none_p115_eu;
    }

    private static int u1() {
        return R.mipmap.plug_led_none_p135_us;
    }

    private static int v() {
        return R.mipmap.plug_animate_p115_eu;
    }

    private static int v0() {
        return m.i() ? R.drawable.plug_led_none_p125_us_kasa_style : R.mipmap.plug_led_none_p125_us;
    }

    private static int v1() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_none_p300_eu;
    }

    private static int w() {
        return 0;
    }

    private static int w0() {
        return R.mipmap.plug_led_none_p135_us;
    }

    private static int w1() {
        return 0;
    }

    private static int x() {
        int i11 = a.f55536a[f.a().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.complete_plug_update_eu : R.mipmap.complete_plug_update_au : R.mipmap.complete_plug_update_us : R.mipmap.complete_plug_update_uk : R.mipmap.complete_plug_update_jp : R.mipmap.complete_plug_update_fr;
    }

    private static int x0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_led_none_p300_eu;
    }

    private static int x1() {
        return 0;
    }

    private static int y() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.complete_p105_update_us_kasa_style : R.drawable.plug_update_p105_it_kasa_style : R.drawable.complete_plug_update_uk_kasa_style : R.drawable.complete_p105_update_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 2 ? i12 != 3 ? i12 != 6 ? R.mipmap.complete_p105_update_us : R.mipmap.plug_update_p105_it : R.mipmap.complete_plug_update_uk : R.mipmap.complete_p105_update_jp;
    }

    private static int y0() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.drawable.plug_led_white_p306;
    }

    private static int y1() {
        EnumCountry enumCountryA = f.a();
        if (enumCountryA == null) {
            return R.mipmap.reset_orange_eu;
        }
        int i11 = a.f55536a[enumCountryA.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? R.mipmap.reset_orange_eu : R.mipmap.reset_orange_au : R.mipmap.reset_orange_usa : R.mipmap.reset_orange_uk : R.mipmap.reset_orange_jp : R.mipmap.reset_orange_fr;
    }

    private static int z() {
        int i11 = a.f55536a[f.a().ordinal()];
        return R.mipmap.plug_update_p115_eu;
    }

    private static int z0() {
        return R.drawable.ic_led_none_ep40m;
    }

    private static int z1() {
        EnumCountry enumCountryA = f.a();
        if (m.i()) {
            int i11 = a.f55536a[enumCountryA.ordinal()];
            return i11 != 2 ? i11 != 3 ? i11 != 6 ? R.drawable.led_p105_orange_kasa_style : R.drawable.plug_reset_led_orange_p105_it_kasa_style : R.drawable.reset_orange_uk_kasa_style : R.drawable.plug_reset_led_orange_p105_jp_kasa_style;
        }
        int i12 = a.f55536a[enumCountryA.ordinal()];
        return i12 != 3 ? i12 != 6 ? R.mipmap.reset_p105_orange : R.mipmap.plug_reset_led_orange_p105_it : R.mipmap.reset_orange_uk;
    }
}
