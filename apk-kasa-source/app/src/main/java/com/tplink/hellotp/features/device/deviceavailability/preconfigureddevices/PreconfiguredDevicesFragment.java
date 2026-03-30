package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesActivity;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e;
import com.tplink.hellotp.features.device.psecertification.PSECertificationJPActivity;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlActivity;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pl.o;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: PreconfiguredDevicesFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 [2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0002\\]B\u0007¢\u0006\u0004\bY\u0010ZJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J$\u0010\u001d\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\u0018\u0010#\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016J\u0018\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016J\"\u0010+\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020\u0007H\u0002J\b\u0010/\u001a\u00020\u0007H\u0002J$\u00105\u001a\u00020\u00072\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\f\u00104\u001a\b\u0012\u0004\u0012\u00020300H\u0002J8\u00109\u001a\b\u0012\u0004\u0012\u000201002\f\u00106\u001a\b\u0012\u0004\u0012\u00020!002\f\u00107\u001a\b\u0012\u0004\u0012\u00020!002\f\u00108\u001a\b\u0012\u0004\u0012\u00020!00H\u0002J8\u0010:\u001a\b\u0012\u0004\u0012\u000203002\f\u00106\u001a\b\u0012\u0004\u0012\u00020!002\f\u00107\u001a\b\u0012\u0004\u0012\u00020!002\f\u00108\u001a\b\u0012\u0004\u0012\u00020!00H\u0002J\u0010\u0010<\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u001aH\u0002J\u0010\u0010=\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002J\b\u0010>\u001a\u00020\u0007H\u0002J\u0010\u0010?\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002J\b\u0010@\u001a\u00020\u0007H\u0002J\u0010\u0010A\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020,H\u0002J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001fH\u0002J\b\u0010F\u001a\u00020EH\u0002R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006^"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/b;", "Len/a$d;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "Ld", "view", "onViewCreated", "onPause", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "viewState", "a9", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "position", "v", "W9", "lc", "", HitTask.PushType.MESSAGE, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "J8", "authorizationUrl", "ed", "q5", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "", "Sd", "me", "pe", "", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "viewModels", "Lcom/tplink/hellotp/ui/adapter/SimpleSectionedRecyclerViewAdapter$c;", "sections", "le", "tpDevices", "ffsDevices", "gssDevices", "de", "ce", "rawPosition", "je", "Gd", "Od", "re", "fe", "ve", "show", "L6", "xe", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/a;", "Wd", "i", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tplink/hellotp/ui/TextViewPlus;", "k", "Lcom/tplink/hellotp/ui/TextViewPlus;", "linkText", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesAdapter;", "o", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesAdapter;", "listAdapter", "Lcom/tplink/hellotp/features/device/base/BaseDeviceSectionedAdapter;", "p", "Lcom/tplink/hellotp/features/device/base/BaseDeviceSectionedAdapter;", "sectionAdapter", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$b;", "q", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "s", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreconfiguredDevicesFragment extends AbstractMvpFragment<com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.c, com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b> implements com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.c, a.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f14777v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f14778w;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextViewPlus linkText;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private PreconfiguredDevicesAdapter listAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private BaseDeviceSectionedAdapter sectionAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f14784r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreconfiguredDevicesFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return PreconfiguredDevicesFragment.f14777v;
        }

        public final PreconfiguredDevicesFragment b(Bundle args) {
            j.h(args, "args");
            PreconfiguredDevicesFragment preconfiguredDevicesFragment = new PreconfiguredDevicesFragment();
            preconfiguredDevicesFragment.setArguments(args);
            return preconfiguredDevicesFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PreconfiguredDevicesFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$b;", "", "Lpf0/j;", "D7", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void D7();
    }

    /* JADX INFO: compiled from: PreconfiguredDevicesFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$c", "Lcom/tplink/hellotp/features/device/authentication/smartre/SmartREAuthenticationDialogFragment$d;", "", "password", "Lpf0/j;", "b", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SmartREAuthenticationDialogFragment.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PreconfiguredDevicesFragment f14786b;

        c(DeviceContext deviceContext, PreconfiguredDevicesFragment preconfiguredDevicesFragment) {
            this.f14785a = deviceContext;
            this.f14786b = preconfiguredDevicesFragment;
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            DeviceContext deviceContext = this.f14785a;
            j.f(deviceContext, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword("");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String password) {
            j.h(password, "password");
            DeviceContext deviceContext = this.f14785a;
            j.f(deviceContext, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword(password);
            this.f14786b.Gd(this.f14785a);
        }
    }

    static {
        String simpleName = PreconfiguredDevicesFragment.class.getSimpleName();
        j.g(simpleName, "PreconfiguredDevicesFrag…nt::class.java.simpleName");
        f14777v = simpleName;
        f14778w = simpleName + ".TAG_PROGRESS_FULL_SCREEN_DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gd(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b bVar = (com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b) this.f22611g;
        if (bVar != null) {
            bVar.T6(new d.AddPreconfiguredDevice(deviceContext));
        }
    }

    private final void L6(boolean z11) {
        if (z11) {
            super.qd(getString(p.toast_processing), f14778w);
        } else {
            super.Rc(f14778w);
        }
    }

    private final void Od() {
        FragmentActivity activity;
        if (!this.f21519c || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    private final boolean Sd() {
        Bundle arguments;
        Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            return false;
        }
        PreconfiguredDevicesActivity.Companion aVar = PreconfiguredDevicesActivity.INSTANCE;
        if (!arguments2.containsKey(aVar.a()) || (arguments = getArguments()) == null) {
            return false;
        }
        return arguments.getBoolean(aVar.a());
    }

    private final com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a Wd() {
        zd0.a aVarT = zd0.a.t(this.f21517a);
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getActivity());
        vm.f fVarA = this.f21517a.i().a();
        j.g(fVarA, "app.locationDependencyInjector.locationRepository");
        vm.a aVar = new vm.a(this.f21517a.i().b());
        Object obj = this.f21517a.h().get(com.tplink.hellotp.data.kasacare.d.class);
        j.g(obj, "app.injector.get<KasaCar…reRepository::class.java)");
        return new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a(new b.C0329b().o(aVarT).z(timeZoneInfo).t(fVarA).q(aVar).y(this.f21517a.p()).u(this.f21517a.i().b()).p(this.f21517a.c()).w((u8.a) this.f21517a.h().get(u8.a.class)).r((com.tplink.hellotp.data.kasacare.d) obj).n());
    }

    private final List<SimpleSectionedRecyclerViewAdapter.c> ce(List<? extends DeviceContext> tpDevices, List<? extends DeviceContext> ffsDevices, List<? extends DeviceContext> gssDevices) {
        PreconfiguredDeviceSections preconfiguredDeviceSections = new PreconfiguredDeviceSections(getResources());
        ArrayList arrayList = new ArrayList();
        if (!ffsDevices.isEmpty()) {
            arrayList.add(DeviceType.GROUPS);
        }
        if (!gssDevices.isEmpty()) {
            arrayList.add(DeviceType.GOOGLE_ASSISTANT);
        }
        int i11 = 0;
        for (Object obj : tpDevices) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            arrayList.add(DeviceType.getDeviceTypeFrom((DeviceContext) obj));
            i11 = i12;
        }
        preconfiguredDeviceSections.j(arrayList);
        List<SimpleSectionedRecyclerViewAdapter.c> listA = preconfiguredDeviceSections.a();
        j.g(listA, "deviceSections.buildSections()");
        return listA;
    }

    private final List<PreconfiguredDevicesViewModel> de(List<? extends DeviceContext> tpDevices, List<? extends DeviceContext> ffsDevices, List<? extends DeviceContext> gssDevices) {
        return od.j.INSTANCE.d(tpDevices, ffsDevices, gssDevices);
    }

    private final void fe() {
        Context context = getContext();
        com.tplink.hellotp.features.onboarding.presetupvalidation.d.g(getContext(), getFragmentManager(), context != null ? context.getString(p.third_party_integrations_kasa_account_required_msg) : null);
    }

    private final int je(int rawPosition) {
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = this.sectionAdapter;
        if (baseDeviceSectionedAdapter == null) {
            j.y("sectionAdapter");
            baseDeviceSectionedAdapter = null;
        }
        return baseDeviceSectionedAdapter.q(rawPosition);
    }

    private final void le(List<PreconfiguredDevicesViewModel> list, List<? extends SimpleSectionedRecyclerViewAdapter.c> list2) {
        PreconfiguredDevicesAdapter preconfiguredDevicesAdapter = this.listAdapter;
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = null;
        if (preconfiguredDevicesAdapter == null) {
            j.y("listAdapter");
            preconfiguredDevicesAdapter = null;
        }
        preconfiguredDevicesAdapter.p(list);
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter2 = this.sectionAdapter;
        if (baseDeviceSectionedAdapter2 == null) {
            j.y("sectionAdapter");
            baseDeviceSectionedAdapter2 = null;
        }
        baseDeviceSectionedAdapter2.r((SimpleSectionedRecyclerViewAdapter.c[]) list2.toArray(new SimpleSectionedRecyclerViewAdapter.c[0]));
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter3 = this.sectionAdapter;
        if (baseDeviceSectionedAdapter3 == null) {
            j.y("sectionAdapter");
        } else {
            baseDeviceSectionedAdapter = baseDeviceSectionedAdapter3;
        }
        baseDeviceSectionedAdapter.notifyDataSetChanged();
    }

    private final void me() {
        RecyclerView preconfigured_device_list = (RecyclerView) _$_findCachedViewById(i.preconfigured_device_list);
        j.g(preconfigured_device_list, "preconfigured_device_list");
        this.recyclerView = preconfigured_device_list;
        this.listAdapter = new PreconfiguredDevicesAdapter(new ArrayList());
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            j.y("recyclerView");
            recyclerView = null;
        }
        PreconfiguredDevicesAdapter preconfiguredDevicesAdapter = this.listAdapter;
        if (preconfiguredDevicesAdapter == null) {
            j.y("listAdapter");
            preconfiguredDevicesAdapter = null;
        }
        recyclerView.setAdapter(preconfiguredDevicesAdapter);
        TextViewPlus button_link_text = (TextViewPlus) _$_findCachedViewById(i.button_link_text);
        j.g(button_link_text, "button_link_text");
        this.linkText = button_link_text;
        if (button_link_text == null) {
            j.y("linkText");
            button_link_text = null;
        }
        button_link_text.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreconfiguredDevicesFragment.ne(this.f14831a, view);
            }
        });
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getActivity(), 1, u7.h.list_divider_with_margin_20);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            j.y("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(dividerItemDecoration);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            j.y("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        en.a.f(recyclerView2).g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(PreconfiguredDevicesFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar == null) {
            j.y(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            bVar = null;
        }
        bVar.D7();
    }

    private final void pe() {
        FragmentActivity activity = getActivity();
        int i11 = u7.j.layout_common_picker_header_item;
        PreconfiguredDevicesAdapter preconfiguredDevicesAdapter = this.listAdapter;
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = null;
        if (preconfiguredDevicesAdapter == null) {
            j.y("listAdapter");
            preconfiguredDevicesAdapter = null;
        }
        this.sectionAdapter = new BaseDeviceSectionedAdapter(activity, i11, preconfiguredDevicesAdapter);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            j.y("recyclerView");
            recyclerView = null;
        }
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter2 = this.sectionAdapter;
        if (baseDeviceSectionedAdapter2 == null) {
            j.y("sectionAdapter");
        } else {
            baseDeviceSectionedAdapter = baseDeviceSectionedAdapter2;
        }
        recyclerView.setAdapter(baseDeviceSectionedAdapter);
    }

    private final void re(DeviceContext deviceContext) {
        startActivityForResult(PSECertificationJPActivity.yh(getContext(), deviceContext), PSECertificationJPActivity.f15403p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment] */
    /* JADX WARN: Type inference failed for: r0v7 */
    private final void ve(DeviceContext deviceContext) {
        FragmentManager fragmentManager = getFragmentManager();
        ?? FindFragmentByTag = fragmentManager != null ? fragmentManager.findFragmentByTag(SmartREAuthenticationDialogFragment.f12576s) : 0;
        if (FindFragmentByTag == 0) {
            FindFragmentByTag = SmartREAuthenticationDialogFragment.kd(deviceContext);
            FindFragmentByTag.pd(new c(deviceContext, this));
        }
        j.f(FindFragmentByTag, "null cannot be cast to non-null type com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment");
        ((SmartREAuthenticationDialogFragment) FindFragmentByTag).sd((AppCompatActivity) getActivity());
    }

    private final void xe(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AccountlessControlActivity.Companion.c(AccountlessControlActivity.INSTANCE, activity, str, null, AddDeviceViewType.DEVICE_SMART_PLUG_MINI, null, 20, null);
        }
    }

    @Override // pl.i
    public void J8(String message, DeviceContext deviceContext) {
        j.h(message, "message");
        j.h(deviceContext, "deviceContext");
        L6(false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b i1() {
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        OnboardingDiscoveryTimeoutPersistence.Companion companion = OnboardingDiscoveryTimeoutPersistence.INSTANCE;
        Application applicationE = x7.i.e();
        j.g(applicationE, "getApplication()");
        o oVar = new o(aVarT, companion.a(applicationE));
        zd0.a aVarT2 = zd0.a.t(this.f21517a);
        j.g(aVarT2, "getAppConfig(app)");
        AppManager appManagerC = this.f21517a.c();
        j.g(appManagerC, "app.appManager");
        AppSettingsManager appSettingsManagerD = this.f21517a.d();
        j.g(appSettingsManagerD, "app.appSettingsManager");
        AccountManager accountManager = AccountManager.getInstance();
        j.g(accountManager, "getInstance()");
        vm.f fVarA = this.f21517a.i().a();
        j.g(fVarA, "app.locationDependencyInjector.locationRepository");
        vm.h hVarB = this.f21517a.i().b();
        j.g(hVarB, "app.locationDependencyIn….locationServicesProvider");
        Application applicationE2 = x7.i.e();
        j.g(applicationE2, "getApplication()");
        return new PreconfiguredDevicesPresenter(oVar, aVarT2, appManagerC, appSettingsManagerD, accountManager, fVarA, hVarB, new j8.a(applicationE2), Wd(), new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.s(x7.i.e())));
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        int iJe = je(i11);
        PreconfiguredDevicesAdapter preconfiguredDevicesAdapter = this.listAdapter;
        if (preconfiguredDevicesAdapter == null) {
            j.y("listAdapter");
            preconfiguredDevicesAdapter = null;
        }
        PreconfiguredDevicesViewModel preconfiguredDevicesViewModelM = preconfiguredDevicesAdapter.m(iJe);
        if (preconfiguredDevicesViewModelM != null) {
            Gd(preconfiguredDevicesViewModelM.getDeviceContext());
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f14784r.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f14784r;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.c
    public void a9(e viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof e.DataState) {
            e.DataState dataState = (e.DataState) viewState;
            le(de(dataState.c(), dataState.a(), dataState.b()), ce(dataState.c(), dataState.a(), dataState.b()));
            return;
        }
        if (viewState instanceof e.AuthenticateDeviceState) {
            ve(((e.AuthenticateDeviceState) viewState).getDeviceContext());
            return;
        }
        if (viewState instanceof e.PromptPSECertificationForJPState) {
            re(((e.PromptPSECertificationForJPState) viewState).getDeviceContext());
            return;
        }
        if (viewState instanceof e.LoadingState) {
            L6(((e.LoadingState) viewState).getShow());
            return;
        }
        if (viewState instanceof e.g) {
            fe();
            return;
        }
        if (viewState instanceof e.c) {
            Od();
            return;
        }
        if (viewState instanceof e.PreconfigureGSSDevice) {
            OnboardingDeviceActivity.zh(getActivity(), new OnboardingCriteria(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), false, true, ((e.PreconfigureGSSDevice) viewState).getDeviceContext().getDeviceId(), null));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // pl.i
    public void ed(String authorizationUrl, DeviceContext deviceContext) {
        j.h(authorizationUrl, "authorizationUrl");
        j.h(deviceContext, "deviceContext");
        L6(false);
        xe(authorizationUrl);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b bVar;
        Bundle extras;
        super.onActivityResult(i11, i12, intent);
        if (i11 == PSECertificationJPActivity.f15403p) {
            String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("EXTRA_DEVICE_ID");
            if (i12 == -1) {
                com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b bVar2 = (com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b) this.f22611g;
                if (bVar2 != null) {
                    bVar2.T6(new d.AcceptPSECertificationForJP(string));
                    return;
                }
                return;
            }
            if (i12 != PSECertificationJPActivity.f15404q || (bVar = (com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b) this.f22611g) == null) {
                return;
            }
            bVar.T6(new d.RejectPSECertificationForJP(string));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        try {
            this.listener = (b) context;
        } catch (ClassCastException unused) {
            com.tplink.hellotp.util.r.b(f14777v, "must implement OnLinkButtonClickedListener");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_preconfigured_devices, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        com.tplink.hellotp.util.r.a(f14777v, "onPause()");
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            return;
        }
        this.f21517a.c().getDiscoveryManager().E();
        this.f21517a.c().getDiscoveryManager().A();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        me();
        pe();
        ((com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b) this.f22611g).T6(new d.InitData(Sd()));
    }

    @Override // pl.i
    public void q5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        L6(false);
        com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b bVar = (com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b) this.f22611g;
        if (bVar != null) {
            bVar.T6(new d.AddValidPreconfiguredDevice(deviceContext));
        }
    }

    @Override // pl.i
    public void lc() {
    }
}
