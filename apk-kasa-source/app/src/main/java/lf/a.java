package lf;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.devicesettings.camera.extensioncord.CommonModalFragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ExtensionCordInstallGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FragmentActivity f81846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ti.b> f81847c;

    public a(FragmentActivity fragmentActivity) {
        this.f81846b = fragmentActivity;
    }

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.kc200_extension_cable_installation_started_title)).c0(context.getString(p.kc200_extension_cable_installation_started_detail)).V(context.getString(p.button_get_started)).L(context.getString(p.kc200_extension_cable_installation_other_helpful_items_title));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i12).W("svg/physicalinstallation/camera/outdoorcamera/cop_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        b.C0317b c0317bH = c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action));
        PageNavigation.Action action2 = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317bH.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "MODAL_SHOW_OTHER_HELPFUL_ITEMS")).e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.kc200_extension_cable_installation_connect_extension_cord_title)).c0(context.getString(p.kc200_extension_cable_installation_connect_extension_cord_detail));
        int i13 = p.button_next;
        arrayList.add(bVarG2.i(c0802bC0.V(context.getString(i13)).S(i12).F("lottie/devicesetting/camera/outdoor/extensioncord/connect_the_extension_cord.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc200_extension_cable_installation_weatherproof_case_title)).c0(context.getString(p.kc200_extension_cable_installation_weatherproof_case_detail)).V(context.getString(i13)).S(i12).W("svg/devicesetting/camera/outdoor/extensioncord/weatherproof_case.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc200_extension_cable_installation_affix_case_title)).c0(context.getString(p.kc200_extension_cable_installation_affix_case_detail)).V(context.getString(i13)).L(context.getString(p.kc200_extension_cable_installation_location_tips_title)).S(i12).W("svg/devicesetting/camera/outdoor/extensioncord/affix_the_case.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, "MODAL_SHOW_LOCATION_TIPS")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kc200_extension_cable_installation_finish_up_title)).c0(context.getString(p.kc200_extension_cable_installation_finish_up_detail)).V(context.getString(p.kc200_wall_mount_finish_up_button)).S(i12).W("svg/devicesetting/camera/outdoor/extensioncord/finish_up.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81847c = arrayList;
        arrayList.addAll(h(context));
        return this.f81847c;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f81847c;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        return CommonModalFragment.Lc(str);
    }
}
