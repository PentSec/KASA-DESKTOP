package zi;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.f;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: compiled from: SmartLightStrip400SeriesFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f93874b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kl430_welcome_to_device_title)).c0(context.getString(p.kl430_welcome_to_device_message)).W("svg/featuretutorial/lightstrip/400_welcome_to_device.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_template)).e());
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.kl430_easy_control_title)).c0(context.getString(p.kl400_easy_control_message)).F("lottie/featuretutorial/lightstrip/400_easy_control.json").M(true).E());
        int i11 = j.fragment_common_page_with_animation_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kl430_lightning_effect_title)).c0(context.getString(p.kl430_lightning_effect_message)).F("lottie/featuretutorial/lightstrip/400_lightning_effects.json").M(true).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kl430_one_tap_presets_title)).c0(context.getString(p.kl430_one_tap_presets_message)).F("lottie/featuretutorial/lightstrip/one_tap_presets.json").M(true).E()).g(Integer.valueOf(i11)).e());
        c.b bVar = new c.b();
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.light_strip_control_button_title));
        int i12 = p.light_strip_control_button_message;
        arrayList.add(bVar.i(c0802bF0.c0(context.getString(i12)).d0(3).e0(zn.c.b(context, new d.b().d(Integer.valueOf(f.text_body)).e("Roboto/Roboto-Medium.ttf").c(), context.getString(i12), context.getString(p.text_press_once), context.getString(p.text_press_twice), context.getString(p.text_presss_hold_5s), context.getString(p.text_presss_hold_10s))).V(context.getString(p.button_get_started)).W("svg/featuretutorial/lightstrip/control_button.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f93874b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f93874b;
    }
}
