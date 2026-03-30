package oi;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.chimepair.StartChimePairFragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: DoorbellChimePairOnboardingPager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends qi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f84176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f84177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DeviceContext f84178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f84179e;

    public a(DeviceContext deviceContext, boolean z11, String str) {
        this.f84178d = deviceContext;
        this.f84177c = z11;
        this.f84179e = str;
    }

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i12 = p.kd_settings_setup_pair_your_chime_title;
        b.C0802b c0802bL = c0802b.f0(context.getString(i12)).c0(context.getString(p.kd_settings_setup_pair_your_chime_message)).V(context.getString(p.kd_settings_setup_pair_your_chime_button_1)).L(this.f84177c ? context.getString(p.kd_settings_setup_pair_your_chime_button_2) : "");
        int i13 = h.ic_arrow_back;
        c.b bVarI = bVarG.i(c0802bL.S(i13).W("svg/chimepair/pair_your_chime.svg").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.FINISH_NOW;
        arrayList.add(bVarI.h(c0317b.g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().f(StartChimePairFragment.class.getName()).e());
        c.b bVar2 = new c.b();
        int i14 = j.fragment_common_page_empty_template;
        c.b bVarG2 = bVar2.g(Integer.valueOf(i14));
        b.C0802b c0802b2 = new b.C0802b();
        int i15 = p.kd_setting_chime_pair_not_ring;
        b.C0802b c0802bF0 = c0802b2.f0(context.getString(i15));
        int i16 = j.view_chime_pair_not_ring;
        b.C0802b c0802bI = c0802bF0.I(i16);
        int i17 = h.ic_close_cross;
        arrayList.add(bVarG2.i(c0802bI.S(i17).E()).h(new b.C0317b().e()).e());
        c.b bVarI2 = new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_template)).i(new b.C0802b().f0(context.getString(i12)).c0(context.getString(p.doorbell_pair_chime_msg2, 30)).V(context.getString(p.button_next)).L(context.getString(i15)).S(i13).F("lottie/settingsetup/chimepair/pairing.json").E());
        b.C0317b c0317b2 = new b.C0317b();
        PageNavigation.Action action2 = PageNavigation.Action.NAVIGATE_JUMP;
        arrayList.add(bVarI2.h(c0317b2.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(5))).g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action2, new si.c(4))).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i14)).i(new b.C0802b().f0(context.getString(i15)).I(i16).S(i17).E()).h(new b.C0317b().e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.kd_settings_setup_successfully_paired_title)).c0(context.getString(p.kd_settings_setup_successfully_paired_message)).V(context.getString(p.button_done)).S(i13).W("svg/chimepair/success_paird_chime.svg").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f84176b = arrayList;
        arrayList.addAll(h(context));
        return this.f84176b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f84176b;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(StartChimePairFragment.class.getName())) ? super.d(i11, bVar) : StartChimePairFragment.ne(this.f84179e);
    }

    @Override // qi.b, qi.c
    public Fragment f(Context context, String str) {
        return null;
    }
}
