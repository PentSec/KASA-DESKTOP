package com.tplink.hellotp.features.onboarding.wss;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.wss.WifiSimpleSetupActivity;
import com.tplink.hellotp.features.onboarding.wss.ffs.AccountLinkingConsentFragment;
import com.tplink.hellotp.features.onboarding.wss.ffs.FFSDiscoveryFragment;
import com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingFragment;
import com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment;
import com.tplink.hellotp.util.r;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.networks.ExternalNetwork;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import on.a;
import pl.l;
import pl.m;
import u7.i;

/* JADX INFO: compiled from: WifiSimpleSetupActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u001a\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0016H\u0016J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\u0018\u0010%\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0016J\u0012\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/WifiSimpleSetupActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "Lpl/l;", "Lcom/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationAuthFragment$e;", "Lpf0/j;", "sh", "Lcom/tplink/hellotp/features/onboarding/b;", "rh", "qh", "Landroidx/fragment/app/Fragment;", "yh", "th", "uh", "wh", "Lpl/m;", "vh", "xh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "fragment", "", "tag", "L2", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Ze", "I4", HitTask.PushType.MESSAGE, "j5", "authorizationUrl", "T3", "xe", "J5", "", "isAccountLinked", "ne", "Lcom/tplinkra/iot/networks/ExternalNetwork;", "externalNetwork", "M9", "Jc", "onBackPressed", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "g", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "k", "Ljava/lang/String;", "o", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "<init>", "()V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WifiSimpleSetupActivity extends TPActivity implements a, l, ThirdPartyIntegrationAuthFragment.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20094r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20095s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f20096v;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String authorizationUrl;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private b<?> onboardingContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f20102p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.WifiSimpleSetupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WifiSimpleSetupActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/WifiSimpleSetupActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lpf0/j;", "b", "", "REQUEST_CODE", "I", "a", "()I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a() {
            return WifiSimpleSetupActivity.f20096v;
        }

        public final void b(Activity activity, b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Intent intent = new Intent(activity, (Class<?>) WifiSimpleSetupActivity.class);
            d.c(intent, onboardingContext);
            activity.startActivityForResult(intent, a());
        }

        private Companion() {
        }
    }

    static {
        String simpleName = WifiSimpleSetupActivity.class.getSimpleName();
        j.g(simpleName, "WifiSimpleSetupActivity::class.java.simpleName");
        f20094r = simpleName;
        f20095s = simpleName + ".EXTRA_ADD_DEVICE_TYPE";
        f20096v = pn.a.a();
    }

    private final void qh() {
        getSupportFragmentManager().beginTransaction().add(i.content, yh(), FFSOnboardingFragment.INSTANCE.a()).commitAllowingStateLoss();
    }

    private final b<?> rh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    private final void sh() {
        b<?> bVarRh = rh();
        this.onboardingContext = bVarRh;
        this.addDeviceViewType = bVarRh != null ? bVarRh.e0() : null;
        b<?> bVar = this.onboardingContext;
        this.authorizationUrl = bVar != null ? bVar.f0() : null;
        b<?> bVar2 = this.onboardingContext;
        Object data = bVar2 != null ? bVar2.getData() : null;
        this.deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
    }

    private final Fragment th() {
        AccountLinkingConsentFragment accountLinkingConsentFragmentB = AccountLinkingConsentFragment.INSTANCE.b(new Bundle());
        j.f(accountLinkingConsentFragmentB, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
        accountLinkingConsentFragmentB.g1(this);
        return accountLinkingConsentFragmentB;
    }

    private final Fragment uh() {
        AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
        if (addDeviceViewType == null) {
            return null;
        }
        FFSDiscoveryFragment.Companion aVar = FFSDiscoveryFragment.INSTANCE;
        DeviceContext deviceContext = this.deviceContext;
        j.f(deviceContext, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
        FFSDiscoveryFragment fFSDiscoveryFragmentE = aVar.e((DeviceContextImpl) deviceContext, addDeviceViewType, false);
        j.f(fFSDiscoveryFragmentE, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
        fFSDiscoveryFragmentE.g1(this);
        return fFSDiscoveryFragmentE;
    }

    private final m vh() {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            LifecycleOwner lifecycleOwnerFindFragmentById = supportFragmentManager.findFragmentById(i.content);
            if (lifecycleOwnerFindFragmentById instanceof m) {
                return (m) lifecycleOwnerFindFragmentById;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f20094r, r.d(e11));
            return null;
        }
    }

    private final Fragment wh() {
        FFSOnboardingFragment fFSOnboardingFragment = new FFSOnboardingFragment();
        fFSOnboardingFragment.g1(this);
        return fFSOnboardingFragment;
    }

    private final void xh() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            this.onboardingContext = new c.b(this.onboardingContext).p(deviceContext).k();
        }
        Intent intent = new Intent();
        d.c(intent, this.onboardingContext);
        setResult(-1, intent);
        finish();
    }

    private final Fragment yh() {
        Fragment fragmentUh;
        return (this.deviceContext == null || TextUtils.isEmpty(this.authorizationUrl)) ? (this.deviceContext == null || this.addDeviceViewType == null || (fragmentUh = uh()) == null) ? wh() : fragmentUh : th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(Fragment fragment, WifiSimpleSetupActivity this$0, String str) {
        j.h(fragment, "$fragment");
        j.h(this$0, "this$0");
        try {
            if (fragment.isAdded()) {
                this$0.getSupportFragmentManager().beginTransaction().show(fragment).commit();
            } else {
                this$0.getSupportFragmentManager().beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commitAllowingStateLoss();
            }
        } catch (IllegalStateException e11) {
            r.b(AddNewDeviceActivity.INSTANCE.a(), r.d(e11));
        }
    }

    @Override // pl.l
    public void I4(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        xh();
    }

    @Override // pl.l
    public void J5() {
        AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
        if (addDeviceViewType != null) {
            FFSDiscoveryFragment.Companion aVar = FFSDiscoveryFragment.INSTANCE;
            DeviceContext deviceContext = this.deviceContext;
            j.f(deviceContext, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
            FFSDiscoveryFragment fFSDiscoveryFragmentE = aVar.e((DeviceContextImpl) deviceContext, addDeviceViewType, false);
            j.f(fFSDiscoveryFragmentE, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
            fFSDiscoveryFragmentE.g1(this);
            L2(fFSDiscoveryFragmentE, aVar.d());
        }
    }

    @Override // com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment.e
    public void Jc() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ne(deviceContext, false);
        }
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String str) {
        j.h(fragment, "fragment");
        Runnable runnable = new Runnable() { // from class: nl.a
            @Override // java.lang.Runnable
            public final void run() {
                WifiSimpleSetupActivity.zh(fragment, this, str);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment.e
    public void M9(ExternalNetwork externalNetwork) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ne(deviceContext, true);
        }
    }

    @Override // pl.l
    public void T3(String authorizationUrl, DeviceContext deviceContext) {
        j.h(authorizationUrl, "authorizationUrl");
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.authorizationUrl = authorizationUrl;
        AccountLinkingConsentFragment.Companion aVar = AccountLinkingConsentFragment.INSTANCE;
        AccountLinkingConsentFragment accountLinkingConsentFragmentB = aVar.b(new Bundle());
        j.f(accountLinkingConsentFragmentB, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
        accountLinkingConsentFragmentB.g1(this);
        L2(accountLinkingConsentFragmentB, aVar.a());
    }

    @Override // pl.l
    public void Ze(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        xh();
    }

    @Override // pl.l
    public void j5(String message) {
        j.h(message, "message");
        AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
        if (addDeviceViewType != null) {
            OnboardingDeviceActivity.zh(this, new OnboardingCriteria(addDeviceViewType.getValue(), false, false, null, null, 30, null));
        }
        setResult(0);
        finish();
    }

    @Override // pl.l
    public void ne(DeviceContext deviceContext, boolean z11) {
        j.h(deviceContext, "deviceContext");
        AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
        if (addDeviceViewType != null) {
            FFSDiscoveryFragment.Companion aVar = FFSDiscoveryFragment.INSTANCE;
            FFSDiscoveryFragment fFSDiscoveryFragmentE = aVar.e((DeviceContextImpl) deviceContext, addDeviceViewType, z11);
            j.f(fFSDiscoveryFragmentE, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
            fFSDiscoveryFragmentE.g1(this);
            L2(fFSDiscoveryFragmentE, aVar.d());
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m mVarVh = vh();
        if (mVarVh == null || mVarVh.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        this.handler = new Handler();
        sh();
        qh();
    }

    @Override // pl.l
    public void xe() {
        ThirdPartyIntegrationAuthFragment thirdPartyIntegrationAuthFragmentOd = ThirdPartyIntegrationAuthFragment.Od(this.authorizationUrl);
        j.f(thirdPartyIntegrationAuthFragmentOd, "null cannot be cast to non-null type com.tplink.hellotp.features.onboarding.wss.ffs.FFSOnboardingPage");
        thirdPartyIntegrationAuthFragmentOd.g1(this);
        L2(thirdPartyIntegrationAuthFragmentOd, ThirdPartyIntegrationAuthFragment.f21160k);
    }
}
