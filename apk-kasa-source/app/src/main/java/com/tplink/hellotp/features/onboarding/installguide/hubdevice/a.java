package com.tplink.hellotp.features.onboarding.installguide.hubdevice;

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
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import ti.b;
import ti.c;
import u7.h;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraHubLiteInstallGuideOnboardingPager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/installguide/hubdevice/a;", "Lqi/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "j", "k", "Landroidx/fragment/app/Fragment;", "i", "Lpf0/j;", "l", "a", "b", "", "identifier", "f", "Ljava/util/List;", "installGuidePages", "c", "Ljava/lang/String;", "POWER_UP_SVG", "d", "CHECK_LIGHT_ANIMATION", "e", "ENABLE_SETUP_ANIMATION", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends qi.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f19053g;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<b> installGuidePages;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String POWER_UP_SVG = "svg/installguide/hubdevice/kh310/power_up_your_hub.svg";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String CHECK_LIGHT_ANIMATION = "lottie/installguide/hubdevice/kh310/kh310_check_light.json";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String ENABLE_SETUP_ANIMATION = "lottie/installguide/hubdevice/kh310/kh310_enable_setup.json";

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.installguide.hubdevice.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CameraHubLiteInstallGuideOnboardingPager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/installguide/hubdevice/a$a;", "", "", "forceOnboardingHub", "Lpf0/j;", "a", "Z", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(boolean z11) {
            a.f19053g = z11;
        }

        private Companion() {
        }
    }

    private final Fragment i(Context context) {
        ResetSmartDeviceFragment resetSmartDeviceFragmentEd = ResetSmartDeviceFragment.Ed(new b.C0802b().f0(context != null ? context.getString(p.kh300_install_guide_enable_setup_title) : null).c0(context != null ? context.getString(p.kh300_install_guide_enable_setup_msg) : null).V(context != null ? context.getString(p.button_next) : null).S(h.ic_arrow_back).F(this.ENABLE_SETUP_ANIMATION).E());
        j.g(resetSmartDeviceFragmentEd, "newInstance(viewModel)");
        return resetSmartDeviceFragmentEd;
    }

    private final List<ti.b> j(Context context) {
        List<DeviceContext> listE = t7.a.e(DeviceRegistry.IOT_HUB);
        boolean z11 = false;
        if (org.apache.commons.lang.b.d(Boolean.valueOf(f19053g))) {
            INSTANCE.a(false);
            return k(context);
        }
        if (listE != null && (!listE.isEmpty())) {
            z11 = true;
        }
        if (!z11) {
            return k(context);
        }
        j.f(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        activity.finish();
        OnboardingDeviceActivity.zh(activity, new OnboardingCriteria(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.getValue(), false, false, null, null, 28, null));
        return new ArrayList();
    }

    private final List<ti.b> k(Context context) {
        l();
        ArrayList arrayList = new ArrayList();
        c.b bVarG = new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_svg_template));
        b.C0802b c0802bV = new b.C0802b().f0(context != null ? context.getString(p.kh300_install_guide_power_up_title) : null).c0(context != null ? context.getString(p.kh300_install_guide_power_up_msg) : null).V(context != null ? context.getString(p.button_next) : null);
        int i11 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i11).W(this.POWER_UP_SVG).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context != null ? context.getString(p.kc300_install_guide_check_light_title) : null).c0(context != null ? context.getString(p.kasa_hub_lite_install_guide_check_wifi_light_desc) : null).V(context != null ? context.getString(p.button_orange_and_green) : null).L(context != null ? context.getString(p.tws_i_need_help) : null).S(i11).F(this.CHECK_LIGHT_ANIMATION).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_RESET_DEVICE")).e()).e());
        return arrayList;
    }

    private final void l() {
        String strI = AnalyticsUtil.i(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE);
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_begin").e("category", strI).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_end").e("category", strI).h());
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList();
        this.installGuidePages = arrayList;
        arrayList.addAll(super.a(context));
        List<ti.b> list = this.installGuidePages;
        if (list == null) {
            j.y("installGuidePages");
            list = null;
        }
        list.addAll(j(context));
        List<ti.b> list2 = this.installGuidePages;
        if (list2 != null) {
            return list2;
        }
        j.y("installGuidePages");
        return null;
    }

    @Override // qi.c
    public List<ti.b> b() {
        List<ti.b> list = this.installGuidePages;
        if (list != null) {
            return list;
        }
        j.y("installGuidePages");
        return null;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String identifier) {
        if (t.r("MODAL_SCREEN_RESET_DEVICE", identifier, true)) {
            return i(context);
        }
        return null;
    }
}
