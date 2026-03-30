package com.tplink.iot.viewmodel.quicksetup.subg;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.params.SubThingAddListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingAddParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingCategoryScanParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.camerahub.AddScanChildDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubModel;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapocameranetwork.model.camerahub.GenericChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtapoiotapi.repository.child.SubGQuickSetupRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildDeviceListBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import sx.g;

/* JADX INFO: loaded from: classes5.dex */
public class SubGViewModel extends SubGBaseViewModel {
    public final ObservableField<String> A;
    public final ObservableField<String> B;
    public final ObservableField<String> H;
    public final ObservableInt I;
    public final ObservableInt L;
    public final ObservableInt M;
    private boolean M1;
    private final MutableLiveData<p20.a<zy.n<SubThingScanListResult>>> P;
    private final MutableLiveData<p20.a<zy.n<InheritInfoResult>>> Q;
    private final MutableLiveData<p20.a<Boolean>> W;
    public final MutableLiveData<p20.a<Boolean>> X;
    public final MutableLiveData<p20.a<Boolean>> Y;
    public final MutableLiveData<p20.a<Boolean>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SubDeviceModel f61966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private sx.g f61967b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final MutableLiveData<p20.a<zy.n<ScanChildDeviceList>>> f61968b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private qx.d f61969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SubThingSetupInfo f61970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ChildBasicInfo f61971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public PairingDeviceInfo f61972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61973g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f61974i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final FamilyManagerRepository f61975i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f61976k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f61977o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f61978p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final MutableLiveData<p20.a<Integer>> f61979p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final ThingCloudRepository f61980p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BaseALIoTDevice f61981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ReplaySubject<Integer> f61982r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f61983s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.reactivex.disposables.b f61984v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final TPIoTClientManager f61985v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f61986w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f61987x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Nullable
    private SubGQuickSetupRepository f61988x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f61989y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Nullable
    private CameraHubChildControlRepository f61990y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SubGOnboardingEntry f61991z;

    public SubGViewModel(@NonNull Application application) {
        super(application);
        this.f61966a = SubDeviceModel.SENSOR_T100;
        this.f61967b = g.a.f89470a;
        this.f61969c = qx.b.f87311a;
        this.f61973g = false;
        this.f61989y = true;
        this.f61991z = SubGOnboardingEntry.SELECT_CATEGORY_NEW;
        this.A = new ObservableField<>("");
        this.B = new ObservableField<>("");
        this.H = new ObservableField<>("");
        this.I = new ObservableInt(0);
        this.L = new ObservableInt(0);
        this.M = new ObservableInt(0);
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        this.X = new MutableLiveData<>();
        this.Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        this.f61979p0 = new MutableLiveData<>();
        this.f61968b1 = new MutableLiveData<>();
        this.M1 = false;
        p7.b bVarC = s7.b.c(u10.a.g());
        this.f61975i1 = (FamilyManagerRepository) bVarC.a(FamilyManagerRepository.class);
        this.f61980p1 = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.f61985v1 = (TPIoTClientManager) bVarC.a(TPIoTClientManager.class);
    }

