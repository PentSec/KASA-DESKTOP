package aj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartIndoorPowerOutletFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f622b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_welcome_to_smart_outlet_title)).c0(context.getString(p.smart_outlet_welcome_to_smart_outlet_msg)).W("svg/featuretutorial/poweroutlet/welcome_to_indoor_smart_outlets.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_individual_control_title)).c0(context.getString(p.smart_outlet_individual_control_msg)).F("lottie/featuretutorial/poweroutlet/sofb.json").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(p.smart_outlet))).W("svg/featuretutorial/common/beyond_kasa.svg").M(false).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_works_with_alexa_title)).c0(context.getString(p.smart_outlet_works_with_alexa_msg)).V(context.getString(p.button_get_started)).W("svg/featuretutorial/poweroutlet/works_with_alexa.svg").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f622b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f622b;
    }
}
