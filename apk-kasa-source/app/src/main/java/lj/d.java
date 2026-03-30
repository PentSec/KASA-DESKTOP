package lj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartDimmerWithMotionInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f81970b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.hs220_qig_before_we_start)).c0(context.getString(p.hs220_qig_have_you_wired_up_dimmer)).V(context.getString(p.hs220_qig_not_yet));
        int i11 = p.button_yes;
        b.C0802b c0802bL = c0802bV.L(context.getString(i11));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i12).W("svg/installguide/dimmerwithsensor/isd_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_WIRE_IN_GUIDE")).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.hs220_qig_check_wifi_light)).c0(context.getString(p.device_wifi_light_blinking, context.getString(p.smart_dimmer))).V(context.getString(i11)).L(context.getString(p.button_i_need_help)).S(i12).F("lottie/installguide/dimmer/dimmerwithsensor/install_guide_check_wifi_animation.json").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private Fragment i(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.hs220_qig_reset_dimmer)).c0(context.getString(p.hs220_qig_reset_dimmer_detail)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/dimmer/dimmerwithsensor/install_guide_reset_device_animation.json").E());
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81970b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f81970b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/dimmer/dimmerwithsensor/install_guide_check_wifi_animation.json", "lottie/installguide/dimmer/dimmerwithsensor/install_guide_wifi_led_blinking.json");
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return i(context);
        }
        return null;
    }
}
