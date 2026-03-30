package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.tplink.hellotp.discovery.m;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e;
import com.tplink.hellotp.features.device.devicelist.DeviceListDisplayFilter;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import pl.o;
import vm.i;

/* JADX INFO: compiled from: PreconfiguredDevicesPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001[BW\u0012\u0006\u00100\u001a\u00020-\u0012\u0006\u00104\u001a\u000201\u0012\u0006\u00108\u001a\u000205\u0012\u0006\u0010<\u001a\u000209\u0012\u0006\u0010@\u001a\u00020=\u0012\u0006\u0010D\u001a\u00020A\u0012\u0006\u0010H\u001a\u00020E\u0012\u0006\u0010L\u001a\u00020I\u0012\u0006\u0010P\u001a\u00020M\u0012\u0006\u0010T\u001a\u00020Q¢\u0006\u0004\bX\u0010YJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0016\u0010\u001a\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002J:\u0010\u001d\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00180\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010$\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000fH\u0002J\b\u0010*\u001a\u00020\u0006H\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010,\u001a\u00020\u0006H\u0002R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006\\"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/b;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "T6", "R5", "R2", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "O8", "view", "J8", "", "retainInstance", "s4", "", "deviceId", "D8", "T8", "showFilteredDevices", "N8", "", "deviceList", "Q8", "unfilteredDeviceList", "Lkotlin/Triple;", "L8", "Z8", "Y8", "G8", "K8", "I8", "W8", "S8", "M8", "H8", "U8", "show", "X8", "R8", "P8", "V8", "Lpl/o;", "c", "Lpl/o;", "ffsOnboardingPresenter", "Lzd0/a;", "d", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "e", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplink/hellotp/model/AppSettingsManager;", "f", "Lcom/tplink/hellotp/model/AppSettingsManager;", "appSettingsManager", "Lcom/tplink/hellotp/model/AccountManager;", "g", "Lcom/tplink/hellotp/model/AccountManager;", "accountManager", "Lvm/f;", "i", "Lvm/f;", "locationRepository", "Lvm/h;", "k", "Lvm/h;", "locationServicesProvider", "Lj8/a;", "o", "Lj8/a;", "psePersistence", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/a;", "p", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/a;", "postSetupBackgroundTaskExecutor", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/c;", "q", "Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/c;", "preSetupBackgroundTaskExecutor", "", "r", "Ljava/util/List;", "<init>", "(Lpl/o;Lzd0/a;Lcom/tplink/hellotp/model/AppManager;Lcom/tplink/hellotp/model/AppSettingsManager;Lcom/tplink/hellotp/model/AccountManager;Lvm/f;Lvm/h;Lj8/a;Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/a;Lcom/tplink/hellotp/features/onboarding/wifisetup/backgroundtasks/c;)V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreconfiguredDevicesPresenter extends com.tplink.hellotp.ui.mvp.e<c> implements com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f14788v = PreconfiguredDevicesPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o ffsOnboardingPresenter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final AppSettingsManager appSettingsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AccountManager accountManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final vm.f locationRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final vm.h locationServicesProvider;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final j8.a psePersistence;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a postSetupBackgroundTaskExecutor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c preSetupBackgroundTaskExecutor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<DeviceContext> deviceList;

    /* JADX INFO: compiled from: PreconfiguredDevicesPresenter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14800a;

        static {
            int[] iArr = new int[OnboardingStatus.values().length];
            try {
                iArr[OnboardingStatus.CONFIGURED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14800a = iArr;
        }
    }

    public PreconfiguredDevicesPresenter(o ffsOnboardingPresenter, zd0.a appConfig, AppManager appManager, AppSettingsManager appSettingsManager, AccountManager accountManager, vm.f locationRepository, vm.h locationServicesProvider, j8.a psePersistence, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a postSetupBackgroundTaskExecutor, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c preSetupBackgroundTaskExecutor) {
        j.h(ffsOnboardingPresenter, "ffsOnboardingPresenter");
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        j.h(appSettingsManager, "appSettingsManager");
        j.h(accountManager, "accountManager");
        j.h(locationRepository, "locationRepository");
        j.h(locationServicesProvider, "locationServicesProvider");
        j.h(psePersistence, "psePersistence");
        j.h(postSetupBackgroundTaskExecutor, "postSetupBackgroundTaskExecutor");
        j.h(preSetupBackgroundTaskExecutor, "preSetupBackgroundTaskExecutor");
        this.ffsOnboardingPresenter = ffsOnboardingPresenter;
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.appSettingsManager = appSettingsManager;
        this.accountManager = accountManager;
        this.locationRepository = locationRepository;
        this.locationServicesProvider = locationServicesProvider;
        this.psePersistence = psePersistence;
        this.postSetupBackgroundTaskExecutor = postSetupBackgroundTaskExecutor;
        this.preSetupBackgroundTaskExecutor = preSetupBackgroundTaskExecutor;
        this.deviceList = new ArrayList();
    }

    private final void D8(String str) {
        DeviceContext deviceContext = null;
        Object obj = null;
        if (str != null) {
            Iterator<T> it = this.deviceList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((DeviceContext) next).getDeviceId(), str)) {
                    obj = next;
                    break;
                }
            }
            deviceContext = (DeviceContext) obj;
        }
        if (deviceContext != null) {
            G8(deviceContext);
        }
    }

    private final void G8(DeviceContext deviceContext) {
        if (td0.b.b(deviceContext)) {
            Z8(deviceContext);
            return;
        }
        if (td0.b.y(deviceContext)) {
            DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
            if (parentDeviceContext == null) {
                return;
            }
            this.appManager.getDiscoveryManager().z(parentDeviceContext);
            for (DeviceContext deviceContext2 : parentDeviceContext.getChildDevices()) {
                int size = this.deviceList.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    if (j.c(deviceContext2.getDeviceId(), this.deviceList.get(i11).getDeviceId())) {
                        this.deviceList.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
        } else if (W8(deviceContext)) {
            Y8(deviceContext);
        } else if (td0.b.p(deviceContext)) {
            M8(deviceContext);
        } else if (td0.b.F(deviceContext)) {
            c cVar = (c) B8();
            if (cVar != null) {
                cVar.a9(new e.PreconfigureGSSDevice(deviceContext));
            }
        } else {
            H8(deviceContext);
        }
        V8();
        S8();
        K8(deviceContext);
    }

    private final void H8(DeviceContext deviceContext) {
        if (td0.b.c0(deviceContext) && !td0.b.A(deviceContext)) {
            m.INSTANCE.b(deviceContext, this.postSetupBackgroundTaskExecutor, this.appConfig);
        }
        this.appManager.getDiscoveryManager().z(deviceContext);
        U8(deviceContext);
    }

    private final void I8(DeviceContext deviceContext) {
        H8(deviceContext);
        S8();
    }

    private final void K8(DeviceContext deviceContext) {
        if (j.c("IOT.SMARTPLUGSWITCH", deviceContext.getDeviceType()) || j.c("IOT.SMARTBULB", deviceContext.getDeviceType())) {
            this.preSetupBackgroundTaskExecutor.d(deviceContext);
        }
    }

    private final Triple<List<DeviceContext>, List<DeviceContext>, List<DeviceContext>> L8(List<? extends DeviceContext> unfilteredDeviceList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i11 = 0;
        for (Object obj : unfilteredDeviceList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            DeviceContext deviceContext = (DeviceContext) obj;
            if (td0.b.p(deviceContext)) {
                arrayList.add(deviceContext);
            } else if (td0.b.F(deviceContext)) {
                arrayList2.add(deviceContext);
            } else {
                arrayList3.add(deviceContext);
            }
            i11 = i12;
        }
        List<DeviceContext> sortedTPDevices = new DeviceListDisplayFilter().filter(arrayList3);
        Collections.sort(sortedTPDevices, new com.tplink.hellotp.discovery.c());
        j.g(sortedTPDevices, "sortedTPDevices");
        return new Triple<>(sortedTPDevices, arrayList, arrayList2);
    }

    private final void M8(DeviceContext deviceContext) {
        if (!this.appConfig.c0()) {
            R8();
        } else if (P8(deviceContext)) {
            X8(true);
            O8(deviceContext);
        }
    }

    private final void N8(boolean z11) {
        this.deviceList = z11 ? new ArrayList(this.appManager.getNewDevices()) : new ArrayList(this.appManager.getFilteredNewDevices());
    }

    private final boolean P8(DeviceContext deviceContext) {
        OnboardingStatus onboardingStatus = deviceContext.getOnboardingStatus();
        return (onboardingStatus == null ? -1 : b.f14800a[onboardingStatus.ordinal()]) != 1;
    }

    private final void Q8(List<? extends DeviceContext> list) {
        Triple<List<DeviceContext>, List<DeviceContext>, List<DeviceContext>> tripleL8 = L8(list);
        List<DeviceContext> first = tripleL8.getFirst();
        List<DeviceContext> second = tripleL8.getSecond();
        List<DeviceContext> third = tripleL8.getThird();
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(new e.DataState(first, second, third));
        }
    }

    private final void R8() {
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(e.g.f14830a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S8() {
        if (!this.deviceList.isEmpty()) {
            Q8(this.deviceList);
            return;
        }
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(e.c.f14826a);
        }
    }

    private final void T8(String str) {
        DeviceContext deviceContext;
        Object next;
        if (str != null) {
            Iterator<T> it = this.deviceList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (j.c(((DeviceContext) next).getDeviceId(), str)) {
                        break;
                    }
                }
            }
            deviceContext = (DeviceContext) next;
        } else {
            deviceContext = null;
        }
        if (deviceContext != null) {
            l.d(this, null, null, new PreconfiguredDevicesPresenter$rejectPSECertificationForJP$1$1(this, deviceContext, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U8(DeviceContext deviceContext) {
        int size = this.deviceList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (j.c(deviceContext.getDeviceId(), this.deviceList.get(i11).getDeviceId())) {
                this.deviceList.remove(i11);
                return;
            }
        }
    }

    private final void V8() {
        String timezoneId = this.appSettingsManager.getTimezoneId();
        if (TextUtils.isEmpty(timezoneId)) {
            this.accountManager.c(timezoneId);
        }
        if (i.c(this.locationRepository.g())) {
            return;
        }
        this.locationServicesProvider.s().c().b();
    }

    private final boolean W8(DeviceContext deviceContext) {
        boolean zG = nd.a.INSTANCE.g(deviceContext);
        j8.a aVar = this.psePersistence;
        String deviceId = deviceContext.getDeviceId();
        j.g(deviceId, "deviceContext.deviceId");
        return zG && td0.b.p(deviceContext) && !j8.b.a(aVar, deviceId);
    }

    private final void X8(boolean z11) {
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(new e.LoadingState(z11));
        }
    }

    private final void Y8(DeviceContext deviceContext) {
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(new e.PromptPSECertificationForJPState(deviceContext));
        }
    }

    private final void Z8(DeviceContext deviceContext) {
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.a9(new e.AuthenticateDeviceState(deviceContext));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.a, p4.a
    /* JADX INFO: renamed from: J8, reason: merged with bridge method [inline-methods] */
    public void D1(c view) {
        j.h(view, "view");
        super.D1(view);
        this.ffsOnboardingPresenter.D1(view);
    }

    public void O8(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.ffsOnboardingPresenter.J8(deviceContext);
    }

    @Override // pl.h
    public void R2() {
        this.ffsOnboardingPresenter.R2();
    }

    @Override // pl.h
    public void R5() {
        this.ffsOnboardingPresenter.R5();
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.b
    public void T6(d event) {
        j.h(event, "event");
        if (event instanceof d.InitData) {
            N8(((d.InitData) event).getShowFilteredDevices());
            Q8(this.deviceList);
            return;
        }
        if (event instanceof d.AddPreconfiguredDevice) {
            G8(((d.AddPreconfiguredDevice) event).getDeviceContext());
            return;
        }
        if (event instanceof d.AddValidPreconfiguredDevice) {
            I8(((d.AddValidPreconfiguredDevice) event).getDeviceContext());
        } else if (event instanceof d.AcceptPSECertificationForJP) {
            D8(((d.AcceptPSECertificationForJP) event).getDeviceId());
        } else if (event instanceof d.RejectPSECertificationForJP) {
            T8(((d.RejectPSECertificationForJP) event).getDeviceId());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.e, com.tplink.hellotp.ui.mvp.a, p4.a
    public void s4(boolean z11) {
        super.s4(z11);
        this.ffsOnboardingPresenter.s4(z11);
    }
}
