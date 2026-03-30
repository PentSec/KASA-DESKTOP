package qj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPlugTwoOutletInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f87180b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.plug_hs107_power_up_title)).c0(context.getString(p.plug_hs107_power_up_message));
        int i12 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i12));
        int i13 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i13).F("lottie/installguide/smartplug/twooutlet/power_up.json").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.plug_hs107_check_wifi_light_title)).c0(context.getString(p.plug_hs107_check_wifi_light_message)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.button_i_need_help)).S(i13).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.plug_hs107_enable_setup_mode_title)).c0(context.getString(p.plug_hs107_enable_setup_mode_message)).V(context.getString(i12)).S(i13).F("lottie/installguide/smartplug/twooutlet/enable_setup_mode.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f87180b = arrayList;
        arrayList.addAll(h(context));
        return this.f87180b;
    }

    @Override // qi.c
    public List b() {
        return this.f87180b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/smartplug/twooutlet/check_wifi_led_light.json", "lottie/installguide/smartplug/twooutlet/wifi_led_light_blinking.json");
    }
}
