package mj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.features.onboarding.installguide.hubdevice.CameraHubChildPreInstallPageFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraHubChildLiteInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f82980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AddDeviceViewType f82981c;

    public b(AddDeviceViewType addDeviceViewType) {
        this.f82981c = addDeviceViewType;
    }

    private Fragment h(Context context) {
        return ResetSmartDeviceFragment.Gd(new b.C0802b().f0(context.getString(p.kc310_install_guide_enable_setup_title)).c0(context.getString(p.kc310_install_guide_enable_setup_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).W("svg/installguide/camera/hubchildlite/enable_setup_mode.svg").E(), AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE);
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarF = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).f(CameraHubChildPreInstallPageFragment.class.getName());
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.kc310_install_guide_power_up_title)).c0(context.getString(p.kc310_install_guide_power_up_msg));
        int i11 = h.ic_arrow_back;
        c.b bVarI = bVarF.i(c0802bC0.S(i11).W("svg/installguide/camera/hubchildlite/power_up_your_camera.svg").V(context.getString(p.button_next)).L(context.getString(p.kc300_install_guide_add_a_new_hub_button)).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(p.kc310_install_guide_check_light_title)).c0(context.getString(p.kc310_install_guide_check_light_msg)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.tws_i_need_help)).S(i11).F("lottie/installguide/hubdevice/kh310/kc310_check_wifi.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f82980b = arrayList;
        arrayList.addAll(i(context));
        return this.f82980b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f82980b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CameraHubChildPreInstallPageFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CameraHubChildPreInstallPageFragment.Sd(bVar, this.f82981c);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
