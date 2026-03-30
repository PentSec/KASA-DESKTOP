package cj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutdoorSmartBlePlugTwoOutletFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f2036b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.outdoor_smart_plug_welcome_to_smart_plug_title)).c0(context.getString(p.outdoor_smart_plug_welcome_to_smart_plug_detail)).W("svg/featuretutorial/smartplug/outdoorsmartplug/twooutlet/welcome_to_outdoor_smart_ble_plug.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_individual_control_title)).c0(context.getString(p.outdoor_smart_plug_individual_control_detail)).W("svg/featuretutorial/smartplug/outdoorsmartplug/twooutlet/outdoor_smart_plug_individual_control.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs107_ftt_scenes_and_actions_title)).c0(context.getString(p.plug_kp400_ftt_scenes_and_actions_message)).F("lottie/featuretutorial/common/scenes_and_actions.json").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs107_ftt_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(p.smart_plug_outdoor_smart_plug))).W("svg/featuretutorial/common/beyond_kasa.svg").V(context.getString(p.button_get_started)).M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f2036b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f2036b;
    }
}
