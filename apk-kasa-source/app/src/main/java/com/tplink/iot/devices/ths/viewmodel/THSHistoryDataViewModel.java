package com.tplink.iot.devices.ths.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSLocalHistoryData;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import uo.x;

/* JADX INFO: compiled from: THSHistoryDataViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00158\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u001aR#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020)0!8\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\"0!8\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u00103\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b2\u0010\u0013¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "B", "Lcom/tplink/iot/cloud/bean/thing/params/ThingHistoryDataReportParams;", "params", "", "dataType", "v", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "getMTHSRepository", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mTHSRepository", "b", "Ljava/lang/String;", "K", "()Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "Lbg0/d;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "d", "Landroidx/lifecycle/LiveData;", "L", "thsDeviceLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "e", "Landroidx/lifecycle/MutableLiveData;", "J", "()Landroidx/lifecycle/MutableLiveData;", "historyDataEventLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "f", "M", "thsHistoryDataLiveData", "", "g", "I", "exportHistoryDataEventLiveData", "i", "H", "deviceRegion", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class THSHistoryDataViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41559k = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(THSHistoryDataViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SensorRepository mTHSRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<IoTSubDevice> thsDeviceLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> historyDataEventLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<THSHistoryDataResult> thsHistoryDataLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> exportHistoryDataEventLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String deviceRegion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSHistoryDataViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SensorRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…orRepository::class.java)");
        SensorRepository sensorRepository = (SensorRepository) bVarC;
        this.mTHSRepository = sensorRepository;
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "iotDeviceContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        LiveData<IoTSubDevice> map = Transformations.map(A(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSHistoryDataViewModel.N((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.thsDeviceLiveData = map;
        this.historyDataEventLiveData = new MutableLiveData<>(new p20.a(Boolean.TRUE));
        this.thsHistoryDataLiveData = sensorRepository.y5();
        this.exportHistoryDataEventLiveData = new MutableLiveData<>();
        String deviceRegion = iotDeviceContext.getIoTDevice().getDeviceRegion();
        kotlin.jvm.internal.j.g(deviceRegion, "iotDeviceContext.ioTDevice.deviceRegion");
        this.deviceRegion = deviceRegion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(THSHistoryDataViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.historyDataEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(THSHistoryDataViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.historyDataEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice N(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    public static /* synthetic */ void w(THSHistoryDataViewModel tHSHistoryDataViewModel, ThingHistoryDataReportParams thingHistoryDataReportParams, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exportHistoryDataReport");
        }
        if ((i11 & 2) != 0) {
            str = "temp-hmdt";
        }
        tHSHistoryDataViewModel.v(thingHistoryDataReportParams, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<BaseALIoTDevice> A() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f41559k[0]);
    }

    public final void B() {
        ze0.q<THSHistoryDataResult> qVarB = this.mTHSRepository.d5().R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.ths.viewmodel.j
            @Override // df0.a
            public final void run() {
                THSHistoryDataViewModel.C(this.f41588a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel$getAllHistoryData$2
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
                this.this$0.J().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.k
            @Override // df0.g
            public final void accept(Object obj) {
                THSHistoryDataViewModel.D(lVar, obj);
            }
        }).L0();
    }

    public final void E() {
        ze0.q<THSLocalHistoryData> qVarB = this.mTHSRepository.T4().R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.ths.viewmodel.l
            @Override // df0.a
            public final void run() {
                THSHistoryDataViewModel.F(this.f41590a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel$getDayHistoryData$2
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
                this.this$0.J().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.m
            @Override // df0.g
            public final void accept(Object obj) {
                THSHistoryDataViewModel.G(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getDeviceRegion() {
        return this.deviceRegion;
    }

    public final MutableLiveData<p20.a<Integer>> I() {
        return this.exportHistoryDataEventLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> J() {
        return this.historyDataEventLiveData;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final LiveData<IoTSubDevice> L() {
        return this.thsDeviceLiveData;
    }

    public final MutableLiveData<THSHistoryDataResult> M() {
        return this.thsHistoryDataLiveData;
    }

    public final void v(final ThingHistoryDataReportParams params, String dataType) {
        kotlin.jvm.internal.j.h(params, "params");
        kotlin.jvm.internal.j.h(dataType, "dataType");
        ze0.q<ThingHistoryDataReportResult> qVarO0 = this.mTHSRepository.I4(params, dataType).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<ThingHistoryDataReportResult, pf0.j> lVar = new yf0.l<ThingHistoryDataReportResult, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel$exportHistoryDataReport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingHistoryDataReportResult thingHistoryDataReportResult) {
                invoke2(thingHistoryDataReportResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingHistoryDataReportResult thingHistoryDataReportResult) {
                if (thingHistoryDataReportResult.getCode() == 0) {
                    x.f(this.this$0.getMDeviceIdMD5(), Integer.valueOf(params.getInterval().intValue() / 60));
                    x.g(this.this$0.getMDeviceIdMD5(), params.getStartTimestamp(), params.getEndTimestamp());
                    x.j(this.this$0.getMDeviceIdMD5());
                }
                this.this$0.I().postValue(new p20.a<>(Integer.valueOf(thingHistoryDataReportResult.getCode())));
            }
        };
        ze0.q<ThingHistoryDataReportResult> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                THSHistoryDataViewModel.y(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel$exportHistoryDataReport$2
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
                this.this$0.I().postValue(new p20.a<>(-1));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.ths.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                THSHistoryDataViewModel.z(lVar2, obj);
            }
        }).L0();
    }
}
