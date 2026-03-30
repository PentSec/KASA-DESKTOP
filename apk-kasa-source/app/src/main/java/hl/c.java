package hl;

import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideDeadEndFragment;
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

/* JADX INFO: compiled from: SmartDimmerWithSensorWireInGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f77456b;

    private Fragment h(Context context) {
        return WireInGuideDeadEndFragment.yd(new b.C0802b().f0(context.getString(p.hs220_qig_neutral_required)).W("svg/wireinguide/common/wsd_06_2.svg").c0(context.getString(p.hs220_qig_dead_end_detail)).V(context.getString(p.button_exit_setup)).b0(context.getString(p.check_again)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).E(), "https://www.tp-link.com/us/faq-2101.html");
    }

    private Fragment i() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/us/faq-2101.html");
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }

    private List<ti.b> j(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.hs220_qig_get_started)).c0(context.getString(p.hs220_qig_get_started_detail)).V(context.getString(p.kc_obd_install_start_btn_text_lower));
        int i12 = h.ic_arrow_back;
        b.C0802b c0802bS = c0802bV.S(i12);
        int i13 = h.ic_close_cross;
        arrayList.add(bVarG.i(c0802bS.O(i13).W("svg/wireinguide/dimmer/motionwithsensor/get_started.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_gather_your_tool)).c0(context.getString(p.hs220_qig_gather_your_tool_detail)).V(context.getString(p.button_ready)).S(i12).O(i13).W("svg/wireinguide/common/wsd_01.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_off_power));
        int i14 = p.hs220_qig_turn_off_power_detail;
        b.C0802b c0802bW = c0802bF0.c0(context.getString(i14)).V(context.getString(p.hs220_qig_my_power_is_off)).S(i12).O(i13).W("svg/wireinguide/common/wsd_02.svg");
        d.b bVar2 = new d.b();
        int i15 = f.text_body_danger_highlight;
        zn.d dVarC = bVar2.d(Integer.valueOf(i15)).e("Roboto/Roboto-Medium.ttf").c();
        int i16 = p.hs220_qig_turn_off_highlighted;
        arrayList.add(bVarG2.i(c0802bW.e0(zn.c.b(context, dVarC, context.getString(i14, context.getString(i16)), context.getString(i16))).E()).h(new b.C0317b().e()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.hs220_qig_remove_wallplate)).c0(context.getString(p.hs220_qig_remove_wallplate_detail));
        int i17 = p.button_next;
        arrayList.add(bVarG3.i(c0802bC0.V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_03.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_expose_your_switch_wiring)).c0(context.getString(p.hs220_qig_expose_your_switch_wiring_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_04.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_power)).c0(context.getString(p.hs220_qig_double_check_power_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_05.svg").E()).h(new b.C0317b().e()).e());
        c.b bVar3 = new c.b();
        int i18 = j.fragment_common_page_with_svg_dual_buttons_template;
        c.b bVarG4 = bVar3.g(Integer.valueOf(i18));
        b.C0802b c0802bC02 = new b.C0802b().f0(context.getString(p.hs220_qig_do_you_have_neutral_wires)).c0(context.getString(p.hs220_qig_do_you_have_neutral_wires_detail));
        int i19 = p.button_yes;
        b.C0802b c0802bV2 = c0802bC02.V(context.getString(i19));
        int i21 = p.button_no;
        b.C0802b c0802bB0 = c0802bV2.b0(context.getString(i21));
        int i22 = h.btn_with_border_animation_pressed;
        Integer numValueOf = Integer.valueOf(i22);
        int i23 = h.btn_with_border_animation_unpressed;
        arrayList.add(bVarG4.i(c0802bB0.Y(new Pair(numValueOf, Integer.valueOf(i23))).S(i12).O(i13).W("svg/wireinguide/common/wsd_06_1.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_DEAD_END")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_neutral_wires)).c0(context.getString(p.hs220_qig_label_neutral_wires_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_07.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i18)).i(new b.C0802b().f0(context.getString(p.hs220_qig_do_you_have_ground_wire)).c0(context.getString(p.hs220_qig_do_you_have_ground_wire_detail)).V(context.getString(i19)).b0(context.getString(i21)).Y(new Pair(Integer.valueOf(i22), Integer.valueOf(i23))).S(i12).O(i13).W("svg/wireinguide/common/wsd_08.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_JUMP, new si.c(10))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_ground_wire)).c0(context.getString(p.hs220_qig_label_ground_wire_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_09.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG5 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i24 = p.hs220_qig_turn_on_power;
        b.C0802b c0802bF02 = c0802b.f0(context.getString(i24));
        int i25 = p.hs220_qig_turn_power_off_details;
        arrayList.add(bVarG5.i(c0802bF02.c0(context.getString(i25)).V(context.getString(p.button_my_power_is_on)).S(i12).O(i13).W("svg/wireinguide/dimmer/wsd_10_1.svg").e0(zn.c.e(context, new d.b().d(Integer.valueOf(i15)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i25), context.getString(p.hs220_qig_turn_on_circuit_highlighted))).E()).h(new b.C0317b().e()).e());
        c.b bVarG6 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF03 = new b.C0802b().f0(context.getString(p.hs220_qig_identity_line_load));
        int i26 = p.hs220_qig_identity_line_load_detail;
        b.C0802b c0802bW2 = c0802bF03.c0(context.getString(i26)).V(context.getString(p.hs220_qig_wires_identified)).S(i12).O(i13).W("svg/wireinguide/dimmer/wsd_10_2.svg");
        zn.d dVarC2 = new d.b().d(Integer.valueOf(f.text_body)).e("Roboto/Roboto-Medium.ttf").c();
        int i27 = p.hs220_qig_line_wires_highlighted;
        int i28 = p.hs220_qig_load_wires_highlighted;
        arrayList.add(bVarG6.i(c0802bW2.e0(zn.c.b(context, dVarC2, context.getString(i26, context.getString(i27), context.getString(i28)), context.getString(i27), context.getString(i28))).E()).h(new b.C0317b().e()).e());
        c.b bVarG7 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF04 = new b.C0802b().f0(context.getString(p.hs220_qig_label_wires));
        int i29 = p.hs220_qig_label_wires_detail;
        int i31 = p.hs220_qig_turn_power_off_highlighted;
        arrayList.add(bVarG7.i(c0802bF04.c0(context.getString(i29, context.getString(i31))).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/wsd_11.svg").e0(zn.c.b(context, new d.b().d(Integer.valueOf(i15)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i29, context.getString(i31)), context.getString(i31))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_disconnect_wires)).c0(context.getString(p.hs220_qig_disconnect_wires_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/wsd_12.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG8 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b2 = new b.C0802b();
        int i32 = p.hs220_qig_connect_wires;
        b.C0802b c0802bF05 = c0802b2.f0(context.getString(i32));
        int i33 = p.hs220_qig_connect_wires_detail;
        arrayList.add(bVarG8.i(c0802bF05.c0(context.getString(i33)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/motionwithsensor/connect_the_wires.svg").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i32)).c0(context.getString(i33)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/motionwithsensor/connect_the_wires_2.svg").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i32)).c0(context.getString(i33)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/motionwithsensor/connect_the_wires_3.svg").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i32)).c0(context.getString(i33)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/motionwithsensor/connect_the_wires_4.svg").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_wires)).c0(context.getString(p.hs220_qig_double_check_wires_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_14.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_install_smart_dimmer)).c0(context.getString(p.hs220_qig_install_smart_dimmer_detail)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/dimmer/motionwithsensor/install_smart_dimmer.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG9 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF06 = new b.C0802b().f0(context.getString(i24));
        int i34 = p.hs220_qig_turn_on_power_detail;
        b.C0802b c0802bW3 = c0802bF06.c0(context.getString(i34)).V(context.getString(i17)).S(i12).O(i13).W("svg/wireinguide/common/wsd_16.svg");
        zn.d dVarC3 = new d.b().d(Integer.valueOf(i15)).e("Roboto/Roboto-Medium.ttf").c();
        int i35 = p.hs220_qig_turn_on_circuit_breaker_highlighted;
        arrayList.add(bVarG9.i(c0802bW3.e0(zn.c.e(context, dVarC3, context.getString(i34, context.getString(i35)), context.getString(i35))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i18)).i(new b.C0802b().f0(context.getString(p.hs220_qig_attach_wallplate)).c0(context.getString(p.hs220_qig_attach_wallplate_detail)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(i22), Integer.valueOf(i23))).S(i12).W("svg/wireinguide/dimmer/motionwithsensor/attach_wallplate.svg").O(i13).E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f77456b = arrayList;
        arrayList.addAll(j(context));
        return j(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f77456b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_DEAD_END".equalsIgnoreCase(str)) {
            return h(context);
        }
        if ("MODAL_SCREEN_EXTERNAL_LINK".equalsIgnoreCase(str)) {
            return i();
        }
        return null;
    }
}
