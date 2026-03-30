package ik;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutDoorSmartPlugOneOutletPlacementTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f78584b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.outdoor_smart_plug_avoid_direct_sunlight_title));
        int i11 = p.install_guide_avoid_direct_sunlight_msg;
        int i12 = p.smart_plug_outdoor_smart_plug;
        c.b bVarI = bVar.i(c0802bF0.c0(context.getString(i11, context.getString(i12), context.getString(i12))).W("svg/placementtutorial/smartplug/outdoor/oneoutlet/avoid_direct_sunlight.svg").E());
        int i13 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i13)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_be_mindful_wifi_strength_title)).c0(context.getString(p.install_guide_be_mindful_of_Wi_Fi_strength_msg, context.getString(i12))).W("svg/placementtutorial/smartplug/outdoor/oneoutlet/be_mindful_of_wi_fi_strength.svg").E()).g(Integer.valueOf(i13)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.outdoor_smart_plug_rain_snow_and_ice_title)).c0(context.getString(p.install_guide_rain_snow_and_ice_msg, context.getString(i12))).F("lottie/placementtutorial/smartplug/outdoor/ospps_1.json").E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.outdoor_smart_plug_weatherproof_your_power_title)).c0(context.getString(p.install_guide_weatherproof_your_power_msg, context.getString(i12))).W("svg/placementtutorial/smartplug/outdoor/weatherproof_your_power.svg").E()).g(Integer.valueOf(i13)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.outdoor_smart_plug_physical_security_title)).c0(context.getString(p.install_guide_physical_security_msg, context.getString(i12))).W("svg/placementtutorial/smartplug/outdoor/oneoutlet/physical_security.svg").E()).g(Integer.valueOf(i13)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f78584b = arrayList;
        arrayList.addAll(h(context));
        return this.f78584b;
    }

    @Override // qi.c
    public List b() {
        return this.f78584b;
    }
}
