package pj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationModalPagerFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartIndoorPowerOutletInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f86666b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.hs220_qig_before_we_start)).c0(context.getString(p.kp200_qig_have_you_already_wired_up)).V(context.getString(p.hs220_qig_not_yet)).L(context.getString(p.button_yes));
        int i11 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i11).W("svg/installguide/smartoutlet/soi_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_WIRE_IN_GUIDE")).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.hs220_qig_check_wifi_light)).c0(context.getString(p.device_qig_wifi_light_blinking, context.getString(p.smart_outlet))).V(context.getString(p.button_orange_and_green)).L(context.getString(p.button_i_need_help)).S(i11).F("lottie/installguide/smartoutlet/soi2.1a.json").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private Fragment i(Context context) {
        return CustomAnimationModalPagerFragment.Dd(new b.C0802b().f0(context.getString(p.plug_hs107_enable_setup_mode_title)).c0(context.getString(p.kp200_qig_enable_setup_mode_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).E(), "lottie/installguide/smartoutlet/soi2.2a.json", "lottie/installguide/smartoutlet/soi2.2b.json");
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f86666b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List b() {
        return this.f86666b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/smartoutlet/soi2.1a.json", "lottie/installguide/smartoutlet/soi2.1b.json");
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return i(context);
        }
        return null;
    }
}
