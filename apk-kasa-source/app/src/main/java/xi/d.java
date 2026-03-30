package xi;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraHubChildLiteFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0016¨\u0006\u000f"}, d2 = {"Lxi/d;", "Lxi/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "l", "", "a", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "e", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f92762f = "lottie/featuretutorial/camera/camerahublite/watch_listen_talk.json";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f92763g = "lottie/featuretutorial/camera/camerahublite/maximize_battery_life.json";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f92764h = "lottie/featuretutorial/camera/camerahublite/activity_zone.json";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f92765i = "lottie/featuretutorial/camera/camerahublite/intruders_beware.json";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f92766j = "lottie/featuretutorial/camera/camerahublite/manual_capture.json";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(DeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
    }

    private final List<ti.b> l(Context context) {
        ArrayList arrayList = new ArrayList(i(context));
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_watch_listen_talk_back_title)).c0(context.getString(p.kc300_ftt_watch_listen_talk_back_description)).F(f92762f).E());
        int i11 = u7.j.fragment_common_page_with_animation_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_maximize_battery_life_title)).c0(context.getString(p.kc300_ftt_maximize_battery_life_description)).F(f92763g).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_activity_zones_title)).c0(context.getString(p.camera_first_time_tutorial_activity_zones_detail)).F(f92764h).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_intruders_beware_title)).c0(context.getString(p.kc310_ftt_intruders_beware_description)).F(f92766j).E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc300_ftt_manual_capture_title)).c0(context.getString(p.kc300_ftt_manual_capture_description)).F(f92765i).E()).g(Integer.valueOf(u7.j.fragment_common_page_with_animation_full_bleed_button_template)).e());
        arrayList.addAll(new ArrayList(h(context)));
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        List<ti.b> listL;
        j().addAll(super.a(context));
        if (context != null && (listL = l(context)) != null) {
            j().addAll(listL);
        }
        return j();
    }

    @Override // qi.c
    public List<?> b() {
        return j();
    }
}
