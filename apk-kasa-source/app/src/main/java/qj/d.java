package qj;

import android.content.Context;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPlugMiniEP25InstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends e {
    @Override // qj.e
    protected ti.b i(Context context) {
        return new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(p.quicksetup_first_introduce_title_help)).c0(context.getString(p.smart_plug_mini_enable_setup_mode_msg)).V(context.getString(p.common_next)).S(h.ic_arrow_back).L(context.getString(p.hs300_not_orange_green)).F(getKasaUserFormFactors().getFileNameFromAssets("lottie/installguide/smartplug/mini/enable_setup_mode.json")).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.CONFIRM_VERSION)).e()).e();
    }
}
