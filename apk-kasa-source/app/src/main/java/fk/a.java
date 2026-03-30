package fk;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.CameraPreviewFragment;
import com.tplink.hellotp.features.onboarding.placementtutorial.PlacementTutorialFragment;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.f;
import u7.h;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: compiled from: LightStripPhysicalInstallationOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f76044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AddDeviceViewType f76047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f76048f = "MODAL_SCREEN_PLACEMENT_GUIDE";

    public a(String str, boolean z11, AddDeviceViewType addDeviceViewType) {
        this.f76045c = str;
        this.f76046d = z11;
        this.f76047e = addDeviceViewType;
    }

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        if (this.f76046d) {
            arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(context.getString(p.kl430_mount_your_light_strip_title)).c0(context.getString(p.kl430_mount_your_light_strip_messsage)).V(context.getString(p.button_get_started)).L(context.getString(p.button_I_will_do_it_later)).S(h.ic_arrow_back).W("svg/onboarding/background/kl_430_light_strip_background_artwork.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).e()).e());
        }
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.kl430_tools_you_might_need_title)).c0(context.getString(p.kl430_tools_you_might_need_messsage));
        int i12 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i12));
        int i13 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bV.S(i13).W("svg/physicalinstallation/light/lightstrip/tools_you_need.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        if (!DeviceRegistry.Light.KL420L5.equals(this.f76045c) && !DeviceRegistry.Light.KL400L5.equals(this.f76045c) && !DeviceRegistry.Light.KL400L10.equals(this.f76045c) && !DeviceRegistry.Light.KL400L20.equals(this.f76045c)) {
            arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kl430_connect_all_segment_title)).c0(context.getString(p.kl430_connect_all_segment_messsage)).V(context.getString(i12)).S(i13).W("svg/physicalinstallation/light/lightstrip/connect_all_segments.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        }
        c.b bVarG2 = new c.b().f(CameraPreviewFragment.class.getName()).g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.kl430_shortening_light_strip_title));
        d dVarC = new d.b().d(Integer.valueOf(f.text_body_danger_highlight)).e("Roboto/Roboto-Bold.ttf").c();
        int i14 = p.kl430_shortening_light_strip_messsage;
        int i15 = p.kl430_unplug_light_stip_in_red;
        arrayList.add(bVarG2.i(c0802bF0.e0(zn.c.b(context, dVarC, context.getString(i14, context.getString(i15)), context.getString(i15))).V(context.getString(i12)).S(i13).W("svg/physicalinstallation/light/lightstrip/shortening_light_strip.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC02 = new b.C0802b().f0(context.getString(p.kl430_peel_and_stick_title)).c0(context.getString(p.kl430_peel_and_stick_messsage));
        AddDeviceViewType addDeviceViewType = AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION;
        if (addDeviceViewType.equals(this.f76047e)) {
            i12 = p.kl430_all_done;
        }
        arrayList.add(bVarG3.i(c0802bC02.V(context.getString(i12)).L(context.getString(p.kl430_installation_tip)).S(i13).W("svg/physicalinstallation/light/lightstrip/peel_and_stick.svg").E()).h(new b.C0317b().h(addDeviceViewType.equals(this.f76047e) ? new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW) : new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, this.f76048f)).e()).e());
        if (this.f76047e != addDeviceViewType) {
            arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kl430_finish_up_title)).c0(context.getString(p.kl430_finish_up_messsage)).V(context.getString(p.kl430_all_done)).S(i13).W("svg/physicalinstallation/light/lightstrip/finish_up.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).e()).e());
        }
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f76044b = arrayList;
        arrayList.addAll(h(context));
        return this.f76044b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f76044b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if (str.equals(this.f76048f)) {
            return PlacementTutorialFragment.Lc(AddDeviceViewType.DEVICE_LIGHT_STRIP);
        }
        return null;
    }
}
