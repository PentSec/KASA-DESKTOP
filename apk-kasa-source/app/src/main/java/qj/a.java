package qj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.installguide.CheckBLEDeviceLEDBlinkFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationModalPagerFragment;
import com.tplink.hellotp.features.onboarding.placementtutorial.PlacementTutorialFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutdoorBleSmartPlugInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f87172b = "MODAL_SCREEN_PLACEMENT_GUIDE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ti.b> f87173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AddDeviceViewType f87174d;

    public a(AddDeviceViewType addDeviceViewType) {
        this.f87174d = addDeviceViewType;
    }

    private Fragment h(Context context) {
        return CheckBLEDeviceLEDBlinkFragment.de(new b.C0802b().f0(context.getString(p.check_led_light_title)).c0(context.getString(p.ble_outdoor_smart_plug_check_your_wi_fi_light_msg)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.button_i_need_help)).S(h.ic_arrow_back).F("lottie/installguide/smartplug/outdoor/check_led_light_ep40a.json").E(), l(context));
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template));
        b.C0802b c0802b = new b.C0802b();
        int i11 = p.ffs_device_power_up_title;
        int i12 = p.smart_plug_outdoor_smart_plug;
        c.b bVarI = bVarG.i(c0802b.f0(context.getString(i11, context.getString(i12))).c0(context.getString(p.install_guide_ble_power_up_your_msg, context.getString(i12))).V(context.getString(p.button_next)).L(context.getString(p.button_outdoor_placement)).S(h.ic_arrow_back).F("lottie/installguide/smartplug/outdoor/power_up_two_outlet_ep40a.json").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_CHECK_LED_BLINK")).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, this.f87172b)).e()).e());
        return arrayList;
    }

    private Fragment j() {
        return PlacementTutorialFragment.Lc(this.f87174d);
    }

    private Fragment k(Context context) {
        return CustomAnimationModalPagerFragment.Ed(new b.C0802b().f0(context.getString(p.plug_hs107_enable_setup_mode_title)).c0(context.getString(p.ble_outdoor_smart_plug_enable_setup_mode_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).E(), "lottie/installguide/smartplug/outdoor/ep40a_enable_setup2a.json", "lottie/installguide/smartplug/outdoor/check_led_light_ep40a.json", AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A);
    }

    private xk.b l(Context context) {
        return new b.C0802b().f0(context.getString(p.plug_hs107_enable_setup_mode_title)).c0(context.getString(p.ble_outdoor_smart_plug_enable_setup_mode_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/smartplug/outdoor/ep40a_enable_setup2a.json").E();
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f87173c = arrayList;
        arrayList.addAll(i(context));
        return this.f87173c;
    }

    @Override // qi.c
    public List b() {
        return this.f87173c;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if (this.f87172b.equalsIgnoreCase(str)) {
            return j();
        }
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return k(context);
        }
        if ("MODAL_SCREEN_CHECK_LED_BLINK".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
