package nj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPowerStripInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f83535b;

    private Fragment h(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.hs300_enable_setup_mode_title)).c0(context.getString(p.hs300_enable_setup_mode_message)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/powerstrip/enable_setup_mode.json").E());
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.hs300_power_up_title)).c0(context.getString(p.hs300_power_up_message)).V(context.getString(p.button_next)).L(context.getString(p.hs300_not_orange_green)).S(h.ic_arrow_back).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f83535b = arrayList;
        arrayList.addAll(i(context));
        return this.f83535b;
    }

    @Override // qi.c
    public List b() {
        return this.f83535b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return bVar.c() != null ? CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/powerstrip/check_wifi_light.json", "lottie/installguide/powerstrip/wifi_light_blinking.json") : PagerStaticPageFragment.yd(bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
