package qj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationModalPagerFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import com.tplink.hellotp.features.onboarding.placementtutorial.PlacementTutorialFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutdoorSmartPlugInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f87175b = "MODAL_SCREEN_PLACEMENT_GUIDE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ti.b> f87176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AddDeviceViewType f87177d;

    public b(AddDeviceViewType addDeviceViewType) {
        this.f87177d = addDeviceViewType;
    }

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bL = new b.C0802b().f0(m(context)).c0(l(context)).V(context.getString(p.button_next)).L(context.getString(p.button_outdoor_placement));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i12).F(n()).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, this.f87175b)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(context.getString(p.hs220_qig_check_wifi_light)).c0(context.getString(p.outdoor_smart_plug_check_your_wi_fi_light_msg)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.button_i_need_help)).S(i12).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private Fragment i() {
        return PlacementTutorialFragment.Lc(this.f87177d);
    }

    private Fragment j(Context context) {
        xk.b bVarE = new b.C0802b().f0(context.getString(p.plug_hs107_enable_setup_mode_title)).c0(k(context)).V(context.getString(p.button_next)).S(h.ic_arrow_back).E();
        return AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? CustomAnimationModalPagerFragment.Dd(bVarE, "lottie/installguide/smartplug/outdoor/enable_setup1a.json", "lottie/installguide/smartplug/outdoor/enable_setup1b.json") : CustomAnimationModalPagerFragment.Dd(bVarE, "lottie/installguide/smartplug/outdoor/ep40a_enable_setup2a.json", "lottie/installguide/smartplug/outdoor/check_led_light_ep40a.json");
    }

    private String k(Context context) {
        return AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? context.getString(p.kp405_enable_setup_mode_message) : context.getString(p.outdoor_smart_plug_enable_setup_mode_msg);
    }

    private String l(Context context) {
        return AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? context.getString(p.install_guide_power_up_your_msg, context.getString(p.smart_plug_outdoor_smart_plug)) : context.getString(p.install_guide_power_up_your_msg, context.getString(p.smart_plug_outdoor_smart_plug_two_outlet));
    }

    private String m(Context context) {
        return AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? context.getString(p.ffs_device_power_up_title, context.getString(p.smart_plug_outdoor_smart_plug)) : context.getString(p.ffs_device_power_up_title, context.getString(p.smart_plug_outdoor_smart_plug_two_outlet));
    }

    private String n() {
        return AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? "lottie/installguide/smartplug/outdoor/power_up_one_outlet.json" : "lottie/installguide/smartplug/outdoor/power_up_two_outlet_ep40a.json";
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f87176c = arrayList;
        arrayList.addAll(h(context));
        return this.f87176c;
    }

    @Override // qi.c
    public List b() {
        return this.f87176c;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return bVar.c() != null ? AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.equals(this.f87177d) ? CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/smartplug/outdoor/check_wifi_light1a.json", "lottie/installguide/smartplug/outdoor/check_wifi_light1b.json") : CustomAnimationViewPagerFragment.Wd(bVar, "lottie/installguide/smartplug/outdoor/check_led_light_ep40a.json", "lottie/installguide/smartplug/outdoor/check_led_light_ep40a.json") : PagerStaticPageFragment.yd(bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if (this.f87175b.equalsIgnoreCase(str)) {
            return i();
        }
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return j(context);
        }
        return null;
    }
}
