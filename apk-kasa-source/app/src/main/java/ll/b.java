package ll;

import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.HowManyNeutralWiresSelectionFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideSafetyInformationFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchCountSelectionFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchWireSelectionFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.UnExpectedWiresDeadEndFragment;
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

/* JADX INFO: compiled from: ThreeWaySwitchWireInGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f81994b;

    private Fragment h(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/en/faq-2009.html" + l(str));
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }

    private Fragment i(Context context) {
        return WireInGuideSafetyInformationFragment.yd(new b.C0802b().f0(context.getString(p.tws_safety_info_screen_title)).I(j.view_safety_information).S(h.ic_close_cross).E());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private Fragment j(Context context, String str) {
        b.C0802b c0802bK = new b.C0802b().V(context.getString(p.button_i_need_help)).b0(context.getString(p.check_again)).L(context.getString(p.button_exit_setup)).U(j.widget_style_floating_button_negative).a0(j.widget_style_floating_button_negative_with_border).Y(new Pair(Integer.valueOf(h.btn_negative_with_border_animation_pressed), Integer.valueOf(h.btn_negative_with_border_animation_unpressed))).K(j.widget_style_link_text_button_negative);
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2058147144:
                if (str.equals("INCOMPATIBLE_VOLTAGE")) {
                    b11 = 0;
                }
                break;
            case -1567155896:
                if (str.equals("INCOMPATIBLE_WIRING")) {
                    b11 = 1;
                }
                break;
            case -255348092:
                if (str.equals("NOT_A_THREE_WAY")) {
                    b11 = 2;
                }
                break;
            case 463048503:
                if (str.equals("NEUTRAL_REQUIRED")) {
                    b11 = 3;
                }
                break;
            case 688639609:
                if (str.equals("TOO_MANY_WIRES")) {
                    b11 = 4;
                }
                break;
            case 1365150744:
                if (str.equals("UNUSUAL_WIRING")) {
                    b11 = 5;
                }
                break;
        }
        String str2 = "https://www.tp-link.com/en/faq-2009.html";
        switch (b11) {
            case 0:
                c0802bK.f0(context.getString(p.three_way_switch_incompatible_voltage_title)).c0(context.getString(p.three_way_switch_incompatible_voltage_detail)).W("svg/wireinguide/smartswitch/threeway/unusual_wiring.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##unexpectedwires";
                break;
            case 1:
                c0802bK.f0(context.getString(p.three_way_switch_unexpected_wires_title)).c0(context.getString(p.three_way_switch_unexpected_wires_detail_3)).W("svg/wireinguide/smartswitch/threeway/unusual_wiring.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##unexpectedwires";
                break;
            case 2:
                c0802bK.f0(context.getString(p.three_way_switch_not_a_three_way_title)).c0(context.getString(p.three_way_switch_not_a_three_way_detail)).W("svg/wireinguide/smartswitch/threeway/not_a_three_way.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##unexpectedwires";
                break;
            case 3:
                c0802bK.f0(context.getString(p.hs220_qig_neutral_required)).c0(context.getString(p.tws_deadend_desc)).W("svg/wireinguide/common/wsd_06_2.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##neutralwiresdeadend";
                break;
            case 4:
                c0802bK.f0(context.getString(p.three_way_switch_unexpected_wires_title)).c0(context.getString(p.three_way_switch_unexpected_wires_detail_1)).W("svg/wireinguide/smartswitch/threeway/too_many_wires.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##unexpectedwires";
                break;
            case 5:
                c0802bK.f0(context.getString(p.three_way_switch_unexpected_wires_title)).c0(context.getString(p.three_way_switch_unexpected_wires_detail_2)).W("svg/wireinguide/smartswitch/threeway/unusual_wiring.svg");
                str2 = "https://www.tp-link.com/en/faq-2009.html##unexpectedwires";
                break;
        }
        return UnExpectedWiresDeadEndFragment.Ad(c0802bK.E(), str2);
    }

    private List<ti.b> k(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.hs220_qig_get_started)).c0(context.getString(p.hs220_qig_get_started_detail)).V(context.getString(p.kc_obd_install_start_btn_text_lower)).L(context.getString(p.tws_lets_start_subtext));
        int i12 = h.ic_arrow_back;
        b.C0802b c0802bW = c0802bL.S(i12).W("svg/wireinguide/smartswitch/get_started.svg");
        int i13 = h.ic_close_cross;
        c.b bVarI = bVarG.i(c0802bW.O(i13).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SAFETY_INFORMATION_SCREEN")).e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.wire_instructions_title_2)).c0(context.getString(p.wire_instructions_desc_2_1));
        int i14 = p.button_next;
        arrayList.add(bVarG2.i(c0802bC0.V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/check_wifi_strength.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_gather_your_tool)).c0(context.getString(p.hs220_qig_gather_your_tool_detail)).V(context.getString(p.button_ready)).S(i12).W("svg/wireinguide/common/wsd_01.svg").O(i13).E()).h(new b.C0317b().e()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_off_power));
        int i15 = p.hs220_qig_turn_off_power_detail;
        b.C0802b c0802bW2 = c0802bF0.c0(context.getString(i15)).V(context.getString(p.hs220_qig_my_power_is_off)).S(i12).W("svg/wireinguide/common/wsd_02.svg");
        d.b bVar2 = new d.b();
        int i16 = f.text_body_danger_highlight;
        d dVarC = bVar2.d(Integer.valueOf(i16)).e("Roboto/Roboto-Medium.ttf").c();
        int i17 = p.hs220_qig_turn_off_highlighted;
        arrayList.add(bVarG3.i(c0802bW2.e0(zn.c.b(context, dVarC, context.getString(i15, context.getString(i17)), context.getString(i17))).O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_remove_wallplate)).c0(context.getString(p.hs220_qig_remove_wallplate_detail)).V(context.getString(i14)).S(i12).W("svg/wireinguide/common/wsd_03.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_expose_your_switch_wiring)).c0(context.getString(p.three_way_switch_remove_your_switches_detail_1, context.getString(p.three_way_switch_remove_your_switches_detail_2))).V(context.getString(i14)).S(i12).W("svg/wireinguide/common/wsd_04.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_power)).c0(context.getString(p.three_way_switch_double_check_power_detail)).V(context.getString(i14)).S(i12).W("svg/wireinguide/common/wsd_05.svg").O(i13).E()).h(new b.C0317b().e()).e());
        c.b bVarG4 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bV = new b.C0802b().f0(context.getString(p.three_way_switch_three_way_wiring_title)).c0(context.getString(p.tws_three_way_wiring_detail)).V(context.getString(i14));
        int i18 = p.button_i_need_help;
        arrayList.add(bVarG4.i(c0802bV.L(context.getString(i18)).S(i12).W("svg/wireinguide/smartswitch/threeway/three_way_wiring.svg").O(i13).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK;##threewaywire")).e()).e());
        arrayList.add(new c.b().f(ThreeWaySwitchWireSelectionFragment.class.getName()).e());
        arrayList.add(new c.b().f(ThreeWaySwitchWireSelectionFragment.class.getName()).e());
        arrayList.add(new c.b().f(ThreeWaySwitchCountSelectionFragment.class.getName()).e());
        arrayList.add(new c.b().f(HowManyNeutralWiresSelectionFragment.class.getName()).e());
        c.b bVar3 = new c.b();
        int i19 = j.fragment_common_page_with_svg_dual_buttons_template;
        c.b bVarG5 = bVar3.g(Integer.valueOf(i19));
        b.C0802b c0802bF02 = new b.C0802b().f0(context.getString(p.three_way_switch_single_switch_title));
        int i21 = p.tws_single_switch_setup_detail;
        b.C0802b c0802bC02 = c0802bF02.c0(context.getString(i21));
        d dVarC2 = new d.b().d(Integer.valueOf(f.text_body)).e("Roboto/Roboto-Medium.ttf").c();
        int i22 = p.tws_single_switch_setup_detail_1;
        int i23 = p.tws_single_switch_setup_detail_2;
        arrayList.add(bVarG5.i(c0802bC02.e0(zn.c.b(context, dVarC2, context.getString(i21, context.getString(i22), context.getString(i23)), context.getString(i22), context.getString(i23))).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/single_switch_setup.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_neutral_wires)).c0(context.getString(p.hs220_qig_label_neutral_wires_detail)).V(context.getString(i14)).L(context.getString(i18)).S(i12).W("svg/wireinguide/common/wsd_07.svg").O(i13).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK;##neutralwire")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.tws_label_common_wire_title)).c0(context.getString(p.tws_label_common_wire_desc)).V(context.getString(i14)).L(context.getString(i18)).S(i12).W("svg/wireinguide/smartswitch/threeway/label_common_wire.svg").O(i13).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK;#Common Wires (Line and Load)")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.tws_label_traveler_wire_title)).c0(context.getString(p.tws_label_traveler_wire_desc)).V(context.getString(i14)).L(context.getString(i18)).S(i12).W("svg/wireinguide/smartswitch/threeway/label_traveler_wire.svg").O(i13).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK;##travelerwire")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_label_ground_wire)).c0(context.getString(p.hs220_qig_label_ground_wire_detail)).V(context.getString(i14)).L(context.getString(i18)).S(i12).W("svg/wireinguide/common/wsd_09.svg").O(i13).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_EXTERNAL_LINK;##groundwire")).e()).e());
        c.b bVarG6 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i24 = p.tws_snap_a_pic_title;
        b.C0802b c0802bF03 = c0802b.f0(context.getString(i24));
        int i25 = p.tws_snap_a_pic_desc;
        arrayList.add(bVarG6.i(c0802bF03.c0(context.getString(i25)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/snap_a_picture.svg").O(i13).E()).h(new b.C0317b().e()).e());
        c.b bVarG7 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b2 = new b.C0802b();
        int i26 = p.tws_disconnect_wire_title;
        b.C0802b c0802bF04 = c0802b2.f0(context.getString(i26));
        int i27 = p.hs220_qig_disconnect_wires_detail;
        arrayList.add(bVarG7.i(c0802bF04.c0(context.getString(i27)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/disconnect_the_wires_a.svg").O(i13).E()).h(new b.C0317b().e()).e());
        c.b bVarG8 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b3 = new b.C0802b();
        int i28 = p.tws_connect_wires_title;
        b.C0802b c0802bF05 = c0802b3.f0(context.getString(i28));
        int i29 = p.tws_connect_wires_with_screws;
        arrayList.add(bVarG8.i(c0802bF05.c0(context.getString(i29)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/connect_the_wires_with_screws.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(i28)).c0(context.getString(p.tws_connect_wires_with_nuts)).V(context.getString(i14)).S(i12).F("lottie/wireinguide/smartswitch/threeway/connect_the_wires_with_nuts.json").O(i13).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_JUMP, new si.c(25))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i24)).c0(context.getString(i25)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/snap_a_picture.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i26)).c0(context.getString(i27)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/disconnect_the_wires_b.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i28)).c0(context.getString(i29)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/connect_the_wires_with_screws.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i28)).c0(context.getString(p.tws_connect_neutral_wire_with_nuts)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/threeway/connect_the_wires_with_nuts.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs220_qig_double_check_wires)).c0(context.getString(p.hs220_qig_double_check_wires_detail)).V(context.getString(i14)).S(i12).W("svg/wireinguide/common/wsd_14.svg").O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.hs200_qig_install_smart_switch)).c0(context.getString(p.hs200_qig_install_smart_switch_detail)).V(context.getString(i14)).S(i12).W("svg/wireinguide/smartswitch/install_switch.svg").O(i13).E()).h(new b.C0317b().e()).e());
        c.b bVarG9 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF06 = new b.C0802b().f0(context.getString(p.hs220_qig_turn_on_power));
        int i31 = p.hs210_qig_turn_on_power_detail;
        b.C0802b c0802bW3 = c0802bF06.c0(context.getString(i31)).V(context.getString(i14)).S(i12).W("svg/wireinguide/common/wsd_16.svg");
        d dVarC3 = new d.b().d(Integer.valueOf(i16)).e("Roboto/Roboto-Medium.ttf").c();
        int i32 = p.hs220_qig_turn_on_circuit_breaker_highlighted;
        arrayList.add(bVarG9.i(c0802bW3.e0(zn.c.e(context, dVarC3, context.getString(i31, context.getString(i32)), context.getString(i32))).O(i13).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i19)).i(new b.C0802b().f0(context.getString(p.hs220_qig_attach_wallplate)).c0(context.getString(p.tws_attach_wallplates_desc)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(h.btn_with_border_animation_pressed), Integer.valueOf(h.btn_with_border_animation_unpressed))).S(i12).W("svg/wireinguide/smartswitch/attach_wall_plate.svg").O(i13).E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    private String l(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split(";");
        return strArrSplit.length == 2 ? strArrSplit[1] : "";
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f81994b = arrayList;
        arrayList.addAll(k(context));
        return this.f81994b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f81994b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        if (bVar.c() != null) {
            if (bVar.c().contains(ThreeWaySwitchWireSelectionFragment.class.getName())) {
                return ThreeWaySwitchWireSelectionFragment.Ze(i11 == 8);
            }
            if (bVar.c().contains(ThreeWaySwitchCountSelectionFragment.class.getName())) {
                return new ThreeWaySwitchCountSelectionFragment();
            }
            if (bVar.c().contains(HowManyNeutralWiresSelectionFragment.class.getName())) {
                return new HowManyNeutralWiresSelectionFragment();
            }
        }
        return super.d(i11, bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        return "MODAL_SAFETY_INFORMATION_SCREEN".equalsIgnoreCase(str) ? i(context) : str.startsWith("MODAL_SCREEN_EXTERNAL_LINK") ? h(str) : j(context, str);
    }
}
