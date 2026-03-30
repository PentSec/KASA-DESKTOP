package hl;

import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.dimmer.TurnOnPowerFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideDeadEndFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideSafetyInformationFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.ConnectWiresFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.DisconnectWiresFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.GetStartedFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.IdentifyWireFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.LabelTravelerWireFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.dimmer.WireInGuideSwapTravelerFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.f;
import u7.h;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: compiled from: SmartThreeWayDimmerWireInGuideOnBoardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f77457b;

    private Fragment h(Context context) {
        return WireInGuideDeadEndFragment.yd(new b.C0802b().f0(context.getString(p.ks230_qig_neutral_wire_required)).W("svg/wireinguide/common/wsd_06_2.svg").c0(context.getString(p.ks230_qig_neutral_wire_required_msg)).V(context.getString(p.button_exit_setup)).b0(context.getString(p.check_again)).L(context.getString(p.button_i_need_help)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).K(j.widget_style_link_text_button_negative).E(), l());
    }

    private Fragment i() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, l());
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }

    private Fragment j(Context context) {
        return WireInGuideSafetyInformationFragment.yd(new b.C0802b().f0(context.getString(p.tws_safety_info_screen_title)).I(j.view_ks230_safety_information).S(h.ic_close_cross).E());
    }

    private List<ti.b> k(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().f("GetStartedFragment").e());
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.wire_instructions_title_2)).c0(context.getString(p.wire_instructions_desc_2_1));
        int i12 = p.button_next;
        b.C0802b c0802bV = c0802bC0.V(context.getString(i12));
        int i13 = h.ic_arrow_back;
        b.C0802b c0802bS = c0802bV.S(i13);
        int i14 = h.ic_close_cross;
        arrayList.add(bVarG.i(c0802bS.O(i14).W("svg/wireinguide/dimmer/threeway/check_wifi_strength.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_gather_your_tool)).c0(context.getString(p.ks230_qig_gather_your_tools_msg)).V(context.getString(p.button_ready)).S(i13).O(i14).W("svg/wireinguide/common/wsd_01.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i15 = p.hs220_qig_turn_off_power;
        b.C0802b c0802bF0 = c0802b.f0(context.getString(i15));
        int i16 = p.hs220_qig_turn_off_power_detail;
        b.C0802b c0802bC02 = c0802bF0.c0(context.getString(i16));
        int i17 = p.hs220_qig_my_power_is_off;
        b.C0802b c0802bW = c0802bC02.V(context.getString(i17)).S(i13).O(i14).W("svg/wireinguide/common/wsd_02.svg");
        d.b bVar2 = new d.b();
        int i18 = f.text_body_danger_highlight;
        zn.d dVarC = bVar2.d(Integer.valueOf(i18)).e("Roboto/Roboto-Medium.ttf").c();
        int i19 = p.hs220_qig_turn_off_highlighted;
        arrayList.add(bVarG2.i(c0802bW.e0(zn.c.b(context, dVarC, context.getString(i16, context.getString(i19)), context.getString(i19))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_remove_wallplate)).c0(context.getString(p.three_way_switch_remove_the_wallplates_detail)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/common/wsd_03.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_expose_your_switch_wiring)).c0(context.getString(p.ks230_qig_remove_switch_wiring_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/expose_wiring.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kd_wire_guide_take_a_picture_title)).c0(context.getString(p.ks230_qig_snap_a_picture_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/snap_a_picture.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_power)).c0(context.getString(p.three_way_switch_double_check_power_detail)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/double_check_power.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarI = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.ks230_qig_three_way_wiring)).c0(context.getString(p.ks230_qig_three_way_wiring_msg_new)).V(context.getString(i12)).L(context.getString(p.button_i_need_help)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/three_way_wiring.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK")).e()).e());
        arrayList.add(new c.b().f("LabelTravelerWireFragment").e());
        arrayList.add(new c.b().f("DisconnectWiresFragment").e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF02 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_on_power));
        int i21 = p.ks230_qig_turn_on_power_msg;
        int i22 = p.text_turn_on_lowercase;
        int i23 = p.tws_safety_info_title1;
        arrayList.add(bVarG3.i(c0802bF02.c0(context.getString(i21, context.getString(i22), context.getString(i23))).V(context.getString(p.button_my_power_is_on)).S(i13).O(i14).W("svg/wireinguide/common/wsd_16.svg").e0(zn.c.e(context, new d.b().d(Integer.valueOf(i18)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i21, context.getString(i22), context.getString(i23)), context.getString(i22), context.getString(i23))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().f("IdentifyWireFragment").e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i15)).c0(context.getString(p.ks230_qig_turn_off_power_2_msg)).V(context.getString(i17)).S(i13).O(i14).W("svg/wireinguide/common/wsd_02.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.ks230_qig_label_line_wire)).c0(context.getString(p.ks230_qig_label_line_wire_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/label_line_wire.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.ks230_qig_label_load_wire)).c0(context.getString(p.ks230_label_load_wire_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/label_load_wire.svg").E()).h(new b.C0317b().e()).e());
        c.b bVar3 = new c.b();
        int i24 = j.fragment_common_page_with_svg_dual_buttons_template;
        c.b bVarG4 = bVar3.g(Integer.valueOf(i24));
        b.C0802b c0802bB0 = new b.C0802b().f0(context.getString(p.hs220_qig_do_you_have_neutral_wires)).c0(context.getString(p.ks230_qig_have_neutral_wires_msg)).V(context.getString(p.button_yes)).b0(context.getString(p.button_no));
        int i25 = h.btn_with_border_animation_pressed;
        Integer numValueOf = Integer.valueOf(i25);
        int i26 = h.btn_with_border_animation_unpressed;
        arrayList.add(bVarG4.i(c0802bB0.Y(new Pair(numValueOf, Integer.valueOf(i26))).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/neutral_wires.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_DEAD_END")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_neutral_wires)).c0(context.getString(p.hs220_qig_label_neutral_wires_detail)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/label_neutral_wires.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.ks230_qig_label_ground_wire)).c0(context.getString(p.ks230_qig_label_ground_wire_msg)).V(context.getString(i12)).S(i13).W("svg/wireinguide/common/wsd_09.svg").O(i14).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().f("ConnectWiresFragment").e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_wires)).c0(context.getString(p.ks230_qig_double_check_wires_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/common/wsd_14.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_install_smart_dimmer)).c0(context.getString(p.ks230_qig_install_msg)).V(context.getString(i12)).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/install_dimmer.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().f("TurnOnPowerFragment").e());
        arrayList.add(new c.b().g(Integer.valueOf(i24)).i(new b.C0802b().f0(context.getString(p.hs220_qig_attach_wallplate)).c0(context.getString(p.ks230_qig_attach_wall_plate)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(i25), Integer.valueOf(i26))).S(i13).O(i14).W("svg/wireinguide/dimmer/threeway/attach_wall_plate.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    private String l() {
        return lj.a.c() ? "https://www.tp-link.com/support/faq/3037" : "https://www.tp-link.com/support/faq/3400";
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f77457b = arrayList;
        arrayList.addAll(k(context));
        return k(context);
    }

    @Override // qi.c
    public List b() {
        return this.f77457b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        if (bVar.c() != null) {
            if (bVar.c().contains("LabelTravelerWireFragment")) {
                return LabelTravelerWireFragment.Od();
            }
            if (bVar.c().contains("ConnectWiresFragment")) {
                return ConnectWiresFragment.Od();
            }
            if (bVar.c().contains("TurnOnPowerFragment")) {
                return TurnOnPowerFragment.Od();
            }
            if (bVar.c().contains("GetStartedFragment")) {
                return GetStartedFragment.Od();
            }
            if (bVar.c().contains("DisconnectWiresFragment")) {
                return DisconnectWiresFragment.Od();
            }
            if (bVar.c().contains("IdentifyWireFragment")) {
                return IdentifyWireFragment.Od();
            }
        }
        return PagerStaticPageFragment.yd(bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SAFETY_INFORMATION_SCREEN".equalsIgnoreCase(str)) {
            return j(context);
        }
        if (str.startsWith("MODAL_SCREEN_EXTERNAL_LINK")) {
            return i();
        }
        if ("MODAL_SCREEN_DEAD_END".equalsIgnoreCase(str)) {
            return h(context);
        }
        if ("WireInGuideSwapTravelerFragment".equals(str)) {
            return WireInGuideSwapTravelerFragment.Ad();
        }
        return null;
    }
}
