package yi;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartBleDimmerFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f93384b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_welcome_title)).c0(context.getString(p.hs220_ftt_welcome_message)).W("svg/featuretutorial/smartswitch/welcome_dimmer_ks220.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_template)).e());
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_tap_to_toggle_title)).c0(context.getString(p.hs220_ftt_tap_to_toggle_message)).F("lottie/featuretutorial/dimmer/tap_toggle_dimmer_ks220.json").E());
        int i11 = j.fragment_common_page_with_animation_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_adjust_brightness_title)).c0(context.getString(p.hs220_ftt_adjust_brightness_message)).F("lottie/featuretutorial/dimmer/adjust_brightness_dimmer_ks220.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_long_press_title)).c0(context.getString(p.ks230_ftt_long_press_message)).F("lottie/featuretutorial/dimmer/long_press_dimmer_ks220.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_double_tap_title)).c0(context.getString(p.hs220_ftt_double_tap_message)).F("lottie/featuretutorial/dimmer/double_tap_dimmer_ks220.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_scenes_and_actions_title)).c0(context.getString(p.hs220_ftt_scenes_and_actions_message)).F("lottie/featuretutorial/dimmer/scenes_and_actions_dimmer.json").M(false).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_advanced_settings_title)).c0(context.getString(p.hs220_ftt_advanced_settings_message)).V(context.getString(p.button_get_started)).I(j.view_image_content_template).H(h.graphic_advanced_settings).E()).g(Integer.valueOf(j.fragment_common_page_with_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f93384b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f93384b;
    }
}
