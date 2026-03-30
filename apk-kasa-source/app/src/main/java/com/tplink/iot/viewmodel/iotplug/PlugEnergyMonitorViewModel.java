package com.tplink.iot.viewmodel.iotplug;

import android.app.Application;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.params.EnergyPowerDataParams;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: PlugEnergyMonitorViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0005J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u000eJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0006\u0010\u0018\u001a\u00020\u0005J#\u0010\u001d\u001a\u00020\u000b*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0015J\u0006\u0010!\u001a\u00020\u0005J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"H\u0007J\u0006\u0010'\u001a\u00020\u0005R#\u0010.\u001a\n )*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00107\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00158\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u00103R%\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010E0\u00128\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010Q\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR%\u0010T\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b0\u00128\u0006¢\u0006\f\n\u0004\bR\u0010G\u001a\u0004\bS\u0010IR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020U0\u00158F¢\u0006\u0006\u001a\u0004\bV\u00103¨\u0006^"}, d2 = {"Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapoiotnetwork/bean/plug/params/EnergyPowerDataParams;", "firstYearParams", "secondYearParams", "Lpf0/j;", "N", "energyParams", "C", "powerParams", "J", "", "force", "F", "", "v", "D", "tag", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyPowerDataResult;", ExifInterface.LONGITUDE_EAST, "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/CurrentPowerResult;", "y", "r", "", "", "intervalMinute", "timeInSeconds", "O", "(JILjava/lang/Long;)Z", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/PowerProtectionConfig;", "M", "K", "Lcom/tplink/iot/cloud/bean/thing/params/ThingHistoryDataReportParams;", "params", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/result/ThingHistoryDataReportResult;", "R", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "kotlin.jvm.PlatformType", "a", "Lpf0/f;", "I", "()Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "mPlugRepository", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "Lbg0/d;", "u", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "c", "Z", "isSupportEnergyMonitoringV2", "()Z", "setSupportEnergyMonitoringV2", "(Z)V", "Landroidx/lifecycle/MediatorLiveData;", "d", "Landroidx/lifecycle/MediatorLiveData;", "w", "()Landroidx/lifecycle/MediatorLiveData;", "currencyLiveData", "e", "Landroidx/lifecycle/LiveData;", "P", "isUserRoleLiveData", "Lp20/a;", "f", "Landroidx/lifecycle/MutableLiveData;", "H", "()Landroidx/lifecycle/MutableLiveData;", "finishClearDataEventLiveData", "g", "Ljava/lang/String;", "z", "()Ljava/lang/String;", "setDeviceRegion", "(Ljava/lang/String;)V", "deviceRegion", "i", "B", "energyChartScrollEnabledLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "L", "powerUsageLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PlugEnergyMonitorViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f58825k = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(PlugEnergyMonitorViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPlugRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportEnergyMonitoringV2;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<String> currencyLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isUserRoleLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> finishClearDataEventLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> energyChartScrollEnabledLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlugEnergyMonitorViewModel(Application application, final ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mPlugRepository = kotlin.b.b(new yf0.a<PlugRepository>() { // from class: com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel$mPlugRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PlugRepository invoke() {
                return (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, PlugRepository.class);
            }
        });
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        this.currencyLiveData = new MediatorLiveData<>();
        LiveData<Boolean> map = Transformations.map(u(), new Function() { // from class: com.tplink.iot.viewmodel.iotplug.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PlugEnergyMonitorViewModel.Q((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…sUserRoleTypeDevice\n    }");
        this.isUserRoleLiveData = map;
        this.finishClearDataEventLiveData = new MutableLiveData<>(null);
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.deviceRegion = ioTDevice != null ? ioTDevice.getDeviceRegion() : null;
        this.energyChartScrollEnabledLiveData = new MutableLiveData<>(Boolean.TRUE);
        if (iotDeviceContext.getIoTDevice() != null && iotDeviceContext.getIoTDevice().getLocalIoTDevice() != null) {
            LocalIoTBaseDevice localIoTDevice = iotDeviceContext.getIoTDevice().getLocalIoTDevice();
            kotlin.jvm.internal.j.e(localIoTDevice);
            this.isSupportEnergyMonitoringV2 = localIoTDevice.getComponentVersion(EnumIoTComponent.ENERGY_MONITORING) >= 2;
        }
    }

    private final void C(EnergyPowerDataParams energyPowerDataParams) {
        I().A2(true, energyPowerDataParams).C();
    }

    public static /* synthetic */ void G(PlugEnergyMonitorViewModel plugEnergyMonitorViewModel, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        plugEnergyMonitorViewModel.F(z11);
    }

    private final PlugRepository I() {
        return (PlugRepository) this.mPlugRepository.getValue();
    }

    private final void J(EnergyPowerDataParams energyPowerDataParams) {
        I().A2(false, energyPowerDataParams).C();
    }

    private final void N(EnergyPowerDataParams energyPowerDataParams, EnergyPowerDataParams energyPowerDataParams2) {
        I().L2(energyPowerDataParams, energyPowerDataParams2).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return Boolean.valueOf(baseALIoTDevice.isUserRoleTypeDevice());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(PlugEnergyMonitorViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finishClearDataEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A() {
        I().y2().L0();
    }

    public final MutableLiveData<Boolean> B() {
        return this.energyChartScrollEnabledLiveData;
    }

    public final void D() {
        long j11 = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j11;
        Calendar calendar = Calendar.getInstance(z.d(this.deviceRegion));
        long j12 = jCurrentTimeMillis * j11;
        calendar.setTimeInMillis(j12);
        calendar.set(13, 0);
        calendar.set(12, ((calendar.get(12) / 5) * 5) + 5);
        long timeInMillis = calendar.getTimeInMillis() / j11;
        long j13 = timeInMillis - 86400;
        EnergyPowerDataResult value = E("day_power").getValue();
        O(timeInMillis, 5, value != null ? Long.valueOf(value.getEndTimestamp()) : null);
        J(new EnergyPowerDataParams(j13, timeInMillis, 5));
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis2 = (calendar.getTimeInMillis() / j11) + ((long) 3600);
        long j14 = timeInMillis2 - 604800;
        EnergyPowerDataResult value2 = E("week_power").getValue();
        O(timeInMillis2, 60, value2 != null ? Long.valueOf(value2.getEndTimestamp()) : null);
        J(new EnergyPowerDataParams(j14, timeInMillis2, 60));
        calendar.setTimeInMillis(j12);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        calendar.add(5, 1);
        long timeInMillis3 = calendar.getTimeInMillis() / j11;
        calendar.add(5, -7);
        C(new EnergyPowerDataParams(calendar.getTimeInMillis() / j11, timeInMillis3, 60));
        calendar.setTimeInMillis(j12);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        calendar.set(5, 1);
        calendar.add(2, -2);
        C(new EnergyPowerDataParams(calendar.getTimeInMillis() / j11, timeInMillis3, 1440));
        calendar.setTimeInMillis(j12);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        calendar.set(5, 1);
        calendar.set(2, 0);
        long timeInMillis4 = calendar.getTimeInMillis() / j11;
        calendar.add(1, 1);
        long timeInMillis5 = calendar.getTimeInMillis() / j11;
        calendar.add(1, -2);
        N(new EnergyPowerDataParams(calendar.getTimeInMillis() / j11, timeInMillis4, 43200), new EnergyPowerDataParams(timeInMillis4, timeInMillis5, 43200));
    }

    public final MutableLiveData<EnergyPowerDataResult> E(String tag) {
        kotlin.jvm.internal.j.h(tag, "tag");
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataB2 = I().B2(tag);
        kotlin.jvm.internal.j.g(mutableLiveDataB2, "mPlugRepository.getEnergyPowerDataLiveData(tag)");
        return mutableLiveDataB2;
    }

    public final void F(boolean z11) {
        if (L().getValue() == null || z11) {
            I().E2(this.isSupportEnergyMonitoringV2).L0();
        }
    }

    public final MutableLiveData<p20.a<Boolean>> H() {
        return this.finishClearDataEventLiveData;
    }

    public final void K() {
        I().I2().L0();
    }

    public final LiveData<EnergyUsageResult> L() {
        LiveData<EnergyUsageResult> liveDataF2 = I().F2();
        kotlin.jvm.internal.j.g(liveDataF2, "mPlugRepository.energyUsageLiveData");
        return liveDataF2;
    }

    public final LiveData<PowerProtectionConfig> M() {
        MutableLiveData<PowerProtectionConfig> mutableLiveDataJ2 = I().J2();
        kotlin.jvm.internal.j.g(mutableLiveDataJ2, "mPlugRepository.powerProtectionConfigLiveData");
        return mutableLiveDataJ2;
    }

    public final boolean O(long j11, int i11, Long l11) {
        long j12 = ((long) i11) * 60;
        return l11 == null || (j11 / j12) * j12 != (l11.longValue() / j12) * j12;
    }

    public final LiveData<Boolean> P() {
        return this.isUserRoleLiveData;
    }

    @Nullable
    public final ze0.q<ThingHistoryDataReportResult> R(ThingHistoryDataReportParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<ThingHistoryDataReportResult> qVarP2 = I().p2(params);
        kotlin.jvm.internal.j.g(qVarP2, "mPlugRepository.exportHistoryDataReport(params)");
        return qVarP2;
    }

    public final void r() {
        ze0.a aVarL = I().k2().l(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.k
            @Override // df0.a
            public final void run() {
                PlugEnergyMonitorViewModel.s(this.f58880a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel$clearAllData$2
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
                this.this$0.H().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.l
            @Override // df0.g
            public final void accept(Object obj) {
                PlugEnergyMonitorViewModel.t(lVar, obj);
            }
        }).C();
    }

    public final LiveData<BaseALIoTDevice> u() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f58825k[0]);
    }

    public final String v() {
        String strU2 = I().u2();
        kotlin.jvm.internal.j.g(strU2, "mPlugRepository.currency");
        return strU2;
    }

    public final MediatorLiveData<String> w() {
        return this.currencyLiveData;
    }

    public final LiveData<CurrentPowerResult> y() {
        LiveData<CurrentPowerResult> liveDataW2 = I().w2();
        kotlin.jvm.internal.j.g(liveDataW2, "mPlugRepository.currentPowerLiveData");
        return liveDataW2;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getDeviceRegion() {
        return this.deviceRegion;
    }
}
