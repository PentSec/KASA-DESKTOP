package kl;

import android.content.Context;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideDeadEndFragment;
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

/* JADX INFO: compiled from: SmartSwitchWithSensorWireInGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f81100b;

    private Fragment h(Context context) {
        return WireInGuideDeadEndFragment.yd(new b.C0802b().f0(context.getString(p.hs220_qig_neutral_required)).W("svg/wireinguide/common/wsd_06_2.svg").c0(context.getString(p.tws_deadend_desc)).V(context.getString(p.button_exit_setup)).b0(context.getString(p.check_again)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).E(), "https://www.tp-link.com/us/faq-2101.html");
    }

    private List<ti.b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.hs220_qig_get_started)).c0(context.getString(p.hs220_qig_get_started_detail)).V(context.getString(p.kc_obd_install_start_btn_text_lower));
        int i12 = h.ic_arrow_back;
        b.C0802b c0802bS = c0802bV.S(i12);
        int i13 = h.ic_close_cross;
        arrayList.add(bVarG.i(c0802bS.O(i13).W("svg/wireinguide/smartswitch/switchwithsensor/get_started.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.wire_instructions_title_2)).c0(context.getString(p.wire_instructions_desc_2_1));
        int i14 = p.button_next;
        arrayList.add(bVarG2.i(c0802bC0.V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/check_wifi_strength.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_gather_your_tool)).c0(context.getString(p.hs220_qig_gather_your_tool_detail)).V(context.getString(p.button_ready)).S(i12).O(i13).W("svg/wireinguide/common/wsd_01.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_off_power));
        int i15 = p.hs220_qig_turn_off_power_detail;
        b.C0802b c0802bW = c0802bF0.c0(context.getString(i15)).V(context.getString(p.hs220_qig_my_power_is_off)).S(i12).O(i13).W("svg/wireinguide/common/wsd_02.svg");
        d.b bVar2 = new d.b();
        int i16 = f.text_body_danger_highlight;
        d dVarC = bVar2.d(Integer.valueOf(i16)).e("Roboto/Roboto-Medium.ttf").c();
        int i17 = p.hs220_qig_turn_off_highlighted;
        arrayList.add(bVarG3.i(c0802bW.e0(zn.c.b(context, dVarC, context.getString(i15, context.getString(i17)), context.getString(i17))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_remove_wallplate)).c0(context.getString(p.hs220_qig_remove_wallplate_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_03.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_expose_your_switch_wiring)).c0(context.getString(p.hs220_qig_expose_your_switch_wiring_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_04.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_power)).c0(context.getString(p.hs220_qig_double_check_power_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_05.svg").E()).h(new b.C0317b().e()).e());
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
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_neutral_wires)).c0(context.getString(p.hs220_qig_label_neutral_wires_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_07.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarI = new c.b().g(Integer.valueOf(i18)).i(new b.C0802b().f0(context.getString(p.hs220_qig_do_you_have_ground_wire)).c0(context.getString(p.hs220_qig_do_you_have_ground_wire_detail)).V(context.getString(i19)).b0(context.getString(i21)).Y(new Pair(Integer.valueOf(i22), Integer.valueOf(i23))).S(i12).O(i13).W("svg/wireinguide/common/wsd_08.svg").E());
        b.C0317b c0317bH = new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD));
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_JUMP;
        arrayList.add(bVarI.h(c0317bH.i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, new si.c(14))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_ground_wire)).c0(context.getString(p.hs220_qig_label_ground_wire_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_09.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG5 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i24 = p.hs200_qig_identity_and_label_the_live_load_wires_title;
        b.C0802b c0802bF02 = c0802b.f0(context.getString(i24));
        int i25 = p.hs200_qig_identity_and_label_the_live_load_wires_detail;
        arrayList.add(bVarG5.i(c0802bF02.c0(context.getString(i25)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/label_line_load.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG6 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b2 = new b.C0802b();
        int i26 = p.hs220_qig_disconnect_wires;
        b.C0802b c0802bF03 = c0802b2.f0(context.getString(i26));
        int i27 = p.hs220_qig_disconnect_wires_detail;
        arrayList.add(bVarG6.i(c0802bF03.c0(context.getString(i27)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/disconnect_wires_a.svg").E()).h(new b.C0317b().e()).e());
        c.b bVar4 = new c.b();
        int i28 = j.fragment_common_page_with_animation_template;
        c.b bVarG7 = bVar4.g(Integer.valueOf(i28));
        b.C0802b c0802b3 = new b.C0802b();
        int i29 = p.hs220_qig_connect_wires;
        b.C0802b c0802bF04 = c0802b3.f0(context.getString(i29));
        int i31 = p.hs200_qig_disconnect_wires_detail;
        arrayList.add(bVarG7.i(c0802bF04.c0(context.getString(i31)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/smartswitch/switchwithsensor/connect_the_wires_a.json").M(true).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, new si.c(17))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i24)).c0(context.getString(i25)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/label_line_load.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i26)).c0(context.getString(i27)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/disconnect_wires_b.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i28)).i(new b.C0802b().f0(context.getString(i29)).c0(context.getString(i31)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/smartswitch/switchwithsensor/connect_the_wires_b.json").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_wires)).c0(context.getString(p.hs220_qig_double_check_wires_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_14.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs200_qig_install_smart_switch)).c0(context.getString(p.hs200_qig_install_smart_switch_detail)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/smartswitch/switchwithsensor/install_switch.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG8 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF05 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_on_power));
        int i32 = p.hs200_qig_turn_on_power_detail;
        b.C0802b c0802bW2 = c0802bF05.c0(context.getString(i32)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/common/wsd_16.svg");
        d dVarC2 = new d.b().d(Integer.valueOf(i16)).e("Roboto/Roboto-Medium.ttf").c();
        int i33 = p.hs220_qig_turn_on_circuit_breaker_highlighted;
        arrayList.add(bVarG8.i(c0802bW2.e0(zn.c.e(context, dVarC2, context.getString(i32, context.getString(i33)), context.getString(i33))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i18)).i(new b.C0802b().f0(context.getString(p.hs220_qig_attach_wallplate)).c0(context.getString(p.hs200_qig_attach_wallplate_detail)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(i22), Integer.valueOf(i23))).S(i12).O(i13).W("svg/wireinguide/smartswitch/switchwithsensor/attach_wall_plate.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81100b = arrayList;
        arrayList.addAll(i(context));
        return this.f81100b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f81100b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_DEAD_END".equalsIgnoreCase(str)) {
            return h(context);
        }
        return null;
    }
}
