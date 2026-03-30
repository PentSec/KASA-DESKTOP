package yi;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartDimmerWithSensorFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f93386b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_welcome_title)).c0(context.getString(p.hs220_ftt_welcome_message)).W("lottie/featuretutorial/dimmer/welcome_ks220.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.smart_control)).c0(context.getString(p.ks220_ftt_smart_mode_message)).W("lottie/featuretutorial/dimmer/smart_mode_dimmer.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_scenes_and_actions_title)).c0(context.getString(p.ftt_scenes_and_actions_message, context.getString(p.smart_dimmer))).F("lottie/featuretutorial/dimmer/scenes_and_actions_dimmer.json").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_advanced_settings_title)).c0(context.getString(p.hs220_ftt_advanced_settings_message)).V(context.getString(p.button_get_started)).I(j.view_image_content_template).H(h.graphic_advanced_settings).E()).g(Integer.valueOf(j.fragment_common_page_with_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f93386b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f93386b;
    }
}