    private void A0() {
        String strO0 = O0();
        if (this.f61990y1 == null || TextUtils.isEmpty(strO0)) {
            qb0.a.f("SubGViewModel", "getChildInheritInfoByCameraHub() return");
            this.Q.postValue(new p20.a<>(new zy.n(1, null)));
        } else if (!this.f61966a.isCamera()) {
            this.f61990y1.L(strO0).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.b0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62021a.v1((InheritInfoResult) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62026a.w1((Throwable) obj);
                }
            }).L0();
        } else {
            qb0.a.f("SubGViewModel", "getChildInheritInfoByCameraHub() child camera no inherit.");
            this.Q.postValue(new p20.a<>(new zy.n(1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(Throwable th2) throws Exception {
        this.P.postValue(new p20.a<>(new zy.n(1, null)));
    }

    private void B0() {
        String strO0 = O0();
        if (this.f61988x1 != null && !TextUtils.isEmpty(strO0)) {
            this.f61988x1.F1(strO0).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.r1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62123a.x1((InheritInfoResult) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.s1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62125a.y1((Throwable) obj);
                }
            }).L0();
        } else {
            qb0.a.f("SubGViewModel", "getChildInheritInfoByIoTHub() return");
            this.Q.postValue(new p20.a<>(new zy.n(1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(ScanChildDeviceList scanChildDeviceList) throws Exception {
        this.f61968b1.postValue(new p20.a<>(new zy.n(0, scanChildDeviceList)));
    }

    private void B2() {
        this.f61985v1.F3(this.f61981q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(Throwable th2) throws Exception {
        qb0.a.g("SubGViewModel", th2, "CameraHub getScanChildDeviceList error: " + g80.u.a(th2), new Object[0]);
        this.f61968b1.postValue(new p20.a<>(new zy.n(1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(SubThingScanListResult subThingScanListResult) throws Exception {
        this.P.postValue(new p20.a<>(new zy.n(0, subThingScanListResult)));
    }

    private void D2(int i11) {
        this.f61987x = true;
        t0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E1(Throwable th2) throws Exception {
        this.P.postValue(new p20.a<>(new zy.n(1, null)));
    }

    private void E2(@Nullable ChildBasicInfo childBasicInfo, @Nullable ThingDevice thingDevice) {
        if (this.f61981q == null) {
            this.f61981q = new ALCameraDevice();
        }
        if (childBasicInfo != null) {
            BaseALIoTDevice baseALIoTDevice = this.f61981q;
            if (baseALIoTDevice instanceof ALCameraDevice) {
                ((ALCameraDevice) baseALIoTDevice).setBasicInfo(childBasicInfo);
            }
        }
        if (thingDevice != null) {
            this.f61981q.setThingDevice(thingDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean F1(ThingListPageParams thingListPageParams, IoTDataWrapper ioTDataWrapper, String str, PageListResult pageListResult) throws Exception {
        List data = pageListResult.getData();
        if (data == null || data.isEmpty()) {
            return Boolean.FALSE;
        }
        boolean z11 = true;
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        ioTDataWrapper.setData(Integer.valueOf(((Integer) ioTDataWrapper.getData()).intValue() + data.size()));
        Iterator it = data.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            ThingInfo thingInfo = (ThingInfo) it.next();
            if (TextUtils.equals(b1() ? thingInfo.getOriginalThingName() : thingInfo.getThingName(), str)) {
                G2(new ThingDevice(thingInfo));
                B2();
                break;
            }
        }
        if (z11) {
            return Boolean.TRUE;
        }
        if (((Integer) ioTDataWrapper.getData()).intValue() >= pageListResult.getTotal()) {
            return Boolean.FALSE;
        }
        throw new CloudException(-2, "DATA_RETRY");
    }

    private void F2(@Nullable IoTSubDevice ioTSubDevice, @Nullable ThingDevice thingDevice) {
        if (this.f61981q == null) {
            this.f61981q = new ALIoTDevice(ioTSubDevice);
        }
        if (ioTSubDevice != null) {
            this.f61981q.setLocalIoTDevice(ioTSubDevice);
        }
        if (thingDevice != null) {
            this.f61981q.setThingDevice(thingDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean G1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    private void G2(@Nullable ThingDevice thingDevice) {
        if (thingDevice != null) {
            if (thingDevice.isTapoCamera()) {
                E2(null, thingDevice);
            } else {
                F2(null, thingDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(Throwable th2) throws Exception {
        int iA = g80.u.a(th2);
        if (iA == -1011) {
            this.f61968b1.postValue(new p20.a<>(new zy.n(iA, null)));
        } else {
            this.f61968b1.postValue(new p20.a<>(new zy.n(1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(Throwable th2) throws Exception {
        int iA = g80.u.a(th2);
        if (iA == -1011) {
            this.P.postValue(new p20.a<>(new zy.n(iA, null)));
        } else {
            this.P.postValue(new p20.a<>(new zy.n(1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1() throws Exception {
        qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfoByCameraHub for Child Camera complete");
        this.Z.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(Throwable th2) throws Exception {
        qb0.a.g("SubGViewModel", th2, "Local setChildDeviceQsInfoByCameraHub for Child Camera error", new Object[0]);
        this.Z.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N1() throws Exception {
        qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfoByCameraHub for IoT SubG complete");
        this.Z.postValue(new p20.a<>(Boolean.TRUE));
    }

    @Nullable
    private String O0() {
        BaseALIoTDevice baseALIoTDevice = this.f61981q;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (TextUtils.isEmpty(deviceId) && !TextUtils.isEmpty(this.f61977o)) {
            if (b1()) {
                deviceId = this.f61977o + "00";
            } else {
                deviceId = this.f61977o;
            }
        }
        qb0.a.e("getRealChildDeviceId deviceModel: " + this.f61966a.value() + " id: " + deviceId);
        return deviceId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O1(Throwable th2) throws Exception {
        qb0.a.g("SubGViewModel", th2, "Local setChildDeviceQsInfoByCameraHub for IoT SubG error", new Object[0]);
        this.Z.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1() throws Exception {
        qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfoByIoTHub complete");
        this.Z.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfoByIoTHub error");
        this.Z.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R1() throws Exception {
        qb0.a.f("SubGViewModel", "Cloud setChildDeviceQsInfo complete");
        this.Z.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "Cloud setChildDeviceQsInfo error");
        this.Z.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T1() throws Exception {
        this.W.postValue(new p20.a<>(Boolean.TRUE));
    }

    private void U0() {
        CameraHubChildControlRepository cameraHubChildControlRepository = this.f61990y1;
        if (cameraHubChildControlRepository == null) {
            this.f61968b1.postValue(new p20.a<>(new zy.n(1, null)));
        } else {
            cameraHubChildControlRepository.O().R0(jf0.a.c()).z0(2L).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.n0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62104a.B1((ScanChildDeviceList) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.o0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62111a.C1((Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "setChildInheritInfoByCameraHub() failed: " + th2);
        this.W.postValue(new p20.a<>(Boolean.FALSE));
    }

    private void V0(String... strArr) {
        CameraHubChildControlRepository cameraHubChildControlRepository = this.f61990y1;
        if (cameraHubChildControlRepository == null) {
            this.P.postValue(new p20.a<>(new zy.n(1, null)));
        } else {
            cameraHubChildControlRepository.P(Arrays.asList(strArr)).z0(1L).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.p0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62113a.D1((SubThingScanListResult) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.q0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62117a.E1((Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V1() throws Exception {
        this.W.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "setChildInheritInfoByIoTHub() failed: " + th2);
        this.W.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t X1(Long l11) throws Exception {
        return this.f61985v1.n1(this.f61981q.getDeviceIdMD5()).J(this.f61981q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Y1(Boolean bool) throws Exception {
        return this.f61981q.getDeviceState() == EnumIoTDeviceState.ONLINE ? ze0.q.h0(Boolean.TRUE) : ze0.q.L(new Throwable("Device is offline."));
    }

    private void Z1() {
        this.f61986w = true;
        a2(548);
    }

    private void a2(int i11) {
        ReplaySubject<Integer> replaySubject;
        qb0.a.e("noFindDeviceResult errorCode: " + i11);
        if (!this.f61987x || !this.f61986w || (replaySubject = this.f61982r) == null || replaySubject.t1()) {
            return;
        }
        this.f61982r.onNext(0);
        this.f61982r.onComplete();
    }

    private boolean b1() {
        SubDeviceModel subDeviceModel = this.f61966a;
        return subDeviceModel == SubDeviceModel.SWITCH_S210 || subDeviceModel == SubDeviceModel.SWITCH_S220;
    }

    private void b2() {
        this.f61987x = true;
        a2(543);
    }

    private ze0.q<Boolean> c2() {
        final String deviceId;
        ChildBasicInfo childBasicInfo = this.f61971e;
        if (childBasicInfo != null) {
            deviceId = childBasicInfo.getDeviceId();
        } else {
            SubThingSetupInfo subThingSetupInfo = this.f61970d;
            deviceId = subThingSetupInfo != null ? subThingSetupInfo.getDeviceId() : null;
        }
        final ThingListPageParams thingListPageParams = new ThingListPageParams(0, 20);
        final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(0);
        return this.f61980p1.w0(thingListPageParams, yc0.a.b()).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.n1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f62105a.F1(thingListPageParams, ioTDataWrapper, deviceId, (PageListResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.o1
            @Override // df0.n
            public final boolean test(Object obj) {
                return SubGViewModel.G1((Throwable) obj);
            }
        }).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1() throws Exception {
        this.Y.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1(Throwable th2) throws Exception {
        this.Y.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1() throws Exception {
        this.Y.postValue(new p20.a<>(Boolean.TRUE));
    }

    private void h2(final String... strArr) {
        CameraHubChildControlRepository cameraHubChildControlRepository = this.f61990y1;
        if (cameraHubChildControlRepository == null) {
            this.f61968b1.postValue(new p20.a<>(new zy.n(1, null)));
        } else {
            cameraHubChildControlRepository.X(Arrays.asList(strArr)).G(jf0.a.c()).y(2L).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.p1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62114a.H1(strArr);
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.q1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62118a.I1((Throwable) obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i1(Throwable th2) throws Exception {
        this.Y.postValue(new p20.a<>(Boolean.FALSE));
    }

    private void i2(final String... strArr) {
        if (this.f61988x1 == null) {
            this.P.postValue(new p20.a<>(new zy.n(1, null)));
            return;
        }
        SubThingCategoryScanParams subThingCategoryScanParams = new SubThingCategoryScanParams();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(new SubThingCategoryBean(str));
        }
        subThingCategoryScanParams.setScanList(arrayList);
        this.f61988x1.D1(subThingCategoryScanParams).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.d0
            @Override // df0.a
            public final void run() throws Exception {
                this.f62061a.J1(strArr);
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62067a.K1((Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t j1(Long l11) throws Exception {
        return c2();
    }

    private void j2(int i11) {
        qb0.a.f("SubGViewModel", "setChildDeviceQsInfo findType = " + i11);
        n0();
        if (this.M1) {
            k2(i11);
        } else {
            l2(i11);
        }
        if (this.f61989y) {
            this.f61989y = false;
            v2(this.B.get());
        }
    }

    private void k0() {
        SubThingSetupInfo subThingSetupInfo;
        if (this.f61990y1 == null || (subThingSetupInfo = this.f61970d) == null) {
            this.Y.postValue(new p20.a<>(Boolean.FALSE));
        } else {
            this.f61990y1.H(Collections.singletonList(new AddScanChildDeviceInfo(subThingSetupInfo.getDeviceId(), this.f61970d.getCategory()))).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.h0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62080a.f1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.i0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62084a.g1((Throwable) obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(Boolean bool) throws Exception {
        qb0.a.e("findDeviceByCloud doOnNext isFind: " + bool);
        if (bool.booleanValue()) {
            q0();
        } else {
            Z1();
        }
    }

    private void k2(int i11) {
        if (this.f61990y1 == null) {
            qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfoByCameraHub error null repo");
            this.Z.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        String strO0 = O0();
        if (this.f61966a.isCamera()) {
            this.f61990y1.U(strO0, this.A.get(), this.H.get()).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.a1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62018a.L1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.b1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62022a.M1((Throwable) obj);
                }
            }).C();
        } else {
            this.f61990y1.V(strO0, this.A.get(), this.H.get()).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.c1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62027a.N1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62063a.O1((Throwable) obj);
                }
            }).C();
        }
    }

    private void l0() {
        SubThingSetupInfo subThingSetupInfo;
        if (this.f61988x1 == null || (subThingSetupInfo = this.f61970d) == null) {
            this.Y.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        SubThingAddParams subThingAddParams = new SubThingAddParams(subThingSetupInfo.getDeviceId(), this.f61970d.getCategory());
        ArrayList arrayList = new ArrayList();
        arrayList.add(subThingAddParams);
        this.f61988x1.C1(new SubThingAddListParams(arrayList)).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.t1
            @Override // df0.a
            public final void run() throws Exception {
                this.f62128a.h1();
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.u1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62132a.i1((Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(Throwable th2) throws Exception {
        qb0.a.e("findDeviceByCloud doOnError");
        Z1();
    }

    private void l2(int i11) {
        if (this.f61988x1 == null) {
            qb0.a.f("SubGViewModel", "Local setChildDeviceQsInfo error null repo");
            this.Z.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        String strO0 = O0();
        if (this.f61988x1 == null || TextUtils.isEmpty(strO0)) {
            qb0.a.f("SubGViewModel", "setChildDeviceQsInfo error: null repository or null real child device id");
            this.Z.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        if (i11 == 1) {
            DeviceInfoParams deviceInfoParams = new DeviceInfoParams();
            deviceInfoParams.setAvatar(this.H.get());
            deviceInfoParams.setNickname(this.A.get());
            this.f61988x1.O1(deviceInfoParams, strO0).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.j1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62089a.P1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.k1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62093a.Q1((Throwable) obj);
                }
            }).C();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f61988x1.E1(strO0, this.A.get(), this.H.get()));
        SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams = new SubThingQuickSetupInfoListParams();
        subThingQuickSetupInfoListParams.setDataList(arrayList);
        qb0.a.f("SubGViewModel", "setChildDeviceQsInfo By Cloud");
        this.f61988x1.N1(subThingQuickSetupInfoListParams).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.l1
            @Override // df0.a
            public final void run() throws Exception {
                this.f62097a.R1();
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.m1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62101a.S1((Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(Integer num) throws Exception {
        qb0.a.e("findDeviceByTDPAndCloud doOnNext");
        n0();
        j2(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean n1(PageParams pageParams, String str, GenericChildDeviceList genericChildDeviceList) throws Exception {
        boolean z11;
        if (genericChildDeviceList.getChildDeviceList() == null) {
            return Boolean.FALSE;
        }
        List<com.google.gson.j> childDeviceList = genericChildDeviceList.getChildDeviceList();
        pageParams.setStartIndex(pageParams.getStartIndex() + childDeviceList.size());
        Iterator<com.google.gson.j> it = childDeviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            com.google.gson.j next = it.next();
            z11 = true;
            if (CameraHubModel.isChildCameraType(next)) {
                ChildBasicInfo childBasicInfoTransformIntoChildBasicInfo = CameraHubModel.transformIntoChildBasicInfo(next);
                if (TextUtils.equals(childBasicInfoTransformIntoChildBasicInfo.getDeviceId(), str)) {
                    E2(childBasicInfoTransformIntoChildBasicInfo, null);
                    B2();
                    break;
                }
            } else {
                IoTSubDevice ioTSubDeviceB = h20.a.b(next);
                if (TextUtils.equals(b1() ? ioTSubDeviceB.getOriginalDeviceId() : ioTSubDeviceB.getDeviceId(), str)) {
                    F2(ioTSubDeviceB, null);
                    B2();
                    break;
                }
            }
        }
        if (z11) {
            return Boolean.TRUE;
        }
        if (pageParams.getStartIndex() >= genericChildDeviceList.getSum()) {
            return Boolean.FALSE;
        }
        throw new CloudException(-2, "DATA_RETRY");
    }

    private void o0() {
        io.reactivex.disposables.b bVar = this.f61984v;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f61984v.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean o1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    private void p0() {
        io.reactivex.disposables.b bVar = this.f61983s;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f61983s.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(boolean z11, Boolean bool) throws Exception {
        qb0.a.e("getChildDeviceListByCameraHub onNext isFind=" + bool + " isLocal=" + z11);
        if (bool.booleanValue()) {
            qb0.a.f("SubGViewModel", "getChildDeviceListByCameraHub find success");
            D2(z11 ? 1 : 3);
        } else {
            qb0.a.f("SubGViewModel", "getChildDeviceListByCameraHub find fail");
            b2();
        }
    }

    private void q0() {
        this.f61986w = true;
        t0(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(Throwable th2) throws Exception {
        b2();
        qb0.a.g("SubGViewModel", th2, "getChildDeviceListByCameraHub find error", new Object[0]);
    }

    private void r0() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f61984v = ze0.q.f1(3L, timeUnit).P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.x0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f62140a.j1((Long) obj);
            }
        }).c1(20L, timeUnit).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.y0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62143a.k1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.z0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62146a.l1((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean r1(RulePageParams rulePageParams, ChildDeviceListBean childDeviceListBean) throws Exception {
        boolean z11;
        if (childDeviceListBean.getChildDeviceList() == null) {
            return Boolean.FALSE;
        }
        List<IoTSubDevice> childDeviceList = childDeviceListBean.getChildDeviceList();
        rulePageParams.setStartIndex(rulePageParams.getStartIndex() + childDeviceList.size());
        Iterator<IoTSubDevice> it = childDeviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            IoTSubDevice next = it.next();
            if (TextUtils.equals(b1() ? next.getOriginalDeviceId() : next.getDeviceId(), this.f61970d.getDeviceId())) {
                F2(next, null);
                B2();
                z11 = true;
                break;
            }
        }
        if (z11) {
            return Boolean.TRUE;
        }
        if (rulePageParams.getStartIndex() >= childDeviceListBean.getSum()) {
            return Boolean.FALSE;
        }
        throw new CloudException(-2, "DATA_RETRY");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean s1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    private void t0(int i11) {
        if (i11 == 3 && !this.f61986w) {
            qb0.a.f("SubGViewModel", "findDeviceResult LOCAL_FIND_DEVICE_THROUGH_REMOTE and not isCloudFindFinish");
            return;
        }
        ReplaySubject<Integer> replaySubject = this.f61982r;
        if (replaySubject == null || replaySubject.t1()) {
            return;
        }
        this.f61982r.onNext(Integer.valueOf(i11));
        this.f61982r.onComplete();
        if (!this.f61987x) {
            p0();
        }
        if (this.f61986w) {
            return;
        }
        o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            qb0.a.f("SubGViewModel", "getChildDeviceListByIoTHub find success");
            D2(1);
        } else {
            qb0.a.f("SubGViewModel", "getChildDeviceListByIoTHub find fail");
            b2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(Throwable th2) throws Exception {
        b2();
        qb0.a.f("SubGViewModel", "getChildDeviceListByIoTHub find error");
    }

    @SuppressLint({"CheckResult"})
    private void u2(String str, String str2, List<String> list) {
        String id2;
        boolean z11;
        List<RoomInfo> listG0 = G0();
        if (listG0 != null) {
            for (RoomInfo roomInfo : listG0) {
                if (TextUtils.equals(roomInfo.getName(), str2)) {
                    id2 = roomInfo.getId();
                    z11 = false;
                    break;
                }
            }
            id2 = null;
            z11 = true;
        } else {
            id2 = null;
            z11 = true;
        }
        this.f61975i1.Q(list, str, id2, str2, z11, true).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(InheritInfoResult inheritInfoResult) throws Exception {
        this.Q.postValue(new p20.a<>(new zy.n(0, inheritInfoResult)));
    }

    private void w0() {
        if (this.M1) {
            x0();
        } else {
            y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "getChildInheritInfoByCameraHub() failed: " + th2);
        this.Q.postValue(new p20.a<>(new zy.n(1, null)));
    }

    @SuppressLint({"CheckResult"})
    private void x0() {
        CameraHubChildControlRepository cameraHubChildControlRepository = this.f61990y1;
        if (cameraHubChildControlRepository == null) {
            this.f61987x = true;
            a2(543);
            qb0.a.f("SubGViewModel", "getChildDeviceListByCameraHub() null camera hub repository. return");
        } else {
            final String str = this.f61977o;
            final boolean zA = cameraHubChildControlRepository.A();
            final PageParams pageParams = new PageParams(0);
            this.f61983s = this.f61990y1.K(pageParams).z0(1L).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.r0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f62120a.n1(pageParams, str, (GenericChildDeviceList) obj);
                }
            }).B0(new df0.n() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.s0
                @Override // df0.n
                public final boolean test(Object obj) {
                    return SubGViewModel.o1((Throwable) obj);
                }
            }).A(new t0(this)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.u0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62130a.p1(zA, (Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.v0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62134a.q1((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(InheritInfoResult inheritInfoResult) throws Exception {
        this.Q.postValue(new p20.a<>(new zy.n(0, inheritInfoResult)));
    }

    @SuppressLint({"CheckResult"})
    private void y0() {
        if (this.f61988x1 != null && this.f61970d != null) {
            final RulePageParams rulePageParams = new RulePageParams(0);
            this.f61983s = this.f61988x1.getChildDeviceListByPage(rulePageParams).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.e1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f62068a.r1(rulePageParams, (ChildDeviceListBean) obj);
                }
            }).B0(new df0.n() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.f1
                @Override // df0.n
                public final boolean test(Object obj) {
                    return SubGViewModel.s1((Throwable) obj);
                }
            }).A(new t0(this)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.g1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62077a.t1((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.i1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62085a.u1((Throwable) obj);
                }
            });
        } else {
            this.f61987x = true;
            a2(543);
            qb0.a.f("SubGViewModel", "getChildDeviceListByIoTHub()  return ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(Throwable th2) throws Exception {
        qb0.a.f("SubGViewModel", "getChildInheritInfoByIoTHub() failed: " + th2);
        this.Q.postValue(new p20.a<>(new zy.n(1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(SubThingScanListResult subThingScanListResult) throws Exception {
        this.P.postValue(new p20.a<>(new zy.n(0, subThingScanListResult)));
    }

    public void A2(String str) {
        this.f61974i = str;
    }

    public MutableLiveData<p20.a<zy.n<InheritInfoResult>>> C0() {
        return this.Q;
    }

    public void C2() {
        if (this.f61981q != null) {
            qb0.a.d("SubGViewModel", "syncChildComponentInfoAndDeviceInfo");
            ze0.q.f1(2L, TimeUnit.SECONDS).P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.f0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f62073a.X1((Long) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.g0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f62076a.Y1((Boolean) obj);
                }
            }).z0(2L).L0();
        }
    }

    public SubThingSetupInfo D0() {
        return this.f61970d;
    }

    @Nullable
    public String E0() {
        return this.f61977o;
    }

    @Nullable
    public String F0() {
        if (TextUtils.isEmpty(this.f61977o)) {
            return null;
        }
        return ac0.a.h(this.f61977o);
    }

    @Nullable
    public List<RoomInfo> G0() {
        if (this.f61975i1.d0() == null) {
            return null;
        }
        return this.f61975i1.d0().getRooms();
    }

    public String H0() {
        return this.f61978p;
    }

    public String I0() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f61978p);
        return baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceModel() : "H100";
    }

    @NonNull
    public SubDeviceModel J0() {
        return this.f61966a;
    }

    @NonNull
    public EnumDeviceType K0() {
        BaseALIoTDevice baseALIoTDevice = this.f61981q;
        return baseALIoTDevice != null ? baseALIoTDevice.getEnumDeviceType() : this.f61967b.getDeviceType();
    }

    public String L0() {
        return this.f61976k;
    }

    @NonNull
    public DeviceLoadInfo.LoadType M0() {
        return com.tplink.iot.devices.camerahub.utils.a.g(this.f61966a);
    }

    @NonNull
    public SubGOnboardingEntry N0() {
        return this.f61991z;
    }

    @NonNull
    public String P0() {
        String strO0 = O0();
        return TextUtils.isEmpty(strO0) ? "" : ac0.a.h(strO0);
    }

    public MutableLiveData<p20.a<zy.n<ScanChildDeviceList>>> Q0() {
        return this.f61968b1;
    }

    public void R0(String... strArr) {
        if (this.M1) {
            H1(strArr);
        } else {
            J1(strArr);
        }
    }

    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public void H1(String... strArr) {
        if (this.f61966a.isCamera()) {
            U0();
        } else {
            V0(strArr);
        }
    }

    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public void J1(String... strArr) {
        if (this.f61988x1 == null) {
            this.P.postValue(new p20.a<>(new zy.n(1, null)));
            return;
        }
        SubThingCategoryScanParams subThingCategoryScanParams = new SubThingCategoryScanParams();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(new SubThingCategoryBean(str));
        }
        subThingCategoryScanParams.setScanList(arrayList);
        this.f61988x1.G1(subThingCategoryScanParams).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.j0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62088a.z1((SubThingScanListResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62092a.A1((Throwable) obj);
            }
        }).L0();
    }

    public MutableLiveData<p20.a<zy.n<SubThingScanListResult>>> W0() {
        return this.P;
    }

    public MutableLiveData<p20.a<Boolean>> X0() {
        return this.W;
    }

    @NonNull
    public sx.g Y0() {
        return this.f61967b;
    }

    public MutableLiveData<p20.a<Integer>> Z0() {
        return this.f61979p0;
    }

    public String a1() {
        return this.f61974i;
    }

    public boolean c1() {
        return this.M1;
    }

    public boolean d1() {
        return yc0.c.i(K0());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6 A[PHI: r3
  0x00b6: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String), (r3v6 java.lang.String) binds: [B:40:0x00b4, B:37:0x009c, B:35:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d2() {
        /*
            r7 = this;
            androidx.databinding.ObservableField<java.lang.String> r0 = r7.A
            java.lang.Object r0 = r0.get()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lbc
            sx.g r0 = r7.f61967b
            java.lang.String r0 = r0.g()
            boolean r1 = r7.d1()
            if (r1 == 0) goto Lb7
            com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo r1 = r7.f61971e
            r2 = 0
            if (r1 == 0) goto L24
            java.lang.String r1 = r1.getMac()
            goto L25
        L24:
            r1 = r2
        L25:
            com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo r3 = r7.f61971e
            if (r3 == 0) goto L2e
            java.lang.String r3 = r3.getAlias()
            goto L2f
        L2e:
            r3 = r2
        L2f:
            com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo r4 = r7.f61971e
            if (r4 == 0) goto L37
            java.lang.String r2 = r4.getType()
        L37:
            if (r1 == 0) goto Lb7
            java.lang.String r4 = ":"
            boolean r5 = r1.contains(r4)
            java.lang.String r6 = ""
            if (r5 == 0) goto L48
            java.lang.String r1 = r1.replaceAll(r4, r6)
            goto L54
        L48:
            java.lang.String r4 = "-"
            boolean r5 = r1.contains(r4)
            if (r5 == 0) goto L54
            java.lang.String r1 = r1.replaceAll(r4, r6)
        L54:
            int r4 = r1.length()
            r5 = 4
            if (r4 < r5) goto Lb0
            int r0 = r4 + (-4)
            java.lang.String r0 = r1.substring(r0, r4)
            if (r3 == 0) goto L6a
            boolean r1 = r3.endsWith(r0)
            if (r1 == 0) goto L6a
            goto L7e
        L6a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = "_"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
        L7e:
            com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel r1 = r7.f61966a
            boolean r1 = sx.e.a(r1)
            if (r1 != 0) goto L92
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_DOORBELL
            java.lang.String r1 = r1.getDeviceType()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lb6
        L92:
            java.lang.String r1 = r3.toLowerCase()
            java.lang.String r2 = "doorbell"
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto Lb6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Tapo_Doorbell_"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto Lb7
        Lb0:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto Lb7
        Lb6:
            r0 = r3
        Lb7:
            androidx.databinding.ObservableField<java.lang.String> r1 = r7.A
            r1.set(r0)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel.d2():void");
    }

    public boolean e1() {
        CameraComponent cameraComponent;
        BaseALIoTDevice baseALIoTDeviceS1 = this.f61985v1.s1(this.f61978p);
        if (baseALIoTDeviceS1 != null) {
            if (baseALIoTDeviceS1.isCameraHub()) {
                return (baseALIoTDeviceS1 instanceof ALCameraDevice) && (cameraComponent = ((ALCameraDevice) baseALIoTDeviceS1).getCameraComponent()) != null && cameraComponent.hasComponent(ComponentType.CHILD_INHERIT);
            }
            if (baseALIoTDeviceS1 instanceof ALIoTDevice) {
                return ((ALIoTDevice) baseALIoTDeviceS1).isSupportIoTComponent(EnumIoTComponent.CHILD_INHERIT);
            }
        }
        return false;
    }

    public void e2() {
        this.P.setValue(new p20.a<>(new zy.n(1, null), true));
        this.f61968b1.setValue(new p20.a<>(new zy.n(1, null), true));
        this.Y.setValue(new p20.a<>(Boolean.FALSE, true));
        this.f61970d = null;
        this.f61977o = null;
        this.f61971e = null;
    }

    public void f2() {
        CameraHubChildControlRepository cameraHubChildControlRepository;
        if (this.M1 && (cameraHubChildControlRepository = this.f61990y1) != null) {
            cameraHubChildControlRepository.Y();
            return;
        }
        SubGQuickSetupRepository subGQuickSetupRepository = this.f61988x1;
        if (subGQuickSetupRepository != null) {
            subGQuickSetupRepository.Q1().C();
        }
    }

    public void g2(String... strArr) {
        if (this.M1) {
            h2(strArr);
        } else {
            i2(strArr);
        }
    }

    public void j0() {
        if (this.M1) {
            k0();
        } else {
            l0();
        }
    }

    public void m0() {
        String strO0 = O0();
        if (TextUtils.isEmpty(strO0)) {
            return;
        }
        List<String> listSingletonList = Collections.singletonList(strO0);
        if (this.f61966a == SubDeviceModel.SWITCH_S220) {
            listSingletonList = Arrays.asList(this.f61977o + "00", this.f61977o + "01");
        }
        this.f61975i1.U0(listSingletonList);
    }

    public void m2(boolean z11) {
        if (this.M1) {
            n2(z11);
        } else {
            o2(z11);
        }
    }

    public void n0() {
        p0();
        o0();
    }

    public void n2(boolean z11) {
        String strO0 = O0();
        if (this.f61990y1 == null || TextUtils.isEmpty(strO0)) {
            qb0.a.f("SubGViewModel", "setChildInheritInfoByCameraHub() return");
            this.W.postValue(new p20.a<>(Boolean.FALSE));
        } else if (!this.f61966a.isCamera()) {
            this.f61990y1.W(strO0, z11).y(1L).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.w0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62137a.T1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.h1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62081a.U1((Throwable) obj);
                }
            }).C();
        } else {
            qb0.a.f("SubGViewModel", "setChildInheritInfoByCameraHub() child camera no inherit.");
            this.W.postValue(new p20.a<>(Boolean.FALSE));
        }
    }

    public void o2(boolean z11) {
        String strO0 = O0();
        if (this.f61988x1 != null && !TextUtils.isEmpty(strO0)) {
            this.f61988x1.P1(strO0, z11).y(1L).l(new df0.a() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.a0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f62017a.V1();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.l0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f62096a.W1((Throwable) obj);
                }
            }).C();
        } else {
            qb0.a.f("SubGViewModel", "setChildInheritInfoByIoTHub() return");
            this.W.postValue(new p20.a<>(Boolean.FALSE));
        }
    }

    public void p2(ChildBasicInfo childBasicInfo) {
        this.f61971e = childBasicInfo;
    }

    public void q2(SubThingSetupInfo subThingSetupInfo) {
        this.f61970d = subThingSetupInfo;
    }

    public void r2(String str) {
        this.f61977o = str;
    }

    public void s0() {
        qb0.a.f("SubGViewModel", "findDeviceByTDPAndCloud child deviceId = " + this.f61977o);
        if (TextUtils.isEmpty(this.f61977o)) {
            qb0.a.f("SubGViewModel", "findDeviceByTDPAndCloud empty child deviceId");
            this.Z.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        this.f61982r = ReplaySubject.x1();
        this.f61987x = false;
        this.f61986w = false;
        r0();
        w0();
        this.f61982r.c1(30L, TimeUnit.SECONDS).t0(0).G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.m0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62100a.m1((Integer) obj);
            }
        }).L0();
    }

    public void s2(String str, boolean z11) {
        if (z11) {
            SubDeviceModel subDeviceModelFromValue = SubDeviceModel.fromValue(str);
            if (subDeviceModelFromValue.isCamera()) {
                this.f61966a = subDeviceModelFromValue;
            } else {
                this.f61966a = SubDeviceModel.CAMERA_C420;
            }
        } else {
            this.f61966a = SubDeviceModel.fromValue(str);
        }
        this.f61967b = sx.h.b(this.f61966a);
        this.f61969c = qx.e.d(this.f61966a);
    }

    public void t2(String str) {
        this.f61978p = str;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        boolean z11 = baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub();
        this.M1 = z11;
        if (z11) {
            this.f61990y1 = (CameraHubChildControlRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f61978p, CameraHubChildControlRepository.class);
        } else {
            this.f61988x1 = (SubGQuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(this.f61978p, SubGQuickSetupRepository.class);
        }
    }

    @NonNull
    public qx.d u0() {
        return this.f61969c;
    }

    public String[] v0() {
        SubDeviceModel subDeviceModel = this.f61966a;
        return subDeviceModel == null ? new String[]{"all"} : new String[]{subDeviceModel.getCategory()};
    }

    @SuppressLint({"CheckResult"})
    public void v2(String str) {
        String id2 = this.f61975i1.d0() != null ? this.f61975i1.d0().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud return");
            return;
        }
        String strO0 = O0();
        if (TextUtils.isEmpty(strO0)) {
            return;
        }
        u2(id2, str, Collections.singletonList(strO0));
    }

    public void w2(String str, List<String> list) {
        String id2 = this.f61975i1.d0() != null ? this.f61975i1.d0().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud return");
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            u2(id2, str, list);
        }
    }

    public void x2(String str) {
        this.f61976k = str;
    }

    public void y2(@NonNull SubGOnboardingEntry subGOnboardingEntry) {
        this.f61991z = subGOnboardingEntry;
    }

    public void z0() {
        if (this.M1) {
            A0();
        } else {
            B0();
        }
    }

    public void z2(int i11) {
        this.f61979p0.setValue(new p20.a<>(Integer.valueOf(i11)));
    }
}
