package oj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: LightStrip400SeriesInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f84191b;

    private Fragment h(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.kl430_enable_setup_mode_title)).c0(context.getString(p.kl400_enable_setup_mode_message)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/smartbulb/lightstrip/light_strip_reset.json").E());
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.kl430_connect_all_part_title)).c0(context.getString(p.kl400_kl420_connect_all_part_message));
        int i11 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i11));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i12).W("svg/installguide/smartbulb/lightstrip/connect_all_parts_kl400_kl420.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(p.kl430_check_wifi_title)).c0(context.getString(p.kl400_check_wifi_message)).V(context.getString(i11)).L(context.getString(p.kl430_not_orange_green)).S(i12).F("lottie/installguide/smartbulb/lightstrip/light_strip_400_check_wifi.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f84191b = arrayList;
        arrayList.addAll(i(context));
        return this.f84191b;
    }

    @Override // qi.c
    public List b() {
        return this.f84191b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
