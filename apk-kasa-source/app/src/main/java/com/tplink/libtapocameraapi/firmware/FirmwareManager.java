package com.tplink.libtapocameraapi.firmware;

import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.g;
import df0.l;
import df0.n;
import g20.b;
import g20.m;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import s7.a;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class FirmwareManager extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f65879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, m> f65880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PublishSubject<String> f65881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.reactivex.disposables.a f65882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c<b<List<String>>> f65883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TPIoTClientManager f65884j;

    public FirmwareManager(n7.b bVar) {
        super(bVar);
        this.f65882h = new io.reactivex.disposables.a();
        this.f65880f = new ConcurrentHashMap();
        this.f65879e = new ArrayList();
        c cVarV1 = io.reactivex.subjects.a.x1().v1();
        this.f65883i = cVarV1;
        cVarV1.onNext(new b(new ArrayList()));
        this.f65881g = PublishSubject.x1();
        this.f65884j = (TPIoTClientManager) s7.b.a(bVar, TPIoTClientManager.class);
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(String str, Throwable th2) throws Exception {
        T(str, "normal", Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean B(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.FIRMWARE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t C(FirmwareRepository firmwareRepository, CameraComponent cameraComponent) throws Exception {
        return firmwareRepository.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(String str, FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        qb0.a.f("FirmwareManager", str + SSLClient.WHITE_SPACE + firmwareUpdateStatus.getStatus() + SSLClient.WHITE_SPACE + firmwareUpdateStatus.getLastUpgradingSuccess());
        T(str, firmwareUpdateStatus.getStatus(), Boolean.valueOf(firmwareUpdateStatus.getLastUpgradingSuccess()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean E(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.FIRMWARE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t G(FirmwareRepository firmwareRepository, final String str, CameraComponent cameraComponent) throws Exception {
        return firmwareRepository.U().G(new g() { // from class: g20.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76307a.F(str, (LatestFirmwareInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(String str, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        qb0.a.f("FirmwareManager", str + SSLClient.WHITE_SPACE + latestFirmwareInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean I(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.FIRMWARE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t K(FirmwareRepository firmwareRepository, final String str, CameraComponent cameraComponent) throws Exception {
        return firmwareRepository.T().G(new g() { // from class: g20.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76286a.J(str, (LatestFirmwareInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(String str, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        qb0.a.f("FirmwareManager", str + SSLClient.WHITE_SPACE + latestFirmwareInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean M(String str, String str2) throws Exception {
        return str2.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m N(String str) throws Exception {
        return this.f65880f.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List O(b bVar) throws Exception {
        return bVar.a() == null ? new ArrayList() : (List) bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t P(List list) throws Exception {
        w(list);
        v(list);
        return q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(List list) {
        this.f65879e.clear();
        if (list != null) {
            qb0.a.d("CameraClientDifferent", "FirmwareManager prepareDevice LiveData onChanged");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) it.next();
                if (aLCameraDevice.getDeviceState() == null || EnumIoTDeviceState.LOADING == aLCameraDevice.getDeviceState()) {
                    return;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ALCameraDevice aLCameraDevice2 = (ALCameraDevice) it2.next();
                if (EnumIoTDeviceState.ONLINE == aLCameraDevice2.getDeviceState()) {
                    this.f65879e.add(aLCameraDevice2.getDeviceIdMD5());
                } else if (EnumIoTDeviceState.OFFLINE == aLCameraDevice2.getDeviceState()) {
                    qb0.a.d("CameraClientDifferent", "FirmwareManager create FirmwareRepository deviceId: " + aLCameraDevice2.getDeviceId());
                    this.f65879e.add(aLCameraDevice2.getDeviceIdMD5());
                    ((FirmwareRepository) d.e(aLCameraDevice2.getDeviceIdMD5(), FirmwareRepository.class)).n0();
                }
            }
        }
        this.f65883i.onNext(new b<>(new ArrayList(this.f65879e)));
    }

    private void S() {
        this.f65884j.b1().observeForever(new Observer() { // from class: g20.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76301a.Q((List) obj);
            }
        });
    }

    private void v(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (final String str : list) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
            if (baseALIoTDeviceW0 == null || EnumIoTDeviceState.ONLINE == baseALIoTDeviceW0.getDeviceState()) {
                CommonCameraRepository commonCameraRepository = (CommonCameraRepository) d.e(str, CommonCameraRepository.class);
                final FirmwareRepository firmwareRepository = (FirmwareRepository) d.e(str, FirmwareRepository.class);
                this.f65882h.c(commonCameraRepository.V1().N(new n() { // from class: g20.o
                    @Override // df0.n
                    public final boolean test(Object obj) {
                        return FirmwareManager.B((CameraComponent) obj);
                    }
                }).P(new l() { // from class: g20.p
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return FirmwareManager.C(firmwareRepository, (CameraComponent) obj);
                    }
                }).D0(new t20.b(new int[]{60, 60})).G(new g() { // from class: g20.q
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f76303a.D(str, (FirmwareUpdateStatus) obj);
                    }
                }).E(new g() { // from class: g20.r
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f76305a.A(str, (Throwable) obj);
                    }
                }).L0());
            } else {
                T(str, "normal", Boolean.FALSE);
            }
        }
    }

    private void w(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (final String str : list) {
            qb0.a.d("FirmwareManager", "getAllDeviceFirmwareInfo:  " + str);
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
            if (baseALIoTDeviceW0 == null || EnumIoTDeviceState.ONLINE == baseALIoTDeviceW0.getDeviceState()) {
                qb0.a.f("CameraClientDifferent", "FirmwareManager getAllDeviceFirmwareInfo create Repo deviceIdMD5: " + str);
                CommonCameraRepository commonCameraRepository = (CommonCameraRepository) d.e(str, CommonCameraRepository.class);
                final FirmwareRepository firmwareRepository = (FirmwareRepository) d.e(str, FirmwareRepository.class);
                this.f65882h.c(commonCameraRepository.V1().N(new n() { // from class: g20.a0
                    @Override // df0.n
                    public final boolean test(Object obj) {
                        return FirmwareManager.E((CameraComponent) obj);
                    }
                }).P(new l() { // from class: g20.b0
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return this.f76279a.G(firmwareRepository, str, (CameraComponent) obj);
                    }
                }).N0(new g() { // from class: g20.c0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        FirmwareManager.H(str, (LatestFirmwareInfo) obj);
                    }
                }, new bb.d()));
            }
        }
    }

    public void R() {
        this.f65883i.J0(1L).W0(1L).i0(new l() { // from class: g20.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return FirmwareManager.O((b) obj);
            }
        }).P(new l() { // from class: g20.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76315a.P((List) obj);
            }
        }).c1(30L, TimeUnit.SECONDS).L0();
    }

    public void T(String str, String str2, Boolean bool) {
        m mVar = this.f65880f.get(str);
        if (mVar == null) {
            mVar = new m();
        }
        mVar.j("normal".equals(str2));
        mVar.k(bool.booleanValue());
        this.f65880f.put(str, mVar);
        this.f65881g.onNext(str);
    }

    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void J(String str, LatestFirmwareInfo latestFirmwareInfo) {
        m mVar = this.f65880f.get(str);
        if (mVar == null) {
            mVar = new m();
        }
        mVar.i(latestFirmwareInfo.getVersion());
        mVar.g(latestFirmwareInfo.getRelease_log());
        mVar.h(latestFirmwareInfo.getType());
        this.f65880f.put(str, mVar);
        BaseALIoTDevice baseALIoTDeviceS1 = this.f65884j.s1(str);
        if (baseALIoTDeviceS1 != null) {
            this.f65884j.t0(str, g20.a.a(baseALIoTDeviceS1, latestFirmwareInfo));
        }
    }

    public void V(String str) {
        this.f65880f.remove(str);
        x(str);
    }

    public void x(final String str) {
        CommonCameraRepository commonCameraRepository = (CommonCameraRepository) d.e(str, CommonCameraRepository.class);
        final FirmwareRepository firmwareRepository = (FirmwareRepository) d.e(str, FirmwareRepository.class);
        this.f65882h.c(commonCameraRepository.V1().N(new n() { // from class: g20.v
            @Override // df0.n
            public final boolean test(Object obj) {
                return FirmwareManager.I((CameraComponent) obj);
            }
        }).P(new l() { // from class: g20.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76311a.K(firmwareRepository, str, (CameraComponent) obj);
            }
        }).N0(new g() { // from class: g20.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                FirmwareManager.L(str, (LatestFirmwareInfo) obj);
            }
        }, new bb.d()));
    }

    public m y(String str) {
        return this.f65880f.get(str);
    }

    public q<m> z(final String str) {
        return this.f65881g.N(new n() { // from class: g20.t
            @Override // df0.n
            public final boolean test(Object obj) {
                return FirmwareManager.M(str, (String) obj);
            }
        }).i0(new l() { // from class: g20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f76310a.N((String) obj);
            }
        }).o0(bf0.a.a());
    }
}
