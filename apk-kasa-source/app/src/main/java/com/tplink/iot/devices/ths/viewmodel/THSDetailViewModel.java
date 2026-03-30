package com.tplink.iot.devices.ths.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSLocalHistoryData;
import com.tplinkra.db.android.model.Device;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\b\u0010\b\u001a\u00020\u0002H\u0016R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100(0!8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010=¨\u0006E"}, d2 = {"Lcom/tplink/iot/devices/ths/viewmodel/THSDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "u0", "x0", "L0", "Y0", "a1", "R", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "P", "Landroidx/lifecycle/LiveData;", "T0", "()Landroidx/lifecycle/LiveData;", "thsDeviceLiveData", "", "Q", "V0", "isSupportIoTCloud", "", ExifInterface.LONGITUDE_WEST, "Ljava/lang/String;", "O0", "()Ljava/lang/String;", Device.DEVICE_MODEL, "X", "P0", "deviceRegion", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "Y", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mTHSRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "Z", "Landroidx/lifecycle/MutableLiveData;", "U0", "()Landroidx/lifecycle/MutableLiveData;", "thsHistoryDataLiveData", "Lp20/a;", "p0", "R0", "historyDataEventLiveData", "Lqr/c;", "b1", "Lqr/c;", "S0", "()Lqr/c;", "lowBatteryFeatureHelper", "Lqr/a;", "i1", "Lqr/a;", "Q0", "()Lqr/a;", "firmwareErrorStatusFeatureHelper", "Lio/reactivex/disposables/b;", "p1", "Lio/reactivex/disposables/b;", "setReportGranularityDisposable", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> thsDeviceLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<Boolean> isSupportIoTCloud;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final SensorRepository mTHSRepository;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final MutableLiveData<THSHistoryDataResult> thsHistoryDataLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final qr.c lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final qr.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> historyDataEventLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b setReportGranularityDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        LiveData<IoTSubDevice> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.a
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSDetailViewModel.b1((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.thsDeviceLiveData = map;
        LiveData<Boolean> map2 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSDetailViewModel.W0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…rtIoTCloud ?: false\n    }");
        this.isSupportIoTCloud = map2;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        this.deviceModel = deviceModel == null ? "" : deviceModel;
        ALIoTDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        String deviceRegion = ioTDevice2 != null ? ioTDevice2.getDeviceRegion() : null;
        this.deviceRegion = deviceRegion != null ? deviceRegion : "";
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SensorRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…orRepository::class.java)");
        SensorRepository sensorRepository = (SensorRepository) bVarC;
        this.mTHSRepository = sensorRepository;
        this.thsHistoryDataLiveData = sensorRepository.y5();
        this.historyDataEventLiveData = new MutableLiveData<>();
        this.lowBatteryFeatureHelper = new qr.c(sensorRepository, M());
        this.firmwareErrorStatusFeatureHelper = new qr.a(sensorRepository);
        w0(5L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(THSDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.historyDataEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean W0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isSupportIoTCloud() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice b1(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    public final void L0() {
        ze0.q<THSLocalHistoryData> qVarB = this.mTHSRepository.T4().R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.ths.viewmodel.c
            @Override // df0.a
            public final void run() {
                THSDetailViewModel.M0(this.f41582a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel$getDayHistoryData$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.R0().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                THSDetailViewModel.N0(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final String getDeviceRegion() {
        return this.deviceRegion;
    }

    /* JADX INFO: renamed from: Q0, reason: from getter */
    public final qr.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void R() {
        super.R();
        this.mTHSRepository.getFirmwareLatestInfo().L0();
    }

    public final MutableLiveData<p20.a<Boolean>> R0() {
        return this.historyDataEventLiveData;
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final qr.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    public final LiveData<IoTSubDevice> T0() {
        return this.thsDeviceLiveData;
    }

    public final MutableLiveData<THSHistoryDataResult> U0() {
        return this.thsHistoryDataLiveData;
    }

    public final LiveData<Boolean> V0() {
        return this.isSupportIoTCloud;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return this.mTHSRepository;
    }

    public final void Y0() {
        a1();
        ze0.q<Long> qVarC0 = ze0.q.c0(0L, 50L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel$startSetReportGranularityTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.mTHSRepository.G5().C();
            }
        };
        this.setReportGranularityDisposable = qVarC0.M0(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.e
            @Override // df0.g
            public final void accept(Object obj) {
                THSDetailViewModel.Z0(lVar, obj);
            }
        });
    }

    public final void a1() {
        io.reactivex.disposables.b bVar = this.setReportGranularityDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        this.mTHSRepository.getDeviceRunningInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = this.mTHSRepository.C1();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel$setupSettingRedPointEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                MediatorLiveData mediatorLiveDataV2 = this.this$0.V();
                boolean z11 = false;
                if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
                    z11 = true;
                }
                mediatorLiveDataV2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveDataV.addSource(mutableLiveDataC1, new Observer() { // from class: com.tplink.iot.devices.ths.viewmodel.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDetailViewModel.X0(lVar, obj);
            }
        });
    }
}
