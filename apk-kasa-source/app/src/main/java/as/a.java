package as;

import android.content.Context;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import xk.b;

/* JADX INFO: compiled from: SmartDimmerFanFeatureTutorial.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f851b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(R.string.hs220_ftt_adjust_brightness_title)).c0(context.getString(R.string.ftt_ks240_adjust_brightness_message)).W("svg/featuretutorial/dimmerfan/touch_adjust_brightness.svg").E());
        Integer numValueOf = Integer.valueOf(R.layout.fragment_common_page_with_svg_template);
        arrayList.add(bVarI.g(numValueOf).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(R.string.ftt_ks240_adjust_fan_speed_title)).c0(context.getString(R.string.ftt_ks240_adjust_fan_speed_message, 1, 4)).W("svg/featuretutorial/dimmerfan/touch_adjust_fan_speed.svg").E()).g(numValueOf).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(R.string.hs220_ftt_scenes_and_actions_title)).c0(context.getString(R.string.hs220_ftt_scenes_and_actions_message)).V(context.getString(R.string.button_get_started)).F("lottie/featuretutorial/dimmer/scenes_and_actions_dimmer.json").M(false).E()).g(Integer.valueOf(R.layout.fragment_common_page_with_animation_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f851b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f851b;
    }
}
