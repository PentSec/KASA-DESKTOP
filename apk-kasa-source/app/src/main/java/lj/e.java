package lj;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.CheckDeviceVersionFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.CheckDimmerLedFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.CheckLEDLightFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.SmartThreeWayDimmerSwapTravelerWiresFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.SmartThreeWayDimmerSwapTravelerWiresV2Fragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartThreeWayDimmerInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f81971b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.smart_switch_qig_before_we_start_title)).c0(context.getString(p.ks230_install_guide_before_we_start_message)).V(context.getString(p.hs220_qig_not_yet));
        int i11 = p.button_yes;
        b.C0802b c0802bL = c0802bV.L(context.getString(i11));
        int i12 = h.ic_arrow_back;
        arrayList.add(bVarG.i(c0802bL.S(i12).W("svg/installguide/dimmer/before_we_start_background.svg").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_JUMP, new si.c(2))).e()).e());
        arrayList.add(new c.b().f("CheckDeviceVersionFragment").e());
        arrayList.add(new c.b().f("CheckDimmerLedFragment").e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.smart_switch_qig_check_wifi_light_title)).c0(context.getString(p.device_wifi_light_blinking, context.getString(p.main_dimmer_switch))).V(context.getString(p.button_orange_and_green)).L(context.getString(p.hs300_not_orange_green)).S(i12).F("lottie/installguide/dimmer/threeway/install_guide_check_wifi_led_light.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e());
        c.b bVar = new c.b();
        int i13 = j.fragment_common_page_with_svg_dual_buttons_with_animation_template;
        c.b bVarG2 = bVar.g(Integer.valueOf(i13));
        b.C0802b c0802b = new b.C0802b();
        int i14 = p.ks230_install_guide_blinking_red_title;
        b.C0802b c0802bV2 = c0802b.f0(context.getString(i14)).c0(context.getString(p.ks230_install_guide_blinking_red_msg)).V(context.getString(i11));
        int i15 = p.button_no;
        c.b bVarI = bVarG2.i(c0802bV2.b0(context.getString(i15)).S(i12).F("lottie/installguide/dimmer/threeway/blinking_flash.json").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        arrayList.add(new c.b().f("SmartThreeWayDimmerSwapTravelerWiresFragment").e());
        arrayList.add(new c.b().f("CheckLEDLightFragment").e());
        arrayList.add(new c.b().g(Integer.valueOf(i13)).i(new b.C0802b().f0(context.getString(i14)).c0(context.getString(p.ks230_install_guide_led_blinking_red_msg)).V(context.getString(i11)).b0(context.getString(i15)).S(i12).F("lottie/installguide/dimmer/threeway/blinking_led_flash.json").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE_V2")).e()).e());
        arrayList.add(new c.b().f("SmartThreeWayDimmerSwapTravelerWiresV2Fragment").e());
        return arrayList;
    }

    private Fragment i(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.kd_install_guide_reset_doorbell_title, context.getString(p.smart_dimmer))).c0(context.getString(p.ks230_qig_reset_dimmer_detail)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/threeway/reset_smart_dimmer.json").E());
    }

    private Fragment j(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.kd_install_guide_reset_doorbell_title, context.getString(p.smart_dimmer))).c0(context.getString(p.ks230_qig_reset_dimmer_detail_v2)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/threeway/reset_smart_dimmer_led.json").E());
    }

    private String k() {
        return a.c() ? "https://www.tp-link.com/support/faq/3037" : "https://www.tp-link.com/support/faq/3400";
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81971b = arrayList;
        arrayList.addAll(h(context));
        return this.f81971b;
    }

    @Override // qi.c
    public List b() {
        return this.f81971b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        if (bVar.c() != null) {
            if (bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) {
                return CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/dimmer/threeway/install_guide_check_wifi_led_light.json", "lottie/installguide/dimmer/threeway/install_guide_wifi_led_blinking.json");
            }
            if (bVar.c().contains("SmartThreeWayDimmerSwapTravelerWiresFragment")) {
                return SmartThreeWayDimmerSwapTravelerWiresFragment.je();
            }
            if (bVar.c().contains("SmartThreeWayDimmerSwapTravelerWiresV2Fragment")) {
                return SmartThreeWayDimmerSwapTravelerWiresV2Fragment.je();
            }
            if (bVar.c().contains("CheckDeviceVersionFragment")) {
                return CheckDeviceVersionFragment.Sd();
            }
            if (bVar.c().contains("CheckLEDLightFragment")) {
                return CheckLEDLightFragment.Od();
            }
            if (bVar.c().contains("CheckDimmerLedFragment")) {
                return CheckDimmerLedFragment.je();
            }
        }
        return PagerStaticPageFragment.yd(bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return i(context);
        }
        if ("MODAL_SCREEN_RESET_DEVICE_V2".equalsIgnoreCase(str)) {
            return j(context);
        }
        if (!"MODAL_SCREEN_EXTERNAL_LINK".equalsIgnoreCase(str)) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, k());
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }
}
