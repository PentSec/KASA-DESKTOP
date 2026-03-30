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

/* JADX INFO: compiled from: SmartPlugMiniInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f87179b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.smart_plug_mini_power_up_title)).c0(context.getString(p.ffs_device_power_up_description, context.getString(p.smart_plug)));
        int i12 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i12));
        int i13 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i13).F(getKasaUserFormFactors().getFileNameFromAssets("lottie/installguide/smartplug/mini/power_up.json")).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.smart_plug_mini_check_wifi_light_title)).c0(context.getString(p.smart_plug_mini_check_wifi_light_msg)).V(context.getString(i12)).L(context.getString(p.button_i_need_help)).S(i13).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(i(context));
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f87179b = arrayList;
        arrayList.addAll(h(context));
        return this.f87179b;
    }

    @Override // qi.c
    public List b() {
        return this.f87179b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, getKasaUserFormFactors().getFileNameFromAssets("lottie/installguide/smartplug/mini/check_wifi_led_light.json"), getKasaUserFormFactors().getFileNameFromAssets("lottie/installguide/smartplug/mini/wifi_led_light_blinking.json"));
    }

    protected ti.b i(Context context) {
        return new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(p.quicksetup_first_introduce_title_help)).c0(context.getString(p.smart_plug_mini_enable_setup_mode_msg)).V(context.getString(p.common_next)).S(h.ic_arrow_back).F(getKasaUserFormFactors().getFileNameFromAssets("lottie/installguide/smartplug/mini/enable_setup_mode.json")).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e();
    }
}
