package com.tplink.hellotp.features.onboarding.softap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sk.k;
import sk.l;
import sk.n;

/* JADX INFO: compiled from: DeviceWiFiNotFindFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/DeviceWiFiNotFindFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lsk/l;", "Lpf0/j;", "Ed", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "", "onBackPressed", "Lsk/k;", "softAPSetupInterface", "ma", "", "f", "Ljava/lang/String;", "TAG", "g", "Lsk/k;", "Lcom/tplink/hellotp/features/onboarding/b;", "i", "Lcom/tplink/hellotp/features/onboarding/b;", "onBoardingContext", "Lsk/n;", "k", "Lsk/n;", "wiFiNetworkManagerAdapter", "<init>", "()V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceWiFiNotFindFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private k softAPSetupInterface;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private b<?> onBoardingContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private n wiFiNetworkManagerAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f19534o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.DeviceWiFiNotFindFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceWiFiNotFindFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/DeviceWiFiNotFindFragment$a;", "", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lcom/tplink/hellotp/features/onboarding/softap/DeviceWiFiNotFindFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DeviceWiFiNotFindFragment a(b<?> onboardingContext) {
            j.h(onboardingContext, "onboardingContext");
            Bundle bundle = new Bundle();
            d.d(bundle, onboardingContext);
            DeviceWiFiNotFindFragment deviceWiFiNotFindFragment = new DeviceWiFiNotFindFragment();
            deviceWiFiNotFindFragment.setArguments(bundle);
            return deviceWiFiNotFindFragment;
        }

        private Companion() {
        }
    }

    public DeviceWiFiNotFindFragment() {
        String simpleName = DeviceWiFiNotFindFragment.class.getSimpleName();
        j.g(simpleName, "DeviceWiFiNotFindFragment::class.java.simpleName");
        this.TAG = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(DeviceWiFiNotFindFragment this$0, View view) {
        j.h(this$0, "this$0");
        w00.a.e(this$0.getContext(), s.b(this$0.onBoardingContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(DeviceWiFiNotFindFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(DeviceWiFiNotFindFragment this$0, View view) {
        j.h(this$0, "this$0");
        k kVar = this$0.softAPSetupInterface;
        if (kVar != null) {
            kVar.c0();
        }
    }

    private final void Ed() {
        n nVar = this.wiFiNetworkManagerAdapter;
        c cVarK = new c.b(this.onBoardingContext).l(nVar != null ? nVar.a() : null).k();
        this.onBoardingContext = cVarK;
        if (this.softAPSetupInterface == null || !this.f21519c) {
            return;
        }
        if ((cVarK != null ? cVarK.i0() : null) != null) {
            k kVar = this.softAPSetupInterface;
            if (kVar != null) {
                kVar.h(this.onBoardingContext);
            }
            k kVar2 = this.softAPSetupInterface;
            if (kVar2 != null) {
                kVar2.b();
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f19534o.clear();
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.softAPSetupInterface = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.wiFiNetworkManagerAdapter = new n(getContext(), new OnboardingNetworkChecker());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        this.onBoardingContext = d.b(getArguments());
        return inflater.inflate(u7.j.fragment_kasa_ob_opt_wifi_not_find, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.softap.DeviceWiFiNotFindFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
