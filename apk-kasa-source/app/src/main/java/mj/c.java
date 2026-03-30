package mj;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.installguide.ResetSmartDeviceFragment;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import x7.i;
import xk.b;

/* JADX INFO: compiled from: CameraHubInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends qi.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f82982c = Boolean.FALSE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f82983b;

    private Fragment h(Context context) {
        return ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context.getString(p.kh300_install_guide_enable_setup_title)).c0(context.getString(p.kh300_install_guide_enable_setup_msg)).V(context.getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/hubdevice/kh310/kh310_enable_setup.json").E());
    }

    private List<ti.b> i(Context context) {
        i.u().c();
        List<DeviceContext> listE = t7.a.e(DeviceRegistry.IOT_HUB);
        if (org.apache.commons.lang.b.d(f82982c)) {
            k(Boolean.FALSE);
            return j(context);
        }
        if (listE == null || listE.isEmpty()) {
            return j(context);
        }
        Activity activity = (Activity) context;
        activity.finish();
        OnboardingDeviceActivity.zh(activity, new OnboardingCriteria(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.getValue(), false, false, null, null));
        return new ArrayList();
    }

    private List<ti.b> j(Context context) {
        l();
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.kh300_install_guide_power_up_title)).c0(context.getString(p.kh300_install_guide_power_up_msg)).V(context.getString(p.button_next));
        int i11 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i11).W("svg/installguide/hubdevice/power_up_hub.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(p.kh300_install_guide_check_light_title)).c0(context.getString(p.kh300_install_guide_check_light_msg)).V(context.getString(p.button_orange_and_green)).L(context.getString(p.tws_i_need_help)).S(i11).F("lottie/installguide/hubdevice/kh300_check_light.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    public static void k(Boolean bool) {
        f82982c = bool;
    }

    private void l() {
        String strI = AnalyticsUtil.i(AddDeviceViewType.DEVICE_CAMERA_HUB);
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_begin").e("category", strI).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_end").e("category", strI).h());
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f82983b = arrayList;
        arrayList.addAll(i(context));
        return this.f82983b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f82983b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_RESET_DEVICE".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
