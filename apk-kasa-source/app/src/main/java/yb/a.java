package yb;

import android.content.Context;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: CameraCVRFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001d"}, d2 = {"Lyb/a;", "Lih/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "h", "a", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "guidePages", "", "c", "Ljava/lang/String;", "getTWENTYFOUR_SEVEN_RECORDING", "()Ljava/lang/String;", "TWENTYFOUR_SEVEN_RECORDING", "d", "getZOOM_IN_AND_OUT", "ZOOM_IN_AND_OUT", "e", "getDETECTED_EVENTS", "DETECTED_EVENTS", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public List<b> guidePages;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String TWENTYFOUR_SEVEN_RECORDING = "lottie/featuretutorial/feature/cvr/cvr_feature_tutorial.json";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String ZOOM_IN_AND_OUT = "lottie/featuretutorial/feature/cvr/zoom_in_and_out.json";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String DETECTED_EVENTS = "lottie/featuretutorial/feature/cvr/detected_events.json";

    private final List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        if (context == null) {
            return arrayList;
        }
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarI = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.camera_cvr_title)).c0(context.getString(p.camera_cvr_ftt_cvr_description)).F(this.TWENTYFOUR_SEVEN_RECORDING).E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        c cVarE = bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e();
        kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE);
        c cVarE2 = new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.camera_cvr_ftt_zoom_in_and_out_title)).c0(context.getString(p.camera_cvr_ftt_zoom_in_and_out_description)).F(this.ZOOM_IN_AND_OUT).M(true).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e();
        kotlin.jvm.internal.j.g(cVarE2, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE2);
        c cVarE3 = new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_full_bleed_button_template)).i(new b.C0802b().f0(context.getString(p.camera_cvr_ftt_detected_events_title)).c0(context.getString(p.camera_cvr_ftt_detected_events_description)).F(this.DETECTED_EVENTS).M(true).V(context.getString(p.button_get_started)).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e();
        kotlin.jvm.internal.j.g(cVarE3, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE3);
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        j(new ArrayList());
        i().addAll(super.a(context));
        i().addAll(h(context));
        return i();
    }

    @Override // qi.c
    public List<ti.b> b() {
        return i();
    }

    public final List<ti.b> i() {
        List<ti.b> list = this.guidePages;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.j.y("guidePages");
        return null;
    }

    public final void j(List<ti.b> list) {
        kotlin.jvm.internal.j.h(list, "<set-?>");
        this.guidePages = list;
    }
}
