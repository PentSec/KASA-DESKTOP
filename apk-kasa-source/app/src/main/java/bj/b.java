package bj;

import android.content.Context;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: SmartPowerStripMiniFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011¨\u0006\u001b"}, d2 = {"Lbj/b;", "Lih/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "h", "a", "b", "Ljava/util/List;", "getFirstTimeTutorial", "()Ljava/util/List;", "setFirstTimeTutorial", "(Ljava/util/List;)V", "firstTimeTutorial", "", "c", "Ljava/lang/String;", "WELCOME_TO_DEVICE", "d", "GROUPS", "e", "BEYOND_KASA", "f", "SCENES_AND_ACTION", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<ti.b> firstTimeTutorial = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String WELCOME_TO_DEVICE = "svg/featuretutorial/powerstrip/kp303/welcome_to_device.svg";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String GROUPS = "svg/featuretutorial/powerstrip/common/groups.svg";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String BEYOND_KASA = "svg/featuretutorial/common/beyond_kasa.svg";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String SCENES_AND_ACTION = "lottie/featuretutorial/common/scenes_and_actions.json";

    private final List<ti.b> h(Context context) {
        String fileNameFromAssets;
        ArrayList arrayList = new ArrayList();
        KasaUserFormFactors kasaUserFormFactors = getKasaUserFormFactors();
        if (kasaUserFormFactors == null || (fileNameFromAssets = kasaUserFormFactors.getFileNameFromAssets(this.WELCOME_TO_DEVICE)) == null) {
            fileNameFromAssets = this.WELCOME_TO_DEVICE;
        }
        c.b bVarI = new c.b().i(new b.C0802b().f0(context != null ? context.getString(p.plug_hs300_ftt_welcome_title) : null).c0(context != null ? context.getString(p.plug_hs300_ftt_welcome_message) : null).W(fileNameFromAssets).E());
        int i11 = j.fragment_common_page_with_svg_template;
        c cVarE = bVarI.g(Integer.valueOf(i11)).e();
        kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE);
        c cVarE2 = new c.b().i(new b.C0802b().f0(context != null ? context.getString(p.plug_hs300_ftt_groups_title) : null).c0(context != null ? context.getString(p.plug_hs300_ftt_groups_message) : null).W(this.GROUPS).E()).g(Integer.valueOf(i11)).e();
        kotlin.jvm.internal.j.g(cVarE2, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE2);
        c cVarE3 = new c.b().i(new b.C0802b().f0(context != null ? context.getString(p.plug_hs300_ftt_scenes_and_actions_title) : null).c0(context != null ? context.getString(p.plug_hs300_ftt_scenes_and_actions_message) : null).F(this.SCENES_AND_ACTION).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e();
        kotlin.jvm.internal.j.g(cVarE3, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE3);
        c cVarE4 = new c.b().i(new b.C0802b().f0(context != null ? context.getString(p.plug_hs300_ftt_beyond_kasa_title) : null).c0(context != null ? context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(p.hs300_device_name)) : null).V(context != null ? context.getString(p.button_get_started) : null).W(this.BEYOND_KASA).M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e();
        kotlin.jvm.internal.j.g(cVarE4, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE4);
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        this.firstTimeTutorial.addAll(super.a(context));
        List<ti.b> listH = h(context);
        this.firstTimeTutorial = listH;
        return listH;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.firstTimeTutorial;
    }
}
