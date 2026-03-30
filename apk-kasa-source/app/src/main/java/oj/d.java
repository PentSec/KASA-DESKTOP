package oj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import com.tplink.hellotp.features.onboarding.installguide.smartbulb.HelpfulTipsFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: compiled from: SmartBulbInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<ti.b> f84194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AddDeviceViewType f84195c;

    public d(AddDeviceViewType addDeviceViewType) {
        this.f84195c = addDeviceViewType;
    }

    private Fragment h() {
        return HelpfulTipsFragment.Lc(j.view_helpful_tips_sb_install);
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.smart_bulb_install_guide_title_1)).c0(context.getString(p.smart_bulb_install_guide_desc_1));
        int i11 = p.button_next;
        b.C0802b c0802bL = c0802bC0.V(context.getString(i11)).L(context.getString(p.smart_bulb_install_guide_helpful_tips));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i12).W("svg/installguide/smartbulb/before_we_start.svg").E());
        b.C0317b c0317bH = new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD));
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317bH.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_TIPS")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.smart_bulb_install_guide_title_2)).c0(context.getString(p.smart_bulb_install_guide_desc_2)).V(context.getString(i11)).L(context.getString(p.smart_bulb_install_guide_desc_2_button_2)).S(i12).F("lottie/installguide/smartbulb/power_up.json").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private Fragment j(Context context) {
        zn.d dVarC = new d.b().e("Roboto/Roboto-Bold.ttf").c();
        int iK = k();
        int i11 = p.smart_bulb_snitall_guide_desc_3_attributed_params_on;
        int i12 = p.smart_bulb_install_guide_desc_3_attributed_params_off;
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.smart_bulb_install_guide_title_3)).e0(zn.c.b(context, dVarC, context.getString(iK, context.getString(i11), context.getString(i12), context.getString(i11), context.getString(p.smart_bulb)), context.getString(i11), context.getString(i12), context.getString(i11))).V(context.getString(p.button_next)).S(h.ic_arrow_back).F(l()).E());
    }

    private int k() {
        return (AddDeviceViewType.DEVICE_SMART_BULB.equals(this.f84195c) || AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.equals(this.f84195c)) ? p.smart_bulb_install_guide_desc_5_attributed : p.smart_bulb_install_guide_desc_3_attributed;
    }

    private String l() {
        return (AddDeviceViewType.DEVICE_SMART_BULB.equals(this.f84195c) || AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.equals(this.f84195c)) ? "lottie/installguide/smartbulb/start_config_kl100.json" : "lottie/installguide/smartbulb/start_config.json";
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f84194b = arrayList;
        arrayList.addAll(i(context));
        return this.f84194b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f84194b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return j(context);
        }
        if ("MODAL_SCREEN_TIPS".equalsIgnoreCase(str)) {
            return h();
        }
        return null;
    }
}
