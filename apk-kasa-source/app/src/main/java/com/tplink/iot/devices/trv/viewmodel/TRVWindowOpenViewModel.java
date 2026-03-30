package com.tplink.iot.devices.trv.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: TRVWindowOpenViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tJ\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0002R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010+R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0(8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010+R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040(8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u0010+R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b9\u0010+R$\u0010A\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010E\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@¨\u0006L"}, d2 = {"Lcom/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "O", "P", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "H", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "G", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "F", "Lze0/a;", "M", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "info", ExifInterface.GPS_DIRECTION_TRUE, "useCache", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;", "loadType", "Lze0/q;", "y", "B", ExifInterface.LATITUDE_SOUTH, "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "a", "Lbg0/d;", "K", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "b", "J", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/lifecycle/LiveData;", "d", ExifInterface.LONGITUDE_EAST, "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "e", "Landroidx/lifecycle/LiveData;", "N", "windowOpenDetectionInfoLiveData", "f", "Landroidx/lifecycle/MediatorLiveData;", "allDeviceListLiveData", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "g", "L", "trvDeviceLiveData", "i", "Q", "isSleepModeEnable", "k", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getMBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "o", "I", "setMParentDevice", "mParentDevice", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVWindowOpenViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41810p = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVWindowOpenViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVWindowOpenViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVWindowOpenViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTPIoTClientManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<WindowOpenDetectionBean> windowOpenDetectionInfoLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> allDeviceListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<IoTSubDevice> trvDeviceLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSleepModeEnable;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mParentDevice;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TPIoTClientManager getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, TRVRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TRVRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TRVWindowOpenViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTRVRepository = new b(iotDeviceContext);
        this.mTPIoTClientManager = new a(iotDeviceContext);
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        deviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mDeviceIdMD5 = deviceIdMD5;
        this.alIoTDeviceLiveData = DelegateUtilsKt.b(J(), deviceIdMD5);
        this.windowOpenDetectionInfoLiveData = K().H8();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.allDeviceListLiveData = mediatorLiveData;
        LiveData<IoTSubDevice> map = Transformations.map(E(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.q0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVWindowOpenViewModel.U((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.trvDeviceLiveData = map;
        LiveData<Boolean> map2 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.r0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVWindowOpenViewModel.R((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(trvDeviceLiveData) {….SHUTDOWN) ?: false\n    }");
        this.isSleepModeEnable = map2;
        this.mBaseALIoTDevice = iotDeviceContext.getIoTDevice();
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = J().Q0();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                TRVWindowOpenViewModel.this.allDeviceListLiveData.postValue(list);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVWindowOpenViewModel.v(lVar, obj);
            }
        });
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice == null || !baseALIoTDevice.isSubDevice()) {
            return;
        }
        this.mParentDevice = J().s1(baseALIoTDevice.getParentDeviceIDMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final CameraHubSettingRepository G() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        String deviceIdMD5 = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraHubSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarE, "createCamera(\n          …ory::class.java\n        )");
        return (CameraHubSettingRepository) bVarE;
    }

    private final HubRepository H() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        String deviceIdMD5 = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class);
        kotlin.jvm.internal.j.g(bVarH, "createThing(\n           …ory::class.java\n        )");
        return (HubRepository) bVarH;
    }

    private final TPIoTClientManager J() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f41810p[1]);
    }

    private final TRVRepository K() {
        return (TRVRepository) this.mTRVRepository.getValue(this, f41810p[0]);
    }

    private final boolean O() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        return baseALIoTDevice != null && baseALIoTDevice.isCameraHub();
    }

    private final boolean P() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        return baseALIoTDevice != null && baseALIoTDevice.isHub();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean R(IoTSubDevice ioTSubDevice) {
        List<EnumTRVState> trvStates;
        return Boolean.valueOf((ioTSubDevice == null || (trvStates = ioTSubDevice.getTrvStates()) == null) ? false : trvStates.contains(EnumTRVState.SHUTDOWN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice U(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    public final ze0.q<Boolean> B() {
        if (O()) {
            BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
            String deviceIdMD5 = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null;
            if (deviceIdMD5 == null) {
                deviceIdMD5 = "";
            }
            ze0.q<LatestFirmwareInfo> qVarT = ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, FirmwareRepository.class)).T();
            final TRVWindowOpenViewModel$checkNeedToUpgradeHub$1 tRVWindowOpenViewModel$checkNeedToUpgradeHub$1 = new yf0.l<LatestFirmwareInfo, Boolean>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel$checkNeedToUpgradeHub$1
                @Override // yf0.l
                public final Boolean invoke(LatestFirmwareInfo obj) {
                    kotlin.jvm.internal.j.h(obj, "obj");
                    return Boolean.valueOf(obj.needToUpgrade());
                }
            };
            ze0.q<Boolean> qVarT0 = qVarT.i0(new df0.l() { // from class: com.tplink.iot.devices.trv.viewmodel.v0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return TRVWindowOpenViewModel.C(tRVWindowOpenViewModel$checkNeedToUpgradeHub$1, obj);
                }
            }).t0(Boolean.FALSE);
            kotlin.jvm.internal.j.g(qVarT0, "{\n            val firmwa…turnItem(false)\n        }");
            return qVarT0;
        }
        if (!P()) {
            ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.FALSE);
            kotlin.jvm.internal.j.g(qVarH0, "{\n            Observable.just(false)\n        }");
            return qVarH0;
        }
        ze0.q<ThingFirmware> firmwareLatestInfo = H().getFirmwareLatestInfo();
        final TRVWindowOpenViewModel$checkNeedToUpgradeHub$2 tRVWindowOpenViewModel$checkNeedToUpgradeHub$2 = new yf0.l<ThingFirmware, Boolean>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel$checkNeedToUpgradeHub$2
            @Override // yf0.l
            public final Boolean invoke(ThingFirmware obj) {
                kotlin.jvm.internal.j.h(obj, "obj");
                return Boolean.valueOf(obj.isNeedToUpgrade());
            }
        };
        ze0.q<Boolean> qVarT02 = firmwareLatestInfo.i0(new df0.l() { // from class: com.tplink.iot.devices.trv.viewmodel.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVWindowOpenViewModel.D(tRVWindowOpenViewModel$checkNeedToUpgradeHub$2, obj);
            }
        }).t0(Boolean.FALSE);
        kotlin.jvm.internal.j.g(qVarT02, "{\n            getHubRepo…turnItem(false)\n        }");
        return qVarT02;
    }

    public final LiveData<BaseALIoTDevice> E() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f41810p[2]);
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> F() {
        return this.allDeviceListLiveData;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final BaseALIoTDevice getMParentDevice() {
        return this.mParentDevice;
    }

    public final LiveData<IoTSubDevice> L() {
        return this.trvDeviceLiveData;
    }

    public final ze0.a M() {
        return K().E8();
    }

    public final LiveData<WindowOpenDetectionBean> N() {
        return this.windowOpenDetectionInfoLiveData;
    }

    public final LiveData<Boolean> Q() {
        return this.isSleepModeEnable;
    }

    public final boolean S() {
        return so.a.a(this.mDeviceIdMD5, EnumIoTComponent.WINDOW_OPEN_DETECT) >= 4;
    }

    public final ze0.a T(WindowOpenDetectionBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        return K().qa(info);
    }

    public final ze0.q<Boolean> y(boolean useCache, final DeviceLoadInfo.LoadType loadType) {
        kotlin.jvm.internal.j.h(loadType, "loadType");
        final List<BaseALIoTDevice> value = J().Q0().getValue();
        if (O()) {
            CameraHubSettingRepository cameraHubSettingRepositoryG = G();
            final DeviceLoadInfo value2 = cameraHubSettingRepositoryG.r0().getValue();
            if (value2 != null && useCache) {
                ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.valueOf(com.tplink.iot.devices.camerahub.utils.a.a(this.mParentDevice, value2, com.tplink.iot.Utils.o.c(value), loadType)));
                kotlin.jvm.internal.j.g(qVarH0, "just(reached)");
                return qVarH0;
            }
            ze0.q<DeviceLoadInfo> qVarP0 = cameraHubSettingRepositoryG.p0();
            final yf0.l<DeviceLoadInfo, Boolean> lVar = new yf0.l<DeviceLoadInfo, Boolean>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel$checkIfReachedHubMaxSubDeviceCount$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final Boolean invoke(DeviceLoadInfo deviceLoadInfo) {
                    kotlin.jvm.internal.j.h(deviceLoadInfo, "deviceLoadInfo");
                    return Boolean.valueOf(com.tplink.iot.devices.camerahub.utils.a.a(this.this$0.getMParentDevice(), value2, com.tplink.iot.Utils.o.c(value), loadType));
                }
            };
            ze0.q qVarI0 = qVarP0.i0(new df0.l() { // from class: com.tplink.iot.devices.trv.viewmodel.t0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return TRVWindowOpenViewModel.z(lVar, obj);
                }
            });
            kotlin.jvm.internal.j.g(qVarI0, "fun checkIfReachedHubMax…servable.just(true)\n    }");
            return qVarI0;
        }
        if (!P()) {
            ze0.q<Boolean> qVarH02 = ze0.q.h0(Boolean.TRUE);
            kotlin.jvm.internal.j.g(qVarH02, "just(true)");
            return qVarH02;
        }
        LoadInfoBean value3 = H().j2().getValue();
        if (value3 != null && useCache) {
            ze0.q<Boolean> qVarH03 = ze0.q.h0(Boolean.valueOf(com.tplink.iot.Utils.iot.v.b(this.mParentDevice, value3, value)));
            kotlin.jvm.internal.j.g(qVarH03, "just(reached)");
            return qVarH03;
        }
        ze0.q<LoadInfoBean> qVarH2 = H().h2();
        final yf0.l<LoadInfoBean, Boolean> lVar2 = new yf0.l<LoadInfoBean, Boolean>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel$checkIfReachedHubMaxSubDeviceCount$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(LoadInfoBean loadInfoBean) {
                kotlin.jvm.internal.j.h(loadInfoBean, "loadInfoBean");
                return Boolean.valueOf(com.tplink.iot.Utils.iot.v.b(this.this$0.getMParentDevice(), loadInfoBean, value));
            }
        };
        ze0.q qVarI02 = qVarH2.i0(new df0.l() { // from class: com.tplink.iot.devices.trv.viewmodel.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVWindowOpenViewModel.A(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI02, "fun checkIfReachedHubMax…servable.just(true)\n    }");
        return qVarI02;
    }
}
