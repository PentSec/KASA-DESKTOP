package com.tplink.hellotp.features.onboarding.wss.ffs;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pl.d;
import pl.e;
import pl.g;
import pl.l;
import pl.m;
import u7.p;
import x7.i;
import zd0.a;

/* JADX INFO: compiled from: FFSDiscoveryFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 -2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001.B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u001a\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/FFSDiscoveryFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lpl/e;", "Lpl/d;", "Lpl/m;", "Lpf0/j;", "Od", "Lpl/l;", "ffsOnboardingInterface", "g1", "", "onBackPressed", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onCreate", "Ld", "view", "onViewCreated", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "vd", "be", "i", "Lpl/l;", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "o", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "p", "Z", "isAccountLinked", "Lcom/tplink/hellotp/features/onboarding/OnboardingLoadingUIResourceResolver;", "q", "Lcom/tplink/hellotp/features/onboarding/OnboardingLoadingUIResourceResolver;", "uiResourceResolver", "<init>", "()V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FFSDiscoveryFragment extends AbstractMvpFragment<e, d> implements e, m {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f20149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f20150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f20151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f20152y;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l ffsOnboardingInterface;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private OnboardingLoadingUIResourceResolver uiResourceResolver;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f20158r = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isAccountLinked = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.ffs.FFSDiscoveryFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FFSDiscoveryFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/FFSDiscoveryFragment$a;", "", "Lcom/tplinkra/iot/context/DeviceContextImpl;", "deviceContext", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "", "isAccountLinked", "Lcom/tplink/hellotp/features/onboarding/wss/ffs/FFSDiscoveryFragment;", "e", "", "TAG", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_CONTEXT", "c", "EXTRA_ADD_DEVICE_TYPE", "a", "EXTRA_IS_ACCOUNT_LINKED", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return FFSDiscoveryFragment.f20151x;
        }

        public final String b() {
            return FFSDiscoveryFragment.f20152y;
        }

        public final String c() {
            return FFSDiscoveryFragment.f20150w;
        }

        public final String d() {
            return FFSDiscoveryFragment.f20149v;
        }

        public final FFSDiscoveryFragment e(DeviceContextImpl deviceContext, AddDeviceViewType addDeviceViewType, boolean isAccountLinked) {
            j.h(deviceContext, "deviceContext");
            j.h(addDeviceViewType, "addDeviceViewType");
            Bundle bundle = new Bundle();
            bundle.putString(c(), JsonUtils.p(deviceContext));
            bundle.putString(a(), addDeviceViewType.getValue());
            bundle.putBoolean(b(), isAccountLinked);
            FFSDiscoveryFragment fFSDiscoveryFragment = new FFSDiscoveryFragment();
            fFSDiscoveryFragment.setArguments(bundle);
            return fFSDiscoveryFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = FFSDiscoveryFragment.class.getSimpleName();
        j.g(simpleName, "FFSDiscoveryFragment::class.java.simpleName");
        f20149v = simpleName;
        f20150w = simpleName + ".EXTRA_KEY_DEVICE_CONTEXT";
        f20151x = simpleName + ".EXTRA_ADD_DEVICE_TYPE";
        f20152y = simpleName + ".EXTRA_IS_ACCOUNT_LINKED";
    }

    private final void Od() {
        Bundle arguments = getArguments();
        this.deviceContext = (DeviceContext) JsonUtils.c(arguments != null ? arguments.getString(f20150w) : null, DeviceContextImpl.class);
        Bundle arguments2 = getArguments();
        Object obj = arguments2 != null ? arguments2.get(f20151x) : null;
        j.f(obj, "null cannot be cast to non-null type kotlin.String");
        this.addDeviceViewType = AddDeviceViewType.fromValue((String) obj);
        Bundle arguments3 = getArguments();
        Boolean boolValueOf = arguments3 != null ? Boolean.valueOf(arguments3.getBoolean(f20152y)) : null;
        j.f(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        this.isAccountLinked = boolValueOf.booleanValue();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public d i1() {
        a aVarT = a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        com.tplink.hellotp.discovery.d discoveryManager = this.f21517a.c().getDiscoveryManager();
        j.g(discoveryManager, "app.appManager.discoveryManager");
        OnboardingDiscoveryTimeoutPersistence.Companion companion = OnboardingDiscoveryTimeoutPersistence.INSTANCE;
        Application applicationE = i.e();
        j.g(applicationE, "getApplication()");
        return new g(aVarT, discoveryManager, companion.a(applicationE));
    }

    public void _$_clearFindViewByIdCache() {
        this.f20158r.clear();
    }

    @Override // pl.e
    public void be() {
        l lVar;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (lVar = this.ffsOnboardingInterface) == null) {
            return;
        }
        lVar.I4(deviceContext);
    }

    @Override // pl.m
    public void g1(l ffsOnboardingInterface) {
        j.h(ffsOnboardingInterface, "ffsOnboardingInterface");
        this.ffsOnboardingInterface = ffsOnboardingInterface;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Od();
        setPresenter(i1());
        this.uiResourceResolver = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            if (this.isAccountLinked) {
                ((d) this.f22611g).M0(deviceContext);
                return;
            }
            a appConfig = a.t(this.f21517a);
            if (TextUtils.isEmpty(appConfig.E()) || TextUtils.isEmpty(appConfig.P())) {
                ((d) this.f22611g).M0(deviceContext);
                return;
            }
            d dVar = (d) this.f22611g;
            j.g(appConfig, "appConfig");
            dVar.J7(appConfig, deviceContext);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.layout_connecting_progress, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        if (this.isAccountLinked) {
            TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(u7.i.text_title);
            int i11 = p.ffs_device_connect_to_alexa_title;
            Object[] objArr = new Object[1];
            AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
            objArr[0] = addDeviceViewType != null ? addDeviceViewType.getDisplayString(getContext()) : null;
            textViewPlus.setText(getString(i11, objArr));
        } else {
            TextViewPlus textViewPlus2 = (TextViewPlus) view.findViewById(u7.i.text_title);
            int i12 = p.config_device_progress_title;
            Object[] objArr2 = new Object[1];
            AddDeviceViewType addDeviceViewType2 = this.addDeviceViewType;
            objArr2[0] = addDeviceViewType2 != null ? addDeviceViewType2.getDisplayString(getContext()) : null;
            textViewPlus2.setText(getString(i12, objArr2));
        }
        ((TextViewPlus) view.findViewById(u7.i.text_subtitle)).setText(getString(p.config_device_progress_message));
        AppSVGImageView appSVGImageView = (AppSVGImageView) view.findViewById(u7.i.image_svg_background);
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver = this.uiResourceResolver;
        String strB = onboardingLoadingUIResourceResolver != null ? onboardingLoadingUIResourceResolver.b(this.addDeviceViewType) : null;
        if (!TextUtils.isEmpty(strB)) {
            appSVGImageView.setImageAsset(strB);
        }
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver2 = this.uiResourceResolver;
        String strA = onboardingLoadingUIResourceResolver2 != null ? onboardingLoadingUIResourceResolver2.a() : null;
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) view.findViewById(u7.i.view_animation);
        kasaLottieAnimationView.setAnimation(strA);
        kasaLottieAnimationView.o(true);
        kasaLottieAnimationView.q();
        AppSVGImageView appSVGImageView2 = (AppSVGImageView) view.findViewById(u7.i.image_svg_foreground);
        OnboardingLoadingUIResourceResolver onboardingLoadingUIResourceResolver3 = this.uiResourceResolver;
        String strC = onboardingLoadingUIResourceResolver3 != null ? onboardingLoadingUIResourceResolver3.c(this.addDeviceViewType) : null;
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        appSVGImageView2.setImageAsset(strC);
    }

    @Override // pl.e
    public void vd(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l lVar = this.ffsOnboardingInterface;
        if (lVar != null) {
            lVar.Ze(deviceContext);
        }
    }
}
