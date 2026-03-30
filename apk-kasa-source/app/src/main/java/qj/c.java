package qj;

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

/* JADX INFO: compiled from: SmartPlugInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f87178b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.smart_plug_mini_power_up_title)).c0(context.getString(p.smart_plug_mini_power_up_msg));
        int i12 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i12));
        int i13 = h.ic_arrow_back;
        arrayList.add(bVarG.i(c0802bV.S(i13).F("lottie/installguide/smartplug/power_up_smart_plug.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.smart_plug_install_guide_title2_2)).c0(context.getString(p.device_qig_wifi_light_blinking_2)).V(context.getString(i12)).L(context.getString(p.button_help)).S(i13).F("lottie/installguide/smartplug/install_guide_check_wifi_led_light.json").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private Fragment i(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.device_qig_reset_your_smart_plug_title)).c0(context.getString(p.device_qig_reset_your_smart_plug_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/smartplug/reset_smart_plug.json").E());
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f87178b = arrayList;
        arrayList.addAll(h(context));
        return this.f87178b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f87178b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/smartplug/install_guide_check_wifi_led_light.json", "lottie/installguide/smartplug/install_guide_wifi_led_blinking.json");
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return i(context);
        }
        return null;
    }
}
