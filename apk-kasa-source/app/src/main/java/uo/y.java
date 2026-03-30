package uo;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libutility.enumerate.EnumDeviceType;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGOnboardingFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b-\u001a\u0017\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0082\u0004\u001a\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010\u0018\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0019\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010\u001a\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u001b\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010\u001c\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u001d\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010\u001e\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u001f\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010 \u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010!\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010\"\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010#\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010$\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010%\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010&\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010'\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010(\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010)\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010*\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010+\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010,\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010-\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u0010.\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010/\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u00100\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00101\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u00102\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00103\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a$\u00104\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a$\u00105\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00106\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u001a\u0010\u00107\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00108\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00109\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010:\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010;\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010<\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010=\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010>\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010?\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010@\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010A\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¨\u0006B"}, d2 = {"", "", "value", "Lf00/d;", "d0", "model", "Lpf0/j;", ExifInterface.LATITUDE_SOUTH, "a", "J", "L", "P", "K", "O", "N", "M", "Q", "R", "type", "deviceIdMD5", "v", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGViewModel;", "subGViewModel", "u", "z", "y", "x", "w", "p", "o", "n", "m", "l", "k", "h", "g", "D", "C", "F", ExifInterface.LONGITUDE_EAST, "f", "e", "t", "s", "r", "q", "I", "H", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "d", "c", "G", "j", "i", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "U", ExifInterface.GPS_DIRECTION_TRUE, "b", "c0", "b0", "X", "Y", "Z", "a0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class y {
    public static final void A(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        B((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void B(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_install_guide", s.a(str, str2, str3));
    }

    public static final void C(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        D((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void D(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_save_device_info_failed", s.a(str, str2, str3));
    }

    public static final void E(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        F((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void F(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_save_device_info_succeed", s.a(str, str2, str3));
    }

    public static final void G(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quick_setup_select_sub_device", s.a(str, str2, str3));
    }

    public static final void H(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        I((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void I(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_succeed", s.a(str, str2, str3));
    }

    public static final void J(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_click_led_is_off", d0("model", str));
    }

    public static final void K(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_click_more_help", d0("model", str));
    }

    public static final void L(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_click_watch_video", d0("model", str));
    }

    public static final void M(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_device_click_confirm_led_status", d0("model", str));
    }

    public static final void N(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_more_help_click_contact_us", d0("model", str));
    }

    public static final void O(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_more_help_click_watch_video", d0("model", str));
    }

    public static final void P(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_reset_remove_cover_click_next", d0("model", str));
    }

    public static final void Q(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_searching_device", d0("model", str));
    }

    public static final void R(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_searching_device_failed", d0("model", str));
    }

    public static final void S(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_select_hub", d0("model", str));
    }

    public static final void T(String str) {
        f00.c.i("sub1g_onboarding", "switch_click_led_not_blinking", d0("model", str));
    }

    public static final void U(String str) {
        f00.c.i("sub1g_onboarding", "switch_enter_enable_pairing_mode", d0("model", str));
    }

    public static final void V(String str) {
        f00.c.i("sub1g_onboarding", "switch_enter_power_up_device", d0("model", str));
    }

    public static final void W(String str) {
        f00.c.i("sub1g_onboarding", "switch_enter_remove_cover", d0("model", str));
    }

    public static final void X(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_complete", d0("model", str));
    }

    public static final void Y(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_need_help", d0("model", str));
    }

    public static final void Z(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_need_technical_support", d0("model", str));
    }

    public static final void a(String str) {
        f00.c.i("sub1g_onboarding", "sub1g_enter_check_led_status", d0("model", str));
    }

    public static final void a0(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_power_on_value", d0("model", str));
    }

    public static final void b(String str) {
        f00.c.i("sub1g_onboarding", "trv_enter_install_guide", d0("model", str));
    }

    public static final void b0(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_guide_already_installed", d0("model", str));
    }

    public static final void c(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        d((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void c0(String str) {
        f00.c.i("sub1g_onboarding", "trv_install_guide_start_install", d0("model", str));
    }

    public static final void d(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quick_setup_add_sub_device", s.a(str, str2, str3));
    }

    private static final EventValuePair d0(String str, Object obj) {
        return new EventValuePair(str, obj);
    }

    public static final void e(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        f((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void f(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_check_firmware", s.a(str, str2, str3));
    }

    public static final void g(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        h((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void h(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_click_save", s.a(str, str2, str3));
    }

    public static final void i(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        j((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void j(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_done_for_now", s.a(str, str2, str3));
    }

    public static final void k(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        l((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void l(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quick_setup_icon", s.a(str, str2, str3));
    }

    public static final void m(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        n((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void n(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quick_setup_location", s.a(str, str2, str3));
    }

    public static final void o(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        p((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void p(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quick_setup_nickname", s.a(str, str2, str3));
    }

    public static final void q(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        r((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void r(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_firmware_update_failed", s.a(str, str2, str3));
    }

    public static final void s(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        t((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void t(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "quicksetup_firmware_update_succeed", s.a(str, str2, str3));
    }

    public static final void u(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        v((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void v(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_inherit_begin", s.a(str, str2, str3));
    }

    public static final void w(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        x((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void x(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_inherit_click_discard", s.a(str, str2, str3));
    }

    public static final void y(SubGViewModel subGViewModel) {
        SubDeviceModel subDeviceModelJ0;
        EnumDeviceType enumDeviceTypeK0;
        z((subGViewModel == null || (enumDeviceTypeK0 = subGViewModel.K0()) == null) ? null : enumDeviceTypeK0.getDeviceType(), (subGViewModel == null || (subDeviceModelJ0 = subGViewModel.J0()) == null) ? null : subDeviceModelJ0.value(), subGViewModel != null ? subGViewModel.F0() : null);
    }

    public static final void z(String str, String str2, String str3) {
        f00.c.i("sub1g_onboarding", "sub1g_quick_setup_inherit_click_keep", s.a(str, str2, str3));
    }
}
