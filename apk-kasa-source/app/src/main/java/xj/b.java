package xj;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.devicesettings.camera.extensioncord.CommonModalFragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.CameraPreviewFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.PhysicalInstallationTutorialFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraHubChildPhysicalInstallationOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f92777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ti.b> f92778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DeviceContext f92779d;

    public b(DeviceContext deviceContext, boolean z11) {
        this.f92779d = deviceContext;
        this.f92777b = z11;
    }

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        if (this.f92777b) {
            arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(context.getString(p.kc200_presetup_mount_your_camera_title)).c0(context.getString(p.kc300_wall_mount_mount_your_camera_message)).V(context.getString(p.button_get_started)).L(context.getString(p.button_I_will_do_it_later)).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/mount_your_camera.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).e()).e());
        }
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.kc_obd_wall_mount_tools_title)).c0(context.getString(p.kc200_wall_mount_lets_get_started_message));
        int i12 = p.button_next;
        b.C0802b c0802bL = c0802bC0.V(context.getString(i12)).L(context.getString(p.kc200_extension_cable_installation_other_helpful_items_title));
        int i13 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i13).W("svg/physicalinstallation/camera/outdoorcamera/cop_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        b.C0317b c0317bH = c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action));
        PageNavigation.Action action2 = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317bH.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "MODAL_SHOW_OTHER_HELPFUL_ITEMS")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc300_wall_mount_desired_location_title)).c0(context.getString(p.kc300_wall_mount_desired_location_message)).V(context.getString(i12)).L(context.getString(p.kc200_extension_cable_installation_location_tips_title)).S(i13).W("svg/physicalinstallation/camera/camerahubchild/desired_location.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, ".LOCATION_TIPS_FRAGMENT")).e()).e());
        c.b bVarF = new c.b().f(CameraPreviewFragment.class.getName());
        int i14 = j.fragment_physical_install_preview;
        arrayList.add(bVarF.g(Integer.valueOf(i14)).i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_camera_preview_title)).c0(context.getString(p.kc200_wall_mount_camera_preview_detail)).V(context.getString(i12)).L(context.getString(p.nav_help)).S(i13).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "KC_300_MODAL_SHOW_HELP")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc300_wall_mount_affix_wall_plate_title)).c0(context.getString(p.kc300_wall_mount_affix_wall_plate_message)).V(context.getString(i12)).L(context.getString(p.kc300_wall_mount_magnetic_surfaces_title)).S(i13).W("svg/placementtutorial/camera/camerahub/affix_the_wall_plate.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "MODAL_SHOW_OTHER_MAGNETIC_SURFACES")).e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.kc300_wall_mount_place_the_magnetic_mount_title)).c0(context.getString(p.kc300_wall_mount_place_the_magnetic_mount_message)).V(context.getString(i12));
        int i15 = p.kc300_wall_mount_place_the_magnetic_mount_button_other_mounting_options;
        arrayList.add(bVarG2.i(c0802bV.L(context.getString(i15)).S(i13).W("svg/physicalinstallation/camera/camerahubchild/place_magnetic_mount.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "MODAL_SHOW_OTHER_MOUNTING_OPTIONS")).e()).e());
        arrayList.add(new c.b().f(CameraPreviewFragment.class.getName()).g(Integer.valueOf(i14)).i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_attach_the_camera_title)).c0(context.getString(p.kc200_wall_mount_attach_the_camera_detail)).V(context.getString(i12)).S(i13).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_finish_up_title)).c0(context.getString(p.kc300_wall_mount_finish_up_message)).V(context.getString(p.text_all_set)).b0(context.getString(i15)).S(i13).W("svg/physicalinstallation/camera/camerahubchild/finish_up.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.FINISH_NOW)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f92778c = arrayList;
        arrayList.addAll(h(context));
        return this.f92778c;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f92778c;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(CameraPreviewFragment.class.getName())) ? PagerStaticPageFragment.yd(bVar) : CameraPreviewFragment.pe(bVar, this.f92779d);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        str.hashCode();
        switch (str) {
            case "MODAL_SHOW_OTHER_HELPFUL_ITEMS":
                return CommonModalFragment.Lc(str);
            case "MODAL_SHOW_OTHER_MAGNETIC_SURFACES":
                return CommonModalFragment.Lc(str);
            case "MODAL_SHOW_OTHER_MOUNTING_OPTIONS":
                return CommonModalFragment.Lc(str);
            case ".LOCATION_TIPS_FRAGMENT":
                return PhysicalInstallationTutorialFragment.Pc(str, this.f92779d.getDeviceId());
            case "KC_300_MODAL_SHOW_HELP":
                return CommonModalFragment.Lc(str);
            default:
                return null;
        }
    }
}
