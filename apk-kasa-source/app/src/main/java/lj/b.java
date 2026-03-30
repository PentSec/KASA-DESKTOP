package lj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.installguide.CheckBLEDeviceLEDBlinkFragment;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartBLEDimmerInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f81968b;

    private Fragment h(Context context) {
        return CheckBLEDeviceLEDBlinkFragment.de(new b.C0802b().f0(context.getString(p.check_led_light_title)).c0(context.getString(p.device_check_led_light_msg, context.getString(p.smart_dimmer))).V(context.getString(p.button_yes)).L(context.getString(p.button_no_help)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/ble/install_guide_check_wifi_animation.json").E(), k(context));
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(context.getString(p.hs220_qig_before_we_start)).c0(context.getString(p.ks220_install_guide_before_we_start_message, context.getString(p.smart_dimmer))).V(context.getString(p.hs220_qig_not_yet)).L(context.getString(p.button_yes)).S(h.ic_arrow_back).W("svg/installguide/dimmer/ble/isd_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_WIRE_IN_GUIDE")).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_CHECK_LED_BLINK")).e()).e());
        return arrayList;
    }

    private Fragment j(Context context) {
        return ResetSmartDeviceFragment.Gd(new b.C0802b().f0(context.getString(p.hs220_qig_reset_dimmer)).c0(context.getString(p.smart_ble_switch_qig_reset_smart_switch_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/ble/install_guide_reset_device_animation.json").E(), AddDeviceViewType.DEViCE_SMART_DIMMER_KS220);
    }

    private xk.b k(Context context) {
        return new b.C0802b().f0(context.getString(p.hs220_qig_reset_dimmer)).c0(context.getString(p.smart_ble_switch_qig_reset_smart_switch_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/ble/install_guide_reset_device_animation.json").E();
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81968b = arrayList;
        arrayList.addAll(i(context));
        return i(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f81968b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return j(context);
        }
        if ("MODAL_SCREEN_CHECK_LED_BLINK".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
