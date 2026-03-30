package kj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.camera.RemoveDoorbellFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: DoorbellInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f80853b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_svg_template));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.smart_switch_qig_before_we_start_title)).c0(context.getString(p.kd_install_guide_before_we_start_message, context.getString(p.smart_doorbell))).V(context.getString(p.hs220_qig_not_yet)).L(context.getString(p.button_yes));
        int i11 = u7.h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i11).W("svg/installguide/camera/doorbell/before_we_start_background.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        b.C0317b c0317bH = c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_WIRE_IN_GUIDE"));
        PageNavigation.Action action2 = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317bH.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.smart_switch_qig_check_wifi_light_title)).c0(context.getString(p.device_qig_wifi_light_blinking, context.getString(p.kasa_smart_doorbell))).V(context.getString(p.button_orange_and_green)).L(context.getString(p.button_i_need_help)).S(i11).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_REMOVE_DOORBELL")).e()).e());
        return arrayList;
    }

    private Fragment i() {
        return RemoveDoorbellFragment.Cd();
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f80853b = arrayList;
        arrayList.addAll(h(context));
        return this.f80853b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f80853b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/camera/doorbell/zoom_doorbell.json", "lottie/installguide/camera/doorbell/flash_doorbell.json");
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_REMOVE_DOORBELL".equalsIgnoreCase(str)) {
            return i();
        }
        return null;
    }
}
