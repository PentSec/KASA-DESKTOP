package gl;

import android.content.Context;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.AdditionalMountingHelpFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.CheckDoorbellAndChimeFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellCompatibilityFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.LocatingBreakerFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.MatchButtonFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.MatchChimeFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.NoSdCardBottomSheet;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.RemoveButtonFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.SelectDoorbellToReplaceFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.TakePictureFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideSafetyInformationFragment;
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

/* JADX INFO: compiled from: DoorbellCameraWireInGuideOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f76705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f76706c;

    public a(boolean z11) {
        this.f76706c = z11;
    }

    private Fragment h(Context context) {
        return AdditionalMountingHelpFragment.yd(new b.C0802b().f0(context.getString(p.kd_wire_guide_additional_mounting_help_title)).I(j.view_additional_mounting).S(h.ic_close_cross).E());
    }

    private Fragment i(Context context) {
        return NoSdCardBottomSheet.Lc();
    }

    private Fragment j(Context context) {
        return WireInGuideSafetyInformationFragment.yd(new b.C0802b().f0(context.getString(p.kd_wire_guide_doorbell_compatibility_title)).I(j.view_doorbell_compatility).S(h.ic_close_cross).E());
    }

    private Fragment k(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, str);
        return InstallGuideWithWebViewFragment.Jc(bundle);
    }

    private Fragment l(Context context) {
        return LocatingBreakerFragment.yd(new b.C0802b().f0(context.getString(p.kd_wire_guide_turn_off_power_need_help_title)).I(j.view_locating_breaker).S(h.ic_close_cross).E());
    }

    private List<ti.b> m(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bL = new b.C0802b().f0(context.getString(p.hs220_qig_get_started)).c0(context.getString(p.kd110_qig_get_started_detail)).V(context.getString(p.kc_obd_install_start_btn_text_lower)).L(context.getString(p.kd_lets_get_started_install_guide));
        int i12 = h.ic_arrow_back;
        b.C0802b c0802bS = c0802bL.S(i12);
        int i13 = h.ic_close_cross;
        c.b bVarI = bVarG.i(c0802bS.O(i13).W("svg/installguide/camera/doorbell/before_we_start_background.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.SHOW_MODAL;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "INSTALL_GUIDE_FAQ")).e()).e());
        c.b bVarG2 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bC0 = new b.C0802b().f0(context.getString(p.wire_instructions_title_3)).c0(context.getString(p.kd_wire_guide_tools_might_need));
        int i14 = p.button_next;
        arrayList.add(bVarG2.i(c0802bC0.V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/gather_tools.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().f(DoorbellCompatibilityFragment.class.getName()).e());
        arrayList.add(new c.b().f(CheckDoorbellAndChimeFragment.class.getName()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.schedule_turn_off_power)).c0(context.getString(p.kd_wire_guide_turn_off_power_message)).V(context.getString(p.button_my_power_is_off)).S(i12).O(i13).W("svg/wireinguide/doorbell/turn_off_power.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().f(MatchChimeFragment.class.getName()).e());
        arrayList.add(new c.b().f(TakePictureFragment.class.getName()).e());
        c.b bVarG3 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i15 = p.kd_wire_guide_electronic_chime_title;
        c.b bVarI2 = bVarG3.i(c0802b.f0(context.getString(i15)).c0(context.getString(p.kd_wire_guide_electronic_chime_message)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/jumper_electronic_chime_front.svg").E());
        b.C0317b c0317b2 = new b.C0317b();
        PageNavigation.Action action2 = PageNavigation.Action.NAVIGATE_JUMP;
        arrayList.add(bVarI2.h(c0317b2.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(9))).e()).e());
        c.b bVar2 = new c.b();
        int i16 = j.fragment_common_page_with_animation_template;
        c.b bVarG4 = bVar2.g(Integer.valueOf(i16));
        b.C0802b c0802b2 = new b.C0802b();
        int i17 = p.kd_wire_guide_install_the_jumper_wire_title;
        arrayList.add(bVarG4.i(c0802b2.f0(context.getString(i17)).c0(context.getString(p.kd_wire_guide_install_the_jumper_wire_message)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/install_the_jumper_2_wires.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        arrayList.add(new c.b().f(SelectDoorbellToReplaceFragment.class.getName()).e());
        c.b bVarG5 = new c.b().g(Integer.valueOf(i16));
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(i17));
        int i18 = p.kd_wire_guide_install_the_jumper_wire_message_three;
        int i19 = p.text_front_upper;
        int i21 = p.text_trans;
        int i22 = p.text_front;
        b.C0802b c0802bF = c0802bF0.c0(context.getString(i18, context.getString(i19), context.getString(i21), context.getString(i22))).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/install_the_jumper_3_wires.json");
        d.b bVar3 = new d.b();
        int i23 = f.text_body_danger_highlight;
        arrayList.add(bVarG5.i(c0802bF.e0(zn.c.a(context, bVar3.d(Integer.valueOf(i23)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i18, context.getString(i19), context.getString(i21), context.getString(i22)), n(context), context.getString(i19), context.getString(i21), context.getString(i22))).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        c.b bVarG6 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF02 = new b.C0802b().f0(context.getString(i17));
        int i24 = p.text_rear_upper;
        int i25 = p.text_rear;
        arrayList.add(bVarG6.i(c0802bF02.c0(context.getString(i18, context.getString(i24), context.getString(i21), context.getString(i25))).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/install_the_jumper_3_wires_rear.svg").e0(zn.c.a(context, new d.b().d(Integer.valueOf(i23)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i18, context.getString(i24), context.getString(i21), context.getString(i25)), n(context), context.getString(i24), context.getString(i21), context.getString(i25))).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        c.b bVarG7 = new c.b().g(Integer.valueOf(i11));
        b.C0802b c0802bF03 = new b.C0802b().f0(context.getString(i15));
        int i26 = p.kd_wire_guide_electronic_chime_message_rear_new;
        arrayList.add(bVarG7.i(c0802bF03.c0(context.getString(i26, context.getString(i19), context.getString(i21), context.getString(i22))).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/jumper_electronic_chime_front.svg").e0(zn.c.a(context, new d.b().d(Integer.valueOf(i23)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i26, context.getString(i19), context.getString(i21), context.getString(i22)), n(context), context.getString(i19), context.getString(i21), context.getString(i22))).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i15)).c0(context.getString(i26, context.getString(i24), context.getString(i21), context.getString(i25))).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/jumper_electronic_chime_rear.svg").e0(zn.c.a(context, new d.b().d(Integer.valueOf(i23)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i26, context.getString(i24), context.getString(i21), context.getString(i25)), n(context), context.getString(i24), context.getString(i21), context.getString(i25))).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(14))).e()).e());
        arrayList.add(new c.b().f(MatchButtonFragment.class.getName()).e());
        c.b bVarG8 = new c.b().g(Integer.valueOf(i16));
        b.C0802b c0802b3 = new b.C0802b();
        int i27 = p.kd_wire_guide_remove_button_title;
        b.C0802b c0802bF04 = c0802b3.f0(context.getString(i27));
        int i28 = p.kd_wire_guide_remove_button_message_1;
        arrayList.add(bVarG8.i(c0802bF04.c0(context.getString(i28)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/remove_button_1.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(17))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i16)).i(new b.C0802b().f0(context.getString(i27)).c0(context.getString(i28)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/remove_button_2.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(17))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kd_wire_guide_drill_pilot_holes_title)).c0(context.getString(p.kd_wire_guide_drill_pilot_holes_message)).V(context.getString(i14)).L(context.getString(p.button_i_need_help)).S(i12).O(i13).W("svg/wireinguide/doorbell/drill_pilot_holes.svg").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_ADDITIONAL_MOUNTING_SCREEN")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i16)).i(new b.C0802b().f0(context.getString(p.kd_wire_guide_sd_card_title)).c0(context.getString(p.kd_wire_guide_sd_card_message)).V(context.getString(p.kd_wire_guide_sd_card_button_1)).L(context.getString(p.person_detection_ftt_skip_person_detection)).S(i12).O(i13).F("lottie/wireinguide/doorbell/install_sd_card.json").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action, "MODAL_SCREEN_WIRE_IN_GUIDE_SKID_SD_CARD")).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i16)).i(new b.C0802b().f0(context.getString(p.kd_wire_guide_angled_wedge_title)).c0(context.getString(p.kd_wire_guide_angled_wedge_message)).V(context.getString(p.kd_wire_guide_angled_wedge_button_1)).L(context.getString(p.kd_wire_guide_angled_wedge_button_2)).S(i12).O(i13).F("lottie/wireinguide/doorbell/wedge_or_not_to_wedge.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(20))).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(21))).e()).e());
        c.b bVarG9 = new c.b().g(Integer.valueOf(i16));
        b.C0802b c0802b4 = new b.C0802b();
        int i29 = p.kc200_wall_mount_camera_install_wall_plate_title;
        arrayList.add(bVarG9.i(c0802b4.f0(context.getString(i29)).c0(context.getString(p.kd_wire_guide_install_the_wall_plate_message_1)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/install_the_wall_plate.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(22))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i29)).c0(context.getString(p.kd_wire_guide_install_the_wall_plate_message_2)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/install_the_wall_plate.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(22))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.tws_connect_wires_title)).c0(context.getString(p.kd_wire_guide_connect_the_wires_message)).V(context.getString(i14)).S(i12).O(i13).W("svg/wireinguide/doorbell/connect_the_wires.svg").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i16)).i(new b.C0802b().f0(context.getString(p.kd_wire_guide_affix_the_doorbell_title)).c0(context.getString(p.kd_wire_guide_affix_the_doorbell_message)).V(context.getString(i14)).S(i12).O(i13).F("lottie/wireinguide/doorbell/affix_the_doorbell.json").E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i16)).i(new b.C0802b().f0(context.getString(p.kd_install_guide_remove_doorbell_title)).c0(context.getString(p.kd_wire_guide_remove_doorbell_message)).V(context.getString(i14)).S(i12).O(i13).F("lottie/installguide/camera/doorbell/remove_doorbell.json").E()).h(new b.C0317b().e()).e());
        if (this.f76706c) {
            arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_dual_buttons_template)).i(new b.C0802b().f0(context.getString(p.schedule_turn_on_power)).c0(context.getString(p.kd_wire_guide_turn_on_power_message)).V(context.getString(p.text_all_set)).Y(new Pair(Integer.valueOf(h.btn_with_border_animation_pressed), Integer.valueOf(h.btn_with_border_animation_unpressed))).S(i12).O(i13).W("svg/wireinguide/doorbell/turn_on_power_2.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        } else {
            arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_dual_buttons_template)).i(new b.C0802b().f0(context.getString(p.schedule_turn_on_power)).c0(context.getString(p.kd_wire_guide_turn_on_power_message)).V(context.getString(p.hs220_qig_connect_to_wifi)).b0(context.getString(p.hs220_qig_connect_later)).Y(new Pair(Integer.valueOf(h.btn_with_border_animation_pressed), Integer.valueOf(h.btn_with_border_animation_unpressed))).S(i12).O(i13).W("svg/wireinguide/doorbell/turn_on_power_2.svg").E()).h(new b.C0317b().i(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        }
        return arrayList;
    }

    private int[] n(Context context) {
        if (o()) {
            return new int[]{2, 0, 1};
        }
        return null;
    }

    private boolean o() {
        return com.tplink.common.h.c().equals("ja") || com.tplink.common.h.c().equals("zh");
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f76705b = arrayList;
        arrayList.addAll(m(context));
        return this.f76705b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f76705b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        if (bVar.c() != null) {
            if (bVar.c().contains(MatchChimeFragment.class.getName())) {
                return MatchChimeFragment.je();
            }
            if (bVar.c().contains(MatchButtonFragment.class.getName())) {
                return MatchButtonFragment.de();
            }
            if (bVar.c().contains(TakePictureFragment.class.getName())) {
                return TakePictureFragment.de();
            }
            if (bVar.c().contains(RemoveButtonFragment.class.getName())) {
                return RemoveButtonFragment.Od();
            }
            if (bVar.c().contains(SelectDoorbellToReplaceFragment.class.getName())) {
                return SelectDoorbellToReplaceFragment.je();
            }
            if (bVar.c().contains(DoorbellCompatibilityFragment.class.getName())) {
                return DoorbellCompatibilityFragment.de();
            }
            if (bVar.c().contains(CheckDoorbellAndChimeFragment.class.getName())) {
                return CheckDoorbellAndChimeFragment.Sd();
            }
        }
        return super.d(i11, bVar);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        if ("MODAL_SCREEN_WIRE_IN_GUIDE_SKID_SD_CARD".equalsIgnoreCase(str)) {
            return i(context);
        }
        if ("INSTALL_GUIDE_FAQ".equalsIgnoreCase(str)) {
            return k("https://www.tp-link.com/support/faq/3308/");
        }
        if ("MODAL_DOORBELL_COMPATILITY_SCREEN".equalsIgnoreCase(str)) {
            return j(context);
        }
        if ("MODAL_LOCATING_CBREAKER_SCREEN".equalsIgnoreCase(str)) {
            return l(context);
        }
        if ("MODAL_ADDITIONAL_MOUNTING_SCREEN".equalsIgnoreCase(str)) {
            return h(context);
        }
        if ("DOORBELL_COMPATIBILITY_FAQ".equalsIgnoreCase(str)) {
            return k("https://www.tp-link.com/en/support/faq/3248/");
        }
        return null;
    }
}
