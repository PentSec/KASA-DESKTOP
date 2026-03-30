package kc;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.camera.persondetection.KasaCareFeatureNotEnabledFragment;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import x7.i;
import xk.b;

/* JADX INFO: compiled from: VideoSummaryFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f80763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f80764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f80765d;

    public a(DeviceContext deviceContext) {
        this.f80764c = deviceContext;
    }

    private List<b> h(Context context) {
        return k(context) ? j(context) : i(context);
    }

    private List<b> i(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_full_bleed_button_and_link_text_template)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_video_summary_title)).c0(context.getString(p.video_summary_first_time_tutorial_video_summary_detail)).F("lottie/featuretutorial/feature/videosummary/video_summary.json").V(context.getString(p.button_learn_more)).L(context.getString(p.button_got_it)).E()).f(KasaCareFeatureNotEnabledFragment.class.getName()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD)).e()).e());
        return arrayList;
    }

    private List<ti.b> j(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        c.b bVarI = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_video_summary_title)).c0(context.getString(p.video_summary_first_time_tutorial_video_summary_detail)).F("lottie/featuretutorial/feature/videosummary/video_summary.json").E());
        b.C0317b c0317b = new b.C0317b();
        PageNavigation.Action action = PageNavigation.Action.NAVIGATE_FORWARD;
        arrayList.add(bVarI.h(c0317b.h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_watching_a_summary_title)).c0(context.getString(p.video_summary_first_time_tutorial_watching_a_summary_detail)).F("lottie/featuretutorial/feature/videosummary/watching_a_summary.json").M(true).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_super_scrubbing_title)).c0(context.getString(p.video_summary_first_time_tutorial_super_scrubbing_detail)).F("lottie/featuretutorial/feature/videosummary/super_scrubbing.json").E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_view_individual_clips_title)).c0(context.getString(p.video_summary_first_time_tutorial_view_individual_clips_detail)).F("lottie/featuretutorial/feature/videosummary/view_individual_clips.json").M(true).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(action)).e()).e());
        arrayList.add(new c.b().g(Integer.valueOf(j.fragment_common_page_with_animation_full_bleed_button_template)).i(new b.C0802b().f0(context.getString(p.video_summary_first_time_tutorial_on_demand_summary_title)).c0(context.getString(p.video_summary_first_time_tutorial_on_demand_summary_detail)).V(context.getString(p.button_get_started)).F("lottie/featuretutorial/feature/videosummary/on_demand_summary.json").M(true).E()).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.EXIT)).e()).e());
        return arrayList;
    }

    private boolean k(Context context) {
        if (this.f80765d == null) {
            this.f80765d = (com.tplink.hellotp.features.kasacare.featurechecker.a) i.u().h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
        }
        DeviceContext deviceContext = this.f80764c;
        return deviceContext == null ? this.f80765d.b("kasacare.v3.features.video-summary.v1") : this.f80765d.c(deviceContext, "kasacare.v3.features.video-summary.v1");
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f80763b = arrayList;
        arrayList.addAll(h(context));
        return this.f80763b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f80763b;
    }

    @Override // ih.a, qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return (bVar.c() == null || !bVar.c().contains(KasaCareFeatureNotEnabledFragment.class.getName())) ? super.d(i11, bVar) : KasaCareFeatureNotEnabledFragment.Wd(bVar, "VideoSummary");
    }
}
