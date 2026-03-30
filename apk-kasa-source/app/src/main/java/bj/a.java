package bj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPowerStripFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f1308b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_welcome_title)).c0(context.getString(p.plug_hs300_ftt_welcome_message)).W("svg/featuretutorial/powerstrip/hs300/welcome_to_device.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_surge_protector_title)).c0(context.getString(p.plug_hs300_ftt_surge_protector_message)).W("svg/featuretutorial/powerstrip/hs300/surge_protector.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_energy_monitoring_title)).c0(context.getString(p.plug_hs300_ftt_energy_monitoring_message)).W("svg/featuretutorial/powerstrip/hs300/energy_monitoring.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_groups_title)).c0(context.getString(p.plug_hs300_ftt_groups_message)).W("svg/featuretutorial/powerstrip/common/groups.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_scenes_and_actions_title)).c0(context.getString(p.plug_hs300_ftt_scenes_and_actions_message)).F("lottie/featuretutorial/common/scenes_and_actions.json").E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs300_ftt_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(p.hs300_device_name))).V(context.getString(p.button_get_started)).W("svg/featuretutorial/common/beyond_kasa.svg").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f1308b = arrayList;
        arrayList.addAll(h(context));
        return this.f1308b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f1308b;
    }
}
