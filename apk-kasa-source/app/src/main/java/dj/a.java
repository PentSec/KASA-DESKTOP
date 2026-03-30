package dj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartSwitchWithSensorFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f74773b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        b.C0802b c0802b = new b.C0802b();
        int i11 = p.ks200_welcome_to_device_title;
        int i12 = p.smart_switch;
        c.b bVarI = bVar.i(c0802b.f0(context.getString(i11, context.getString(i12))).c0(context.getString(p.ftt_welcome_message, context.getString(i12))).W("lottie/featuretutorial/dimmer/welcome_ks200.svg").E());
        int i13 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i13)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_control)).c0(context.getString(p.ks220_ftt_smart_mode_message)).W("lottie/featuretutorial/dimmer/smart_mode_dimmer.svg").E()).g(Integer.valueOf(i13)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_scenes_and_actions_title)).c0(context.getString(p.ftt_scenes_and_actions_message, context.getString(i12))).F("lottie/featuretutorial/dimmer/scenes_and_actions_dimmer.json").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_outlet_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(i12))).V(context.getString(p.button_get_started)).W("svg/featuretutorial/common/beyond_kasa.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f74773b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List b() {
        return this.f74773b;
    }
}
