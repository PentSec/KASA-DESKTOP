package com.tplink.iot.viewmodel.iothub;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceIdList;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceId;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.DeviceIdBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.DeviceIdListParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HubChildDeviceViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPIoTClientManager f58725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HomeRepository f58726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f58727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SingleLiveEvent<Integer> f58728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MediatorLiveData<List<SubThingCategoryBean>> f58729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<p20.a<Integer>> f58730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TPBaseDeviceContext f58731g;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            }
        }
    }

    public HubChildDeviceViewModel(@NonNull Application application, TPBaseDeviceContext tPBaseDeviceContext) {
        super(application);
        this.f58728d = new SingleLiveEvent<>();
        MediatorLiveData<List<SubThingCategoryBean>> mediatorLiveData = new MediatorLiveData<>();
        this.f58729e = mediatorLiveData;
        this.f58730f = new MutableLiveData<>();
        this.f58731g = tPBaseDeviceContext;
        this.f58727c = tPBaseDeviceContext.getDeviceIdMD5();
        p7.b bVarC = s7.b.c(tPBaseDeviceContext.getAccountContext());
        this.f58725a = (TPIoTClientManager) bVarC.a(TPIoTClientManager.class);
        this.f58726b = (HomeRepository) bVarC.a(HomeRepository.class);
        if (J()) {
            LiveData<List<SubThingCategoryBean>> liveDataS = z().S();
            Objects.requireNonNull(mediatorLiveData);
            mediatorLiveData.addSource(liveDataS, new c(mediatorLiveData));
        } else {
            LiveData<List<SubThingCategoryBean>> liveDataN2 = F().n2();
            Objects.requireNonNull(mediatorLiveData);
            mediatorLiveData.addSource(liveDataN2, new c(mediatorLiveData));
        }
    }

    private CameraHubSettingRepository A() {
        return (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f58727c, CameraHubSettingRepository.class);
    }

    private HubRepository F() {
        return (HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(this.f58727c, HubRepository.class);
    }

    private boolean K() {
        return this.f58731g.getIoTDevice() != null && this.f58731g.getIoTDevice().isHub();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean M(DeviceLoadInfo deviceLoadInfo, List list, DeviceLoadInfo.LoadType loadType, DeviceLoadInfo deviceLoadInfo2) throws Exception {
        return Boolean.valueOf(com.tplink.iot.devices.camerahub.utils.a.a(this.f58731g.getIoTDevice(), deviceLoadInfo, com.tplink.iot.Utils.o.c(list), loadType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean N(List list, LoadInfoBean loadInfoBean) throws Exception {
        return Boolean.valueOf(v.b(this.f58731g.getIoTDevice(), loadInfoBean, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List O(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                if (baseALIoTDevice.isSubDevice() && TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), this.f58727c)) {
                    LocalDeviceBean localDeviceBean = new LocalDeviceBean(baseALIoTDevice);
                    localDeviceBean.z(false);
                    arrayList.add(localDeviceBean);
                }
            }
        }
        com.tplink.iot.viewmodel.home.j.h(arrayList);
        return new ArrayList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(ThingSupportCategory thingSupportCategory) throws Exception {
        this.f58730f.postValue(new p20.a<>(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f58730f.postValue(new p20.a<>(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(List list, io.reactivex.disposables.b bVar) throws Exception {
        this.f58728d.postValue(0);
        this.f58726b.p(list);
        U(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        this.f58728d.postValue(1);
    }

    private void U(List<BaseALIoTDevice> list) {
        if (J()) {
            ArrayList arrayList = new ArrayList();
            Iterator<BaseALIoTDevice> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new DeviceId(it.next().getDeviceId()));
            }
            z().T(new ChildDeviceIdList(arrayList)).L0();
            return;
        }
        if (K()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BaseALIoTDevice> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new DeviceIdBean(it2.next().getDeviceId()));
            }
            F().Y2(new DeviceIdListParams(arrayList2)).C();
        }
    }

    private CameraHubChildControlRepository z() {
        return (CameraHubChildControlRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f58727c, CameraHubChildControlRepository.class);
    }

    public LiveData<p20.a<BaseALIoTDevice>> B() {
        return this.f58725a.l1();
    }

    @Nullable
    public String C() {
        if (this.f58731g.getIoTDevice() != null) {
            return this.f58731g.getIoTDevice().getDeviceModel();
        }
        return null;
    }

    @Nullable
    public String D() {
        if (this.f58731g.getIoTDevice() != null) {
            return this.f58731g.getIoTDevice().getDeviceType();
        }
        return null;
    }

    public LiveData<p20.a<Integer>> E() {
        return this.f58730f;
    }

    public SingleLiveEvent<Integer> G() {
        return this.f58728d;
    }

    public void H(boolean z11) {
        if (!z11) {
            List<SubThingCategoryBean> value = J() ? z().S().getValue() : F().n2().getValue();
            if (value != null && !value.isEmpty()) {
                return;
            }
        }
        if (this.f58731g.getIoTDevice() == null || !this.f58731g.getIoTDevice().isUserRoleTypeDevice()) {
            (J() ? z().Q().z0(1L) : K() ? F().m2().z0(1L) : ze0.q.L(new Throwable("Neither Camera Hub nor IoT Hub. No request send."))).G(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f58747a.P((ThingSupportCategory) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f58748a.Q((Throwable) obj);
                }
            }).L0();
        } else {
            this.f58730f.postValue(new p20.a<>(0));
        }
    }

    public LiveData<List<SubThingCategoryBean>> I() {
        return this.f58729e;
    }

    public boolean J() {
        return this.f58731g.getIoTDevice() != null && this.f58731g.getIoTDevice().isCameraHub();
    }

    public boolean L() {
        return this.f58731g.getIoTDevice() != null && this.f58731g.getIoTDevice().isUserRoleTypeDevice();
    }

    public void T(final List<BaseALIoTDevice> list) {
        ze0.q.h0(Boolean.TRUE).H(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58757a.R(list, (io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.j
            @Override // df0.a
            public final void run() throws Exception {
                this.f58759a.S();
            }
        }).R0(jf0.a.c()).L0();
    }

    public void V(@NonNull BaseALIoTDevice baseALIoTDevice, boolean z11) {
        this.f58726b.A(baseALIoTDevice.getDeviceIdMD5(), z11).u(bf0.a.a()).m(new a()).C();
    }

    public ze0.q<Boolean> v(boolean z11, final DeviceLoadInfo.LoadType loadType) {
        final List<BaseALIoTDevice> value = this.f58725a.Q0().getValue();
        if (J()) {
            CameraHubSettingRepository cameraHubSettingRepositoryA = A();
            final DeviceLoadInfo value2 = cameraHubSettingRepositoryA.r0().getValue();
            return (value2 == null || !z11) ? cameraHubSettingRepositoryA.p0().i0(new df0.l() { // from class: com.tplink.iot.viewmodel.iothub.g
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f58751a.M(value2, value, loadType, (DeviceLoadInfo) obj);
                }
            }) : ze0.q.h0(Boolean.valueOf(com.tplink.iot.devices.camerahub.utils.a.a(this.f58731g.getIoTDevice(), value2, com.tplink.iot.Utils.o.c(value), loadType)));
        }
        if (!K()) {
            return ze0.q.h0(Boolean.TRUE);
        }
        LoadInfoBean value3 = F().j2().getValue();
        return (value3 == null || !z11) ? F().h2().i0(new df0.l() { // from class: com.tplink.iot.viewmodel.iothub.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58755a.N(value, (LoadInfoBean) obj);
            }
        }) : ze0.q.h0(Boolean.valueOf(v.b(this.f58731g.getIoTDevice(), value3, value)));
    }

    public ze0.q<Boolean> w() {
        return J() ? ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f58731g.getDeviceIdMD5(), FirmwareRepository.class)).T().i0(new e()).t0(Boolean.FALSE) : K() ? F().getFirmwareLatestInfo().i0(new df0.l() { // from class: com.tplink.iot.viewmodel.iothub.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return Boolean.valueOf(((ThingFirmware) obj).isNeedToUpgrade());
            }
        }).t0(Boolean.FALSE) : ze0.q.h0(Boolean.FALSE);
    }

    public MutableLiveData<List<nt.g>> y() {
        return (MutableLiveData) Transformations.map(this.f58725a.Q0(), new Function() { // from class: com.tplink.iot.viewmodel.iothub.d
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f58750a.O((List) obj);
            }
        });
    }
}
