package com.tplink.iot.devices.trv.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelKt;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.TRVNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.TRVTemperatureRecordsResult;
import com.tplink.libtpnetwork.IoTNetwork.util.DeviceControlFailCounter;
import com.tplinkra.iot.device.AbstractDevice;
import es.ScheduleRule;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: TRVDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010y\u001a\u00020x\u0012\u0006\u0010{\u001a\u00020z¢\u0006\u0004\b|\u0010}J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u0016\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0!8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0!8\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010&R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000!8\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u0010&R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040!8\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b6\u0010&R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080!8\u0006¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010&R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170!8\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b<\u0010&R\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0006¢\u0006\f\n\u0004\bA\u0010$\u001a\u0004\bB\u0010&R\u0017\u0010I\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010S\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bP\u00105\u001a\u0004\bQ\u0010RR\u0017\u0010U\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bT\u00105\u001a\u0004\bU\u0010RR\u0017\u0010X\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bV\u00105\u001a\u0004\bW\u0010RR\u0017\u0010[\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bY\u00105\u001a\u0004\bZ\u0010RR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010$R\u0017\u0010d\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR#\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0f0!8\u0006¢\u0006\f\n\u0004\bk\u0010$\u001a\u0004\bl\u0010&R\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00130n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00130!8\u0006¢\u0006\f\n\u0004\br\u0010$\u001a\u0004\bs\u0010&R\u0014\u0010w\u001a\u00020u8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010v¨\u0006~"}, d2 = {"Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "Y0", "T0", "t1", "Lze0/a;", "b1", "x0", "i1", "Q0", "f1", "d1", "U0", "", "temp", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "n1", "", "on", "m1", "u0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "mTempCorrectionInfo", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a1", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "P", "Lbg0/d;", "X0", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "Q", "Landroidx/lifecycle/LiveData;", "h1", "()Landroidx/lifecycle/LiveData;", "trvDeviceLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ChildProtectionBean;", ExifInterface.LONGITUDE_WEST, "R0", "childProtectionInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVTemperatureRecordsResult;", "X", "g1", "temperatureRecordsLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "Y", "V0", "frostProtectionLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "Z", "getWindowOpenDetectionInfoLiveData", "windowOpenDetectionInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "p0", "c1", "smartControlScheduleInfoLiveData", "e1", "temperatureCorrectionLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "mControlFailCounter", "p1", "S0", "controlFailCountLiveData", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "v1", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "Z0", "()Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "nextEventFeatureHelper", "Lsr/b;", "x1", "Lsr/b;", "W0", "()Lsr/b;", "lowBatteryFeatureHelper", "y1", "j1", "()Z", "isSupportChildProtection", "M1", "isSupportFrostProtection", "V1", "k1", "isSupportTempCorrection", "b2", "l1", "isSupportWindowOpenDetection", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "i2", "scheduleRulesLiveData", "", "p2", "Ljava/lang/String;", AbstractDevice.getDeviceRegion, "()Ljava/lang/String;", "deviceRegion", "Landroidx/lifecycle/MediatorLiveData;", "", "Les/j;", "v2", "Landroidx/lifecycle/MediatorLiveData;", "_scheduleRuleListLivaData", "x2", "getScheduleRuleListLivaData", "scheduleRuleListLivaData", "Landroidx/lifecycle/MutableLiveData;", "y2", "Landroidx/lifecycle/MutableLiveData;", "_hasNextDifferentSchedule", "V2", "getShowSmartControlScheduleInfo", "showSmartControlScheduleInfo", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41750p3 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVDetailViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0))};

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final boolean isSupportFrostProtection;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> trvDeviceLiveData;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final boolean isSupportTempCorrection;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final LiveData<Boolean> showSmartControlScheduleInfo;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<ChildProtectionBean> childProtectionInfoLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<TRVTemperatureRecordsResult> temperatureRecordsLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<FrostProtectionBean> frostProtectionLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<WindowOpenDetectionBean> windowOpenDetectionInfoLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TemperatureCorrectionBean> temperatureCorrectionLiveData;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportWindowOpenDetection;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final DeviceControlFailCounter mControlFailCounter;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleRules> scheduleRulesLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleInfo> smartControlScheduleInfoLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> controlFailCountLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final NextEventFeature.b nextEventFeatureHelper;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<ScheduleRule>> _scheduleRuleListLivaData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final sr.b lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ScheduleRule>> scheduleRuleListLivaData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportChildProtection;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _hasNextDifferentSchedule;

    /* JADX INFO: compiled from: TRVDetailViewModel.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel$a", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f41764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TRVDetailViewModel f41765b;

        a(ThingContext thingContext, TRVDetailViewModel tRVDetailViewModel) {
            this.f41764a = thingContext;
            this.f41765b = tRVDetailViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NextEvent f(NextEvent nextEvent) {
            return new TRVNextEvent(nextEvent);
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            this.f41765b.T0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            LiveData<NextEvent> map = Transformations.map(this.f41765b.X0().G1(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.g
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return TRVDetailViewModel.a.f((NextEvent) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(mTRVRepository.nextE…ata) { TRVNextEvent(it) }");
            return map;
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            this.f41765b.Y0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            LocalIoTBaseDevice localIoTDevice;
            ALIoTDevice ioTDevice = this.f41764a.getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return null;
            }
            return localIoTDevice.getRegion();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    public TRVDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTRVRepository = new b(iotDeviceContext);
        LiveData<IoTSubDevice> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVDetailViewModel.s1((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.trvDeviceLiveData = map;
        this.childProtectionInfoLiveData = X0().P6();
        this.temperatureRecordsLiveData = X0().D8();
        this.frostProtectionLiveData = X0().g7();
        this.windowOpenDetectionInfoLiveData = X0().H8();
        LiveData<SmartControlScheduleInfo> liveDataH8 = X0().h8();
        this.smartControlScheduleInfoLiveData = liveDataH8;
        LiveData<TemperatureCorrectionBean> liveDataU8 = X0().u8();
        this.temperatureCorrectionLiveData = liveDataU8;
        DeviceControlFailCounter deviceControlFailCounter = new DeviceControlFailCounter();
        this.mControlFailCounter = deviceControlFailCounter;
        this.controlFailCountLiveData = deviceControlFailCounter.i();
        this.nextEventFeatureHelper = new a(iotDeviceContext, this);
        this.lowBatteryFeatureHelper = new sr.b(X0(), M());
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        this.isSupportChildProtection = so.b.b(localIoTDevice, EnumIoTComponent.CHILD_PROTECTION);
        this.isSupportFrostProtection = so.b.b(localIoTDevice, EnumIoTComponent.FROST_PROTECTION);
        this.isSupportTempCorrection = so.b.b(localIoTDevice, EnumIoTComponent.TEMPERATURE_CORRECTION);
        this.isSupportWindowOpenDetection = so.b.b(localIoTDevice, EnumIoTComponent.WINDOW_OPEN_DETECT);
        LiveData<SmartControlScheduleRules> liveDataN7 = X0().N7();
        this.scheduleRulesLiveData = liveDataN7;
        ALIoTDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        String deviceRegion = ioTDevice2 != null ? ioTDevice2.getDeviceRegion() : null;
        this.deviceRegion = deviceRegion == null ? "" : deviceRegion;
        final MediatorLiveData<List<ScheduleRule>> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.setValue(es.k.m(getMDeviceIdMD5()));
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$_scheduleRuleListLivaData$1$1

            /* JADX INFO: renamed from: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$_scheduleRuleListLivaData$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: TRVDetailViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$_scheduleRuleListLivaData$1$1$1", f = "TRVDetailViewModel.kt", l = {}, m = "invokeSuspend")
            static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
                final /* synthetic */ SmartControlScheduleRules $scheduleRules;
                final /* synthetic */ MediatorLiveData<List<ScheduleRule>> $this_apply;
                int label;
                final /* synthetic */ TRVDetailViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(SmartControlScheduleRules smartControlScheduleRules, MediatorLiveData<List<ScheduleRule>> mediatorLiveData, TRVDetailViewModel tRVDetailViewModel, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
                    super(2, cVar);
                    this.$scheduleRules = smartControlScheduleRules;
                    this.$this_apply = mediatorLiveData;
                    this.this$0 = tRVDetailViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
                    return new AnonymousClass1(this.$scheduleRules, this.$this_apply, this.this$0, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    kotlin.coroutines.intrinsics.b.d();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                    List<ScheduleRule> listI = es.k.i(this.$scheduleRules);
                    this.$this_apply.postValue(listI);
                    es.k.p(listI, this.this$0.getMDeviceIdMD5());
                    return pf0.j.f86523a;
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
                    return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleRules smartControlScheduleRules) {
                if (smartControlScheduleRules != null) {
                    kotlinx.coroutines.l.d(ViewModelKt.getViewModelScope(this.this$0), kotlinx.coroutines.v0.a(), null, new AnonymousClass1(smartControlScheduleRules, mediatorLiveData, this.this$0, null), 2, null);
                }
            }
        };
        mediatorLiveData.addSource(liveDataN7, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailViewModel.J0(lVar, obj);
            }
        });
        this._scheduleRuleListLivaData = mediatorLiveData;
        this.scheduleRuleListLivaData = mediatorLiveData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this._hasNextDifferentSchedule = mutableLiveData;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar2 = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$showSmartControlScheduleInfo$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                this.this$0.t1();
            }
        };
        mediatorLiveData2.addSource(liveDataH8, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailViewModel.p1(lVar2, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$showSmartControlScheduleInfo$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.t1();
            }
        };
        mediatorLiveData2.addSource(mutableLiveData, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailViewModel.q1(lVar3, obj);
            }
        });
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar4 = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$showSmartControlScheduleInfo$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
                invoke2(temperatureCorrectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
                this.this$0.t1();
            }
        };
        mediatorLiveData2.addSource(liveDataU8, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailViewModel.r1(lVar4, obj);
            }
        });
        this.showSmartControlScheduleInfo = mediatorLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0() {
        X0().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVRepository X0() {
        return (TRVRepository) this.mTRVRepository.getValue(this, f41750p3[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        X0().getNextEvent().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice s1(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t1() {
        Boolean enable;
        SmartControlScheduleInfo value = this.smartControlScheduleInfoLiveData.getValue();
        boolean z11 = false;
        boolean zBooleanValue = (value == null || (enable = value.getEnable()) == null) ? false : enable.booleanValue();
        Boolean value2 = this._hasNextDifferentSchedule.getValue();
        if (value2 == null) {
            value2 = Boolean.FALSE;
        }
        boolean zBooleanValue2 = value2.booleanValue();
        TemperatureCorrectionBean value3 = this.temperatureCorrectionLiveData.getValue();
        boolean z12 = value3 != null && value3.getUsingOtherTempSensor() && es.g.c(a1(value3));
        if (zBooleanValue && zBooleanValue2 && !z12) {
            z11 = true;
        }
        LiveData<Boolean> liveData = this.showSmartControlScheduleInfo;
        kotlin.jvm.internal.j.f(liveData, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<kotlin.Boolean>");
        ((MediatorLiveData) liveData).setValue(Boolean.valueOf(z11));
    }

    public final void Q0() {
        X0().M6().L0();
    }

    public final LiveData<ChildProtectionBean> R0() {
        return this.childProtectionInfoLiveData;
    }

    public final LiveData<Integer> S0() {
        return this.controlFailCountLiveData;
    }

    public final void U0() {
        X0().d7().L0();
    }

    public final LiveData<FrostProtectionBean> V0() {
        return this.frostProtectionLiveData;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final sr.b getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    /* JADX INFO: renamed from: X */
    public ThingBaseRepository getMThingBaseRepository() {
        return X0();
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final NextEventFeature.b getNextEventFeatureHelper() {
        return this.nextEventFeatureHelper;
    }

    public final BaseALIoTDevice a1(TemperatureCorrectionBean mTempCorrectionInfo) {
        kotlin.jvm.internal.j.h(mTempCorrectionInfo, "mTempCorrectionInfo");
        return W().s1(ac0.a.h(mTempCorrectionInfo.getTempSensorID()));
    }

    public final ze0.a b1() {
        ze0.a aVarB0 = X0().W7().b0();
        kotlin.jvm.internal.j.g(aVarB0, "mTRVRepository.getSmartC…hedule().ignoreElements()");
        return aVarB0;
    }

    public final LiveData<SmartControlScheduleInfo> c1() {
        return this.smartControlScheduleInfoLiveData;
    }

    public final void d1() {
        X0().q8().C();
    }

    public final LiveData<TemperatureCorrectionBean> e1() {
        return this.temperatureCorrectionLiveData;
    }

    public final void f1() {
        X0().A8().L0();
    }

    public final LiveData<TRVTemperatureRecordsResult> g1() {
        return this.temperatureRecordsLiveData;
    }

    public final LiveData<IoTSubDevice> h1() {
        return this.trvDeviceLiveData;
    }

    public final void i1() {
        X0().E8().C();
    }

    /* JADX INFO: renamed from: j1, reason: from getter */
    public final boolean getIsSupportChildProtection() {
        return this.isSupportChildProtection;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public final boolean getIsSupportTempCorrection() {
        return this.isSupportTempCorrection;
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public final boolean getIsSupportWindowOpenDetection() {
        return this.isSupportWindowOpenDetection;
    }

    public final void m1(boolean z11) {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setFrostProtectionOn(Boolean.valueOf(z11));
        X0().f9(subDeviceInfoParams).f(this.mControlFailCounter.e()).C();
    }

    public final void n1(int i11, EnumTemperatureUnit unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(i11));
        subDeviceInfoParams.setTempUnit(unit.getValue());
        subDeviceInfoParams.setFrostProtectionOn(Boolean.FALSE);
        X0().f9(subDeviceInfoParams).f(this.mControlFailCounter.e()).C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        T0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = X0().C1();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(mutableLiveDataC1, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailViewModel.o1(lVar, obj);
            }
        });
    }
}
