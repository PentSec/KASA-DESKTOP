package cj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPlugTwoOutletFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f2040b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs107_ftt_welcome_title)).c0(context.getString(p.plug_hs107_ftt_welcome_message)).W("svg/featuretutorial/smartplug/welcome_to_smart_mini_2_outlets.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs107_ftt_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(p.smart_plug))).V(context.getString(p.button_get_started)).W("svg/featuretutorial/common/beyond_kasa.svg").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f2040b = arrayList;
        arrayList.addAll(h(context));
        return this.f2040b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f2040b;
    }
}
