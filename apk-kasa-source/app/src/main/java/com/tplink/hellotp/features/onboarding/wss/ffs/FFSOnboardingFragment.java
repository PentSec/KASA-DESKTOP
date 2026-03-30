package com.tplink.hellotp.features.onboarding.wss.ffs;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ln.b;
import pl.h;
import pl.i;
import pl.l;
import pl.m;
import pl.o;
import u7.p;
import xk.b;
import zd0.a;

/* JADX INFO: compiled from: FFSOnboardingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 62\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u00017B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\u001a\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0018\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010#\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0018\u00103\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/FFSOnboardingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lpl/i;", "Lpl/h;", "Lpl/m;", "Lpf0/j;", "Od", "Gd", "", "show", "L6", "Lpl/l;", "ffsOnboardingInterface", "g1", "onBackPressed", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onResume", "onPause", "view", "onViewCreated", "Ld", "lc", "", HitTask.PushType.MESSAGE, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "J8", "q5", "authorizationUrl", "ed", "i", "Lpl/l;", "k", "Z", "isNextClicked", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "discoveredFFSDeviceContext", "p", "Ljava/lang/String;", "q", "ffSOnboardingError", "r", "Ljava/lang/Boolean;", "ffsLocalDiscoveryTimeout", "<init>", "()V", "v", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FFSOnboardingFragment extends AbstractMvpFragment<i, h<i>> implements i, m {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f20160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f20161x;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l ffsOnboardingInterface;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isNextClicked;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext discoveredFFSDeviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String authorizationUrl;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String ffSOnboardingError;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Boolean ffsLocalDiscoveryTimeout;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f20168s = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FFSOnboardingFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/FFSOnboardingFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "POWER_UP_ANIMATION", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return FFSOnboardingFragment.f20160w;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = FFSOnboardingFragment.class.getSimpleName();
        j.g(simpleName, "FFSOnboardingFragment::class.java.simpleName");
        f20160w = simpleName;
        f20161x = simpleName + ".TAG_PROGRESS_FULL_SCREEN_DIALOG";
    }

    private final void Gd() {
        L6(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void L6(boolean z11) {
        if (z11) {
            b.a((AppCompatActivity) getActivity(), f20161x, true);
        } else {
            b.g((AppCompatActivity) getActivity(), f20161x);
        }
    }

    private final void Od() {
        this.isNextClicked = true;
        DeviceContext deviceContext = this.discoveredFFSDeviceContext;
        if (deviceContext == null) {
            L6(true);
            return;
        }
        String str = this.authorizationUrl;
        if (str != null) {
            ed(str, deviceContext);
            return;
        }
        String str2 = this.ffSOnboardingError;
        if (str2 != null) {
            J8(str2, deviceContext);
        } else {
            q5(deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(FFSOnboardingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(FFSOnboardingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Gd();
    }

    @Override // pl.i
    public void J8(String message, DeviceContext deviceContext) {
        j.h(message, "message");
        j.h(deviceContext, "deviceContext");
        this.ffSOnboardingError = message;
        this.discoveredFFSDeviceContext = deviceContext;
        if (this.isNextClicked) {
            L6(false);
            l lVar = this.ffsOnboardingInterface;
            if (lVar != null) {
                lVar.ne(deviceContext, false);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public h<i> i1() {
        a aVarT = a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        OnboardingDiscoveryTimeoutPersistence.Companion companion = OnboardingDiscoveryTimeoutPersistence.INSTANCE;
        Application applicationE = x7.i.e();
        j.g(applicationE, "getApplication()");
        return new o(aVarT, companion.a(applicationE));
    }

    public void _$_clearFindViewByIdCache() {
        this.f20168s.clear();
    }

    @Override // pl.i
    public void ed(String authorizationUrl, DeviceContext deviceContext) {
        j.h(authorizationUrl, "authorizationUrl");
        j.h(deviceContext, "deviceContext");
        this.discoveredFFSDeviceContext = deviceContext;
        this.authorizationUrl = authorizationUrl;
        if (this.isNextClicked) {
            L6(false);
            l lVar = this.ffsOnboardingInterface;
            if (lVar != null) {
                lVar.T3(authorizationUrl, deviceContext);
            }
        }
    }

    @Override // pl.m
    public void g1(l ffsOnboardingInterface) {
        j.h(ffsOnboardingInterface, "ffsOnboardingInterface");
        this.ffsOnboardingInterface = ffsOnboardingInterface;
    }

    @Override // pl.i
    public void lc() {
        this.ffsLocalDiscoveryTimeout = Boolean.TRUE;
        if (this.isNextClicked) {
            L6(false);
            l lVar = this.ffsOnboardingInterface;
            if (lVar != null) {
                lVar.j5("FFS Local discovery timeout.");
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_common_page_with_animation_template, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((h) this.f22611g).R2();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((h) this.f22611g).R5();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) this.f21517a.h().get(KasaUserFormFactors.class);
        kasaUserFormFactors.init();
        aVar.d(new b.C0802b().f0(getString(p.smart_plug_mini_power_up_title)).c0(getString(p.ffs_device_power_up_description, getString(p.smart_plug))).V(getString(p.button_next)).T(new View.OnClickListener() { // from class: pl.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FFSOnboardingFragment.Sd(this.f86710a, view2);
            }
        }).F(kasaUserFormFactors.getFileNameFromAssets("lottie/installguide/smartplug/mini/power_up.json")).S(u7.h.ic_arrow_back).R(new View.OnClickListener() { // from class: pl.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FFSOnboardingFragment.Wd(this.f86711a, view2);
            }
        }).E());
    }

    @Override // pl.i
    public void q5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.discoveredFFSDeviceContext = deviceContext;
        if (this.isNextClicked) {
            L6(false);
            l lVar = this.ffsOnboardingInterface;
            if (lVar != null) {
                lVar.ne(deviceContext, true);
            }
        }
    }
}
