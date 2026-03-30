package xi;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.featuretutorial.camera.KasaCareWelcomeFragment;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import ti.c;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: AbstractOnboardingCameraFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \u00072\u00020\u0001:\u0001\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\bH\u0004J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\bH\u0004R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lxi/a;", "Lih/a;", "", "page", "Lti/b;", "pageViewModel", "Landroidx/fragment/app/Fragment;", "d", "Landroid/content/Context;", "context", "", "i", "h", "", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "firstTimeTutorial", "Lcom/tplinkra/iot/devices/DeviceContext;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<ti.b> firstTimeTutorial;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    public a(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.firstTimeTutorial = new ArrayList();
        this.deviceContext = deviceContext;
    }

    @Override // ih.a, qi.b, qi.c
    public Fragment d(int page, ti.b pageViewModel) {
        String strC;
        if (pageViewModel != null && (strC = pageViewModel.c()) != null) {
            String name = KasaCareWelcomeFragment.class.getName();
            kotlin.jvm.internal.j.g(name, "KasaCareWelcomeFragment::class.java.name");
            if (StringsKt__StringsKt.F(strC, name, false, 2, null)) {
                KasaCareWelcomeFragment kasaCareWelcomeFragmentLe = KasaCareWelcomeFragment.le(this.deviceContext);
                kotlin.jvm.internal.j.g(kasaCareWelcomeFragmentLe, "newInstance(deviceContext)");
                return kasaCareWelcomeFragmentLe;
            }
        }
        Fragment fragmentD = super.d(page, pageViewModel);
        kotlin.jvm.internal.j.g(fragmentD, "super.createFragmentFor(page, pageViewModel)");
        return fragmentD;
    }

    protected final List<ti.b> h(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        ArrayList arrayList = new ArrayList();
        if (td0.b.m(this.deviceContext, "traits.devices.ContinuousVideoRecording")) {
            ti.c cVarE = new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_animation_full_bleed_button_template)).i(new b.C0802b().f0(context.getString(p.camera_check_recorded_videos)).c0(context.getString(p.camera_with_sd_card_check_recorded_videos_detail)).F("lottie/cvrsetting/cvr_introduction_animation.json").V(context.getString(p.button_get_started)).E()).e();
            kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …                 .build()");
            arrayList.add(cVarE);
        } else {
            ti.c cVarE2 = new c.b().g(Integer.valueOf(u7.j.fragment_common_page_with_animation_full_bleed_button_template)).i(new b.C0802b().f0(context.getString(p.camera_check_recorded_videos)).c0(context.getString(p.camera_without_sd_card_check_recorded_videos_detail)).F("lottie/featuretutorial/camera/check_recorded_videos.json").V(context.getString(p.button_get_started)).E()).e();
            kotlin.jvm.internal.j.g(cVarE2, "Builder()\n              …                 .build()");
            arrayList.add(cVarE2);
        }
        return arrayList;
    }

    protected final List<ti.b> i(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        ArrayList arrayList = new ArrayList();
        ti.c cVarE = new c.b().f(KasaCareWelcomeFragment.class.getName()).e();
        kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE);
        return arrayList;
    }

    protected final List<ti.b> j() {
        return this.firstTimeTutorial;
    }

    protected final void k(List<ti.b> list) {
        kotlin.jvm.internal.j.h(list, "<set-?>");
        this.firstTimeTutorial = list;
    }
}
