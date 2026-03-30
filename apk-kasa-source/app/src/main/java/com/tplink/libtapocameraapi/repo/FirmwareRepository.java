package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.WorkRequest;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class FirmwareRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f66030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<AutoUpdateInfo> f66031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f66032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.subjects.c<o20.a<LatestFirmwareInfo>> f66033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f66034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.subjects.c<o20.a<FirmwareUpdateStatus>> f66035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f66036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<LatestFirmwareInfo> f66037i;

    class a implements df0.l<ThingDevice, ze0.t<FirmwareUpdateStatus>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<FirmwareUpdateStatus> apply(@NonNull ThingDevice thingDevice) throws Exception {
            if (TextUtils.equals(((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) FirmwareRepository.this).mThingContext).getDeviceIdMD5(), ac0.a.h(thingDevice.getThingName()))) {
                qb0.a.f("FirmwareUpdate", "findCameraIoT=true");
                if (((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) FirmwareRepository.this).mThingContext).getCameraDevice() instanceof ALCameraDevice) {
                    ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) FirmwareRepository.this).mThingContext).getCameraDevice().setThingDevice(thingDevice);
                    ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s3(((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) FirmwareRepository.this).mThingContext).getCameraDevice());
                }
            }
            return FirmwareRepository.this.V();
        }
    }

    public FirmwareRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66030b = new MutableLiveData<>();
        this.f66031c = new MutableLiveData<>();
        this.f66037i = new MutableLiveData<>();
        this.f66032d = 0L;
        this.f66034f = 0L;
        this.f66036h = 0L;
        this.f66033e = io.reactivex.subjects.a.x1().v1();
        this.f66035g = io.reactivex.subjects.a.x1().v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(AutoUpdateInfo autoUpdateInfo) throws Exception {
        if (autoUpdateInfo != null) {
            this.f66031c.setValue(autoUpdateInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingDevice Z(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingDevice thingDevice = (ThingDevice) it.next();
            if (TextUtils.equals(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), ac0.a.h(thingDevice.getThingName()))) {
                return thingDevice;
            }
        }
        return new ThingDevice(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t a0(Throwable th2) throws Exception {
        T t11 = this.mThingContext;
        boolean z11 = (t11 == 0 || ((TPCameraDeviceContext) t11).getCameraDevice() == null || ((TPCameraDeviceContext) this.mThingContext).getCameraDevice().getThingDevice() != null) ? false : true;
        qb0.a.f("FirmwareUpdate", "isCameraDeviceNotIoT=" + z11);
        return z11 ? ((ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class)).U().R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.b6
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66218a.Z((List) obj);
            }
        }).t0(new ThingDevice(null)).P(new a()) : V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f66037i.postValue(latestFirmwareInfo);
        this.f66033e.onNext(new o20.a<>(latestFirmwareInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f66037i.postValue(latestFirmwareInfo);
        this.f66033e.onNext(new o20.a<>(latestFirmwareInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        this.f66033e.onNext(new o20.a<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t e0(o20.a aVar) throws Exception {
        return aVar.a() != null ? ze0.q.h0((LatestFirmwareInfo) aVar.a()) : ze0.q.L(aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        this.f66035g.onNext(new o20.a<>(firmwareUpdateStatus));
        boolean z11 = !"normal".equals(firmwareUpdateStatus.getStatus());
        if (Q(this.f66030b, Boolean.valueOf(z11))) {
            return;
        }
        this.f66030b.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        this.f66035g.onNext(new o20.a<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t h0(o20.a aVar) throws Exception {
        return aVar.a() != null ? ze0.q.h0((FirmwareUpdateStatus) aVar.a()) : ze0.q.L(aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(AutoUpdateInfo autoUpdateInfo, Boolean bool) throws Exception {
        this.f66031c.setValue(autoUpdateInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean j0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(StartUpdateFirmwareInfo startUpdateFirmwareInfo) throws Exception {
        this.f66030b.setValue(Boolean.TRUE);
    }

    private boolean l0() {
        return this.f66034f <= 0 || System.currentTimeMillis() - this.f66034f > WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    private boolean m0() {
        return this.f66036h <= 0 || System.currentTimeMillis() - this.f66036h > WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    public <T> boolean Q(MutableLiveData<T> mutableLiveData, T t11) {
        if (mutableLiveData.getValue() == null && t11 == null) {
            return true;
        }
        if (mutableLiveData.getValue() == null || t11 == null) {
            return false;
        }
        return mutableLiveData.getValue().equals(t11);
    }

    public ze0.q<AutoUpdateInfo> R() {
        return t().D2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66732a.Y((AutoUpdateInfo) obj);
            }
        });
    }

    public ze0.q<FirmwareUpdateStatus> S() {
        return V().q0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66749a.a0((Throwable) obj);
            }
        });
    }

    public ze0.q<LatestFirmwareInfo> T() {
        ALCameraDevice cameraDevice = getIoTDeviceContext().getCameraDevice();
        return (cameraDevice == null || cameraDevice.isUserRoleTypeDevice()) ? ze0.q.h0(new LatestFirmwareInfo(null, null, null, null, null)).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.c6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66244a.b0((LatestFirmwareInfo) obj);
            }
        }) : t().c3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.d6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66328a.c0((LatestFirmwareInfo) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66348a.d0((Throwable) obj);
            }
        });
    }

    public ze0.q<LatestFirmwareInfo> U() {
        if (!l0()) {
            return this.f66033e.W0(1L).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.h6
                @Override // df0.l
                public final Object apply(Object obj) {
                    return FirmwareRepository.e0((o20.a) obj);
                }
            }).c1(15L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        }
        this.f66034f = System.currentTimeMillis();
        return T();
    }

    public ze0.q<FirmwareUpdateStatus> V() {
        return t().d3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.j6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66453a.f0((FirmwareUpdateStatus) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.k6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66475a.g0((Throwable) obj);
            }
        });
    }

    public ze0.q<FirmwareUpdateStatus> W() {
        if (!m0()) {
            return this.f66035g.W0(1L).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.a6
                @Override // df0.l
                public final Object apply(Object obj) {
                    return FirmwareRepository.h0((o20.a) obj);
                }
            }).c1(15L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        }
        this.f66036h = System.currentTimeMillis();
        return V();
    }

    public LiveData<LatestFirmwareInfo> X() {
        return this.f66037i;
    }

    public void n0() {
        this.f66034f = 0L;
        this.f66036h = 0L;
    }

    public ze0.q<Boolean> o0(final AutoUpdateInfo autoUpdateInfo) {
        return t().I7(autoUpdateInfo).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.f6
            @Override // df0.l
            public final Object apply(Object obj) {
                return FirmwareRepository.j0((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.g6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66391a.i0(autoUpdateInfo, (Boolean) obj);
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.base.CameraBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        super.onCleared();
        this.f66032d = 0L;
        this.f66034f = 0L;
        this.f66036h = 0L;
    }

    public ze0.q<StartUpdateFirmwareInfo> p0() {
        return t().l2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.i6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66434a.k0((StartUpdateFirmwareInfo) obj);
            }
        });
    }
}
