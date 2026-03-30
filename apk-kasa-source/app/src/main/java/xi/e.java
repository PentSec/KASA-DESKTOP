package xi;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: DoorbellCamFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends a {
    public e(DeviceContext deviceContext) {
        super(deviceContext);
    }

    private List<ti.b> l(Context context) {
        ArrayList arrayList = new ArrayList(i(context));
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kd110_ftt_quick_response_title)).c0(context.getString(p.kd110_ftt_quick_response_message)).F("lottie/featuretutorial/camera/doorbell/quick_responses.json").E()).g(Integer.valueOf(u7.j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kd110_ftt_do_not_disturb_title)).c0(context.getString(p.kd110_ftt_do_not_disturb_message)).W("svg/featuretutorial/camera/doorbell/do_not_disturb.svg").E()).g(Integer.valueOf(u7.j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        arrayList.addAll(h(context));
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        arrayList.addAll(l(context));
        k(arrayList);
        return arrayList;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return j();
    }
}
