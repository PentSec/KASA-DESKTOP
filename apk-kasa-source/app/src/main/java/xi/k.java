package xi;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SpotPanTiltCameraFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lxi/k;", "Lxi/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "l", "a", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "e", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class k extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(DeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
    }

    private final List<ti.b> l(Context context) {
        ArrayList arrayList = new ArrayList();
        if (context != null) {
            arrayList.addAll(i(context));
        }
        c.b bVar = new c.b();
        int i11 = u7.j.fragment_common_page_with_animation_template;
        ti.c cVarE = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(context != null ? context.getString(p.kc110_ftt_look_around_title) : null).c0(context != null ? context.getString(p.kc110_ftt_look_around_desc) : null).F("lottie/featuretutorial/camera/spotcamera/pantilt/look_around.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE);
        ti.c cVarE2 = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context != null ? context.getString(p.kc100_ftt_event_alerts_title) : null).c0(context != null ? context.getString(p.kc100_ftt_event_alerts_message) : null).F("lottie/featuretutorial/camera/spotcamera/event_alert.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE2, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE2);
        ti.c cVarE3 = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context != null ? context.getString(p.kc100_ftt_recent_snapshots_title) : null).c0(context != null ? context.getString(p.kc100_ftt_recent_snapshots_message) : null).F("lottie/featuretutorial/camera/spotcamera/recent_snapshots.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE3, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE3);
        ti.c cVarE4 = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context != null ? context.getString(p.camera_kc200_manual_capture_title) : null).c0(context != null ? context.getString(p.camera_kc200_manual_capture_message) : null).F("lottie/featuretutorial/camera/manual_capture.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE4, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE4);
        ti.c cVarE5 = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context != null ? context.getString(p.kc100_ftt_activity_zones_title) : null).c0(context != null ? context.getString(p.camera_first_time_tutorial_activity_zones_detail) : null).F("lottie/featuretutorial/camera/activity_zone.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE5, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE5);
        ti.c cVarE6 = new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_animation_full_bleed_button_template)).i(new b.C0802b().f0(context != null ? context.getString(p.kc110_ftt_one_tap_presets_title) : null).c0(context != null ? context.getString(p.kc110_ftt_one_tap_presets_desc) : null).F("lottie/featuretutorial/camera/spotcamera/pantilt/one_tap_presets.json").E()).e();
        kotlin.jvm.internal.j.g(cVarE6, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE6);
        if (context != null) {
            arrayList.addAll(h(context));
        }
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.a(context));
        arrayList.addAll(l(context));
        k(arrayList);
        return arrayList;
    }

    @Override // qi.c
    public List<ti.b> b() {
        List<ti.b> listQ0;
        List<ti.b> listJ = j();
        return (listJ == null || (listQ0 = CollectionsKt___CollectionsKt.q0(listJ)) == null) ? new ArrayList() : listQ0;
    }
}
