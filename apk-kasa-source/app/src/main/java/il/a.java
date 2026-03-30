package il;

import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideSafetyInformationFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartoutlet.SmartIndoorPowerOutletWireInGuideDeadEndFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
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

/* JADX INFO: compiled from: SmartIndoorPowerOutletWireInGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f78595b;

    private Fragment h(Context context) {
        return SmartIndoorPowerOutletWireInGuideDeadEndFragment.Wd(new b.C0802b().S(h.ic_arrow_back).f0(context.getString(p.kp200_qig_ground_wire_required)).W("svg/wireinguide/smartoutlet/wso_9_1_1.svg").c0(context.getString(p.kp200_qig_ground_wire_required_msg)).V(context.getString(p.button_exit_setup)).b0(context.getString(p.check_again)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).E(), "https://www.tp-link.com/us/faq-2101.html");
    }

    private Fragment i(Context context) {
        return SmartIndoorPowerOutletWireInGuideDeadEndFragment.Wd(new b.C0802b().S(h.ic_arrow_back).f0(context.getString(p.kp200_qig_ground_wire_required)).W("svg/wireinguide/smartoutlet/wso_9_2.svg").c0(context.getString(p.kp200_qig_ground_wire_required_msg)).V(context.getString(p.button_exit_setup)).b0(context.getString(p.check_again)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).E(), "https://www.tp-link.com/us/faq-2101.html");
    }

    private Fragment j() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/us/faq-2101.html");
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }

    private Fragment k(Context context) {
        return WireInGuideSafetyInformationFragment.yd(new b.C0802b().f0(context.getString(p.tws_safety_info_screen_title)).I(j.view_safety_information).S(h.ic_close_cross).E());
    }

    private List<ti.b> l(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.hs220_qig_get_started)).c0(context.getString(p.hs220_qig_get_started_detail)).V(context.getString(p.kc_obd_install_start_btn_text_lower)).L(context.getString(p.tws_lets_start_subtext));
        int i12 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i12).W("svg/wireinguide/smartoutlet/wso_1.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SAFETY_INFORMATION_SCREEN")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kp200_qig_switched_outlets)).c0(context.getString(p.kp200_qig_switched_outlets_msg)).V(context.getString(p.button_understand)).S(i12).W("svg/wireinguide/smartoutlet/wso_2.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_gather_your_tool)).c0(context.getString(p.hs220_qig_gather_your_tool_detail)).V(context.getString(p.button_ready)).S(i12).W("svg/wireinguide/smartoutlet/wso_3.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_off_power));
        int i13 = p.kp200_qig_turn_off_power_msg;
        b.C0802b c0802bW = c0802bF0.c0(context.getString(i13)).V(context.getString(p.hs220_qig_my_power_is_off)).S(i12).W("svg/wireinguide/smartoutlet/wso_4.svg");
        d.b bVar2 = new d.b();
        int i14 = f.text_body_danger_highlight;
        d dVarC = bVar2.d(Integer.valueOf(i14)).e("Roboto/Roboto-Medium.ttf").c();
        int i15 = p.hs220_qig_turn_off_highlighted;
        arrayList.add(bVarG2.i(c0802bW.e0(zn.c.b(context, dVarC, context.getString(i13, context.getString(i15)), context.getString(i15))).E()).h(new b.C0317b().e()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.hs220_qig_remove_wallplate)).c0(context.getString(p.hs220_qig_remove_wallplate_detail));
        int i16 = p.button_next;
        arrayList.add(bVarG3.i(c0802bC0.V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_5.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kp200_qig_expose_your_outlet_wiring)).c0(context.getString(p.kp200_qig_expose_your_outlet_wiring_msg)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_6.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_power)).c0(context.getString(p.hs220_qig_double_check_power_detail)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wsd_07.svg").E()).h(new b.C0317b().e()).e());
        c.b bVar3 = new c.b();
        int i17 = j.fragment_common_page_with_svg_dual_buttons_template;
        c.b bVarI2 = bVar3.g(Integer.valueOf(i17)).i(new b.C0802b().f0(context.getString(p.kp200_qig_choose_smart_outlet_type)).c0(context.getString(p.kp200_qig_choose_smart_outlet_type_msg)).V(context.getString(p.kp200_qig_outlet_type_one)).b0(context.getString(p.kp200_qig_outlet_type_two)).a0(j.widget_style_floating_bntton).S(i12).W("svg/wireinguide/smartoutlet/wso_8.svg").E());
        b.C0317b c0317b2 = new b.C0317b();
        PageNavigation.Action action2 = PageNavigation.Action.NAVIGATE_JUMP;
        arrayList.add(bVarI2.h(c0317b2.i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        c.b bVarG4 = new c.b().g(Integer.valueOf(i17));
        b.C0802b c0802b = new b.C0802b();
        int i18 = p.kp200_qig_do_you_have_a_ground_wire;
        b.C0802b c0802bF02 = c0802b.f0(context.getString(i18));
        int i19 = p.kp200_qig_do_you_have_a_ground_wire_msg;
        b.C0802b c0802bC02 = c0802bF02.c0(context.getString(i19));
        int i21 = p.button_yes;
        b.C0802b c0802bV = c0802bC02.V(context.getString(i21));
        int i22 = p.button_no;
        b.C0802b c0802bB0 = c0802bV.b0(context.getString(i22));
        int i23 = h.btn_with_border_animation_pressed;
        Integer numValueOf = Integer.valueOf(i23);
        int i24 = h.btn_with_border_animation_unpressed;
        arrayList.add(bVarG4.i(c0802bB0.Y(new Pair(numValueOf, Integer.valueOf(i24))).S(i12).W("svg/wireinguide/smartoutlet/wso_9_2.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_DEAD_END_V3")).e()).e());
        c.b bVarG5 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b2 = new b.C0802b();
        int i25 = p.kp200_qig_identify_line_and_neutral_wires;
        b.C0802b c0802bF03 = c0802b2.f0(context.getString(i25));
        int i26 = p.kp200_qig_identify_line_and_neutral_wires_msg;
        arrayList.add(bVarG5.i(c0802bF03.c0(context.getString(i26)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_10_2.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG6 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b3 = new b.C0802b();
        int i27 = p.hs220_qig_disconnect_wires;
        b.C0802b c0802bF04 = c0802b3.f0(context.getString(i27));
        int i28 = p.kp200_qig_disconnect_the_wires_msg;
        arrayList.add(bVarG6.i(c0802bF04.c0(context.getString(i28)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_11_2.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG7 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b4 = new b.C0802b();
        int i29 = p.hs220_qig_connect_wires;
        arrayList.add(bVarG7.i(c0802b4.f0(context.getString(i29)).c0(context.getString(p.kp200_qig_connect_the_wires_type_two_msg)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_12_2.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG8 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b5 = new b.C0802b();
        int i31 = p.hs220_qig_double_check_wires;
        arrayList.add(bVarG8.i(c0802b5.f0(context.getString(i31)).c0(context.getString(p.kp200_qig_double_check_wires_detail)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_13_2.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG9 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b6 = new b.C0802b();
        int i32 = p.kp200_qig_install_smart_outlet;
        b.C0802b c0802bF05 = c0802b6.f0(context.getString(i32));
        int i33 = p.kp200_qig_install_smart_outlet_msg;
        arrayList.add(bVarG9.i(c0802bF05.c0(context.getString(i33)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_14_2.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(22))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i17)).i(new b.C0802b().f0(context.getString(i18)).c0(context.getString(i19)).V(context.getString(i21)).b0(context.getString(i22)).Y(new Pair(Integer.valueOf(i23), Integer.valueOf(i24))).S(i12).W("svg/wireinguide/smartoutlet/wso_9_1.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_DEAD_END")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_ground_wire)).c0(context.getString(p.hs220_qig_label_ground_wire_detail)).V(context.getString(i16)).S(i12).W("svg/wireinguide/common/wsd_09.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i25)).c0(context.getString(i26)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_11_1.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG10 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF06 = new b.C0802b().f0(context.getString(p.hs220_qig_label_wires));
        int i34 = p.kp200_qig_label_the_wires_msg;
        b.C0802b c0802bW2 = c0802bF06.c0(context.getString(i34)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_12_1.svg");
        d dVarC2 = new d.b().d(Integer.valueOf(f.text_body)).e("Roboto/Roboto-Medium.ttf").c();
        int i35 = p.hs220_qig_line_wires_highlighted;
        int i36 = p.kp200_qig_label_the_wires_msg_highlight;
        arrayList.add(bVarG10.i(c0802bW2.e0(zn.c.b(context, dVarC2, context.getString(i34, context.getString(i35), context.getString(i36)), context.getString(i35), context.getString(i36))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i27)).c0(context.getString(i28)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wso_13_1.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(i29)).c0(context.getString(p.kp200_qig_connect_the_wires_msg)).V(context.getString(i16)).S(i12).F("lottie/wireinguide/smartoutlet/wso13.json").M(true).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i31)).c0(context.getString(p.hs220_qig_double_check_wires_detail)).V(context.getString(i16)).S(i12).W("svg/wireinguide/common/wsd_14.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i32)).c0(context.getString(i33)).V(context.getString(i16)).S(i12).W("svg/wireinguide/smartoutlet/wsd_17_k_1.svg").E()).h(new b.C0317b().e()).e());
        c.b bVarG11 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF07 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_on_power));
        int i37 = p.kp200_qig_turn_on_power_msg;
        b.C0802b c0802bW3 = c0802bF07.c0(context.getString(i37)).V(context.getString(p.button_my_power_is_on)).S(i12).W("svg/wireinguide/common/wsd_16.svg");
        d dVarC3 = new d.b().d(Integer.valueOf(i14)).e("Roboto/Roboto-Medium.ttf").c();
        int i38 = p.kp200_qig_turn_on_power_msg_highlight;
        arrayList.add(bVarG11.i(c0802bW3.e0(zn.c.e(context, dVarC3, context.getString(i37, context.getString(i38)), context.getString(i38))).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i17)).i(new b.C0802b().f0(context.getString(p.hs220_qig_attach_wallplate)).c0(context.getString(p.kp200_qig_attach_the_wallplate)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(i23), Integer.valueOf(i24))).S(i12).W("svg/wireinguide/smartoutlet/wsd_19_k_1.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f78595b = arrayList;
        arrayList.addAll(l(context));
        return l(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f78595b;
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_DEAD_END".equalsIgnoreCase(str)) {
            return h(context);
        }
        if ("MODAL_SCREEN_DEAD_END_V3".equalsIgnoreCase(str)) {
            return i(context);
        }
        if ("MODAL_SAFETY_INFORMATION_SCREEN".equalsIgnoreCase(str)) {
            return k(context);
        }
        if ("MODAL_SCREEN_EXTERNAL_LINK".equalsIgnoreCase(str)) {
            return j();
        }
        return null;
    }
}
