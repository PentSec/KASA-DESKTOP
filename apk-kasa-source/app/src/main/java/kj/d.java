package kj;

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
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutdoorCamInstallGuideOnboardingPagerV2.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f80855b;

    private Fragment h(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.kc200_enable_setup_mode_title)).c0(context.getString(p.kc420ws_enable_setup_mode_msg)).V(context.getString(p.button_next)).S(u7.h.ic_arrow_back).F("lottie/installguide/camera/outdoor/kc420ws/enable_setup_mode.json").E());
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = u7.j.fragment_common_page_with_animation_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.kc200_power_up_title)).c0(context.getString(p.kc200_power_up_message)).V(context.getString(p.button_next));
        int i12 = u7.h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i12).F("lottie/installguide/camera/outdoor/kc420ws/power_up.json").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.kc200_check_led_title)).c0(context.getString(p.kc200_check_led_message)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.tws_i_need_help)).S(i12).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList();
        this.f80855b = arrayList;
        arrayList.addAll(super.a(context));
        this.f80855b.addAll(i(context));
        return this.f80855b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f80855b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/camera/outdoor/kc420ws/check_wifi_led_light.json", "lottie/installguide/camera/outdoor/kc420ws/wifi_led_light_blinking.json");
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
