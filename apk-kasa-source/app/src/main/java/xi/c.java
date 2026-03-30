package xi;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraHubChildFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends a {
    public c(DeviceContext deviceContext) {
        super(deviceContext);
    }

    private List<ti.b> l(Context context) {
        ArrayList arrayList = new ArrayList(i(context));
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_watch_listen_talk_back_title)).c0(context.getString(p.kc300_ftt_watch_listen_talk_back_description)).F("lottie/featuretutorial/camera/camerahub/watch_listen_talk.json").E());
        int i11 = u7.j.fragment_common_page_with_animation_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_maximize_battery_life_title)).c0(context.getString(p.kc300_ftt_maximize_battery_life_description)).F("lottie/featuretutorial/camera/camerahub/maximize_battery_life.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_activity_zones_title)).c0(context.getString(p.camera_first_time_tutorial_activity_zones_detail)).F("lottie/featuretutorial/camera/outdoor/activity_zone.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_scare_away_title)).c0(context.getString(p.kc300_ftt_scare_away_description)).F("lottie/featuretutorial/camera/camerahub/scare_away.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_intruders_beware_title)).c0(context.getString(p.kc300_ftt_intruders_beware_description)).F("lottie/featuretutorial/camera/camerahub/intruders_beware.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_manual_capture_title)).c0(context.getString(p.kc300_ftt_manual_capture_description)).F("lottie/featuretutorial/camera/outdoor/manual_capture.json").E()).g(Integer.valueOf(u7.j.fragment_common_page_with_animation_full_bleed_button_template)).e());
        arrayList.addAll(new ArrayList(h(context)));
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
    public List b() {
        return j();
    }
}
