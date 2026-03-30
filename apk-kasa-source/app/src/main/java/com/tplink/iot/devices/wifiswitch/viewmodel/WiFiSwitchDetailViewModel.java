package com.tplink.iot.devices.wifiswitch.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: WiFiSwitchDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0011\u001a\u00020\u0002J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bJ\u0016\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0006J\u0014\u0010\u0018\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019J\u0006\u0010\u001b\u001a\u00020\u0002J\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00160\u001cJ\b\u0010\u001e\u001a\u00020\u0002H\u0016J\u000e\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0006J\u0006\u0010$\u001a\u00020\u0002J\u0006\u0010%\u001a\u00020\u0002J\u000e\u0010&\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010'\u001a\u00020\u0002H\u0014J\u000e\u0010(\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u001c8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002050\u001c8\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R\u001f\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090\u001c8\u0006¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u00103R#\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00160\u001c8\u0006¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u00103R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010L\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010N\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b\u001a\u0010C\u001a\u0004\bM\u0010ER\u0017\u0010P\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bO\u0010ER\u0017\u0010R\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b!\u0010C\u001a\u0004\bQ\u0010ER\u0017\u0010T\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bS\u0010C\u001a\u0004\bT\u0010ER\u0017\u0010W\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bU\u0010C\u001a\u0004\bV\u0010ER$\u0010_\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010a¨\u0006i"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "V0", "Z0", "W0", "", "on", "k1", "u0", "x0", "", "P0", "()Ljava/lang/Integer;", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "O0", "M0", DefaultStatesBean.KEY_BRIGHTNESS, "h1", "isDataRollback", "i1", "", "brightnessList", "j1", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "b1", "Q0", "Landroidx/lifecycle/LiveData;", "R0", "R", FirebaseAnalytics.Param.LEVEL, "Lze0/a;", "p1", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "o1", "s1", "T0", "q1", "onCleared", "n1", "Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "P", "Lbg0/d;", "Y0", "()Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "mSwitchRepository", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "Q", "Landroidx/lifecycle/LiveData;", "U0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/BrightnessPresetsBean;", ExifInterface.LONGITUDE_WEST, "getPresetsLiveData", "presetsLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "X", "X0", "deviceUsageLiveData", "", "Y", "S0", "controlledDeviceResultLiveData", "Landroidx/databinding/ObservableBoolean;", "Z", "Landroidx/databinding/ObservableBoolean;", "g1", "()Landroidx/databinding/ObservableBoolean;", "isSwitchOn", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "p0", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "a1", "()Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "nextEventFeatureHelper", "d1", "isSupportBrightness", "e1", "isSupportFan", "c1", "isSupportAutoOff", "v1", "isSupportAutoOffV2", "x1", "f1", "isSupportSmartSwitch", "Lio/reactivex/disposables/b;", "y1", "Lio/reactivex/disposables/b;", "getMGetControlledDeviceResultDisposable", "()Lio/reactivex/disposables/b;", "setMGetControlledDeviceResultDisposable", "(Lio/reactivex/disposables/b;)V", "mGetControlledDeviceResultDisposable", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDetailViewModel extends IoTDetailBaseViewModel {
    static final /* synthetic */ fg0.j<Object>[] M1 = {m.h(new PropertyReference1Impl(WiFiSwitchDetailViewModel.class, "mSwitchRepository", "getMSwitchRepository()Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mSwitchRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<IoTWiFiSwitchDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<BrightnessPresetsBean> presetsLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<List<String>> controlledDeviceResultLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableBoolean isSwitchOn;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportFan;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final NextEventFeature.b nextEventFeatureHelper;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportAutoOff;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportAutoOffV2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSmartSwitch;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mGetControlledDeviceResultDisposable;

    /* JADX INFO: compiled from: WiFiSwitchDetailViewModel.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel$a", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f41994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WiFiSwitchDetailViewModel f41995b;

        a(ThingContext thingContext, WiFiSwitchDetailViewModel wiFiSwitchDetailViewModel) {
            this.f41994a = thingContext;
            this.f41995b = wiFiSwitchDetailViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NextEvent f(NextEvent nextEvent) {
            return new BulbNextEvent(nextEvent);
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            this.f41995b.V0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            LiveData<NextEvent> map = Transformations.map(this.f41995b.Y0().getNextEventLiveData(), new Function() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.e
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return WiFiSwitchDetailViewModel.a.f((NextEvent) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(mSwitchRepository.ne…xtEvent(it)\n            }");
            return map;
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            this.f41995b.Z0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            LocalIoTBaseDevice localIoTDevice;
            ALIoTDevice ioTDevice = this.f41994a.getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return null;
            }
            return localIoTDevice.getRegion();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, WiFiSwitchRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WiFiSwitchRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, WiFiSwitchRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiSwitchRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiFiSwitchDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSwitchRepository = new b(iotDeviceContext);
        LiveData<IoTWiFiSwitchDevice> map = Transformations.map(Y0().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return WiFiSwitchDetailViewModel.N0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSwitchRepository.de…iFiSwitchDevice\n        }");
        this.deviceInfoLiveData = map;
        this.presetsLiveData = Y0().v3();
        LiveData<ThingUsage> deviceUsageLiveData = Y0().getDeviceUsageLiveData();
        kotlin.jvm.internal.j.g(deviceUsageLiveData, "mSwitchRepository.deviceUsageLiveData");
        this.deviceUsageLiveData = deviceUsageLiveData;
        this.controlledDeviceResultLiveData = Y0().Y2();
        BaseALIoTDevice value = M().getValue();
        this.isSwitchOn = new ObservableBoolean(value != null ? value.isDeviceOn() : false);
        this.nextEventFeatureHelper = new a(iotDeviceContext, this);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.isSupportBrightness = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.isSupportFan = observableBoolean2;
        ObservableBoolean observableBoolean3 = new ObservableBoolean(false);
        this.isSupportAutoOff = observableBoolean3;
        ObservableBoolean observableBoolean4 = new ObservableBoolean(false);
        this.isSupportAutoOffV2 = observableBoolean4;
        ObservableBoolean observableBoolean5 = new ObservableBoolean(false);
        this.isSupportSmartSwitch = observableBoolean5;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        observableBoolean.set(so.b.a(ioTDevice, EnumIoTComponent.BRIGHTNESS));
        observableBoolean2.set(so.b.a(ioTDevice, EnumIoTComponent.FAN_CONTROL));
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.AUTO_OFF;
        observableBoolean3.set(so.b.a(ioTDevice, enumIoTComponent));
        observableBoolean4.set(so.a.a(ioTDevice != null ? ioTDevice.getDeviceIdMD5() : null, enumIoTComponent) >= 2);
        observableBoolean5.set(so.b.a(ioTDevice, EnumIoTComponent.SMART_SWITCH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTWiFiSwitchDevice N0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return (IoTWiFiSwitchDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0() {
        Y0().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WiFiSwitchRepository Y0() {
        return (WiFiSwitchRepository) this.mSwitchRepository.getValue(this, M1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0() {
        Y0().getNextEvent().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(WiFiSwitchDetailViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void M0() {
        Y0().F2().C();
    }

    public final q<AutoOffConfig> O0() {
        return Y0().M2();
    }

    public final Integer P0() {
        return Y0().N2();
    }

    public final void Q0() {
        q<BrightnessPresetsBean> qVarR2 = Y0().R2();
        if (qVarR2 != null) {
            qVarR2.L0();
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void R() {
        super.R();
        Y0().getFirmwareLatestInfo().L0();
    }

    public final LiveData<List<Integer>> R0() {
        return Y0().Q2();
    }

    public final LiveData<List<String>> S0() {
        return this.controlledDeviceResultLiveData;
    }

    public final void T0() {
        s1();
        this.mGetControlledDeviceResultDisposable = Y0().Z2().L0();
    }

    public final LiveData<IoTWiFiSwitchDevice> U0() {
        return this.deviceInfoLiveData;
    }

    public final void W0() {
        Y0().getDeviceUsage().R0(jf0.a.c()).L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return Y0();
    }

    public final LiveData<ThingUsage> X0() {
        return this.deviceUsageLiveData;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final NextEventFeature.b getNextEventFeatureHelper() {
        return this.nextEventFeatureHelper;
    }

    public final SingleLiveEvent<Boolean> b1() {
        return Y0().w3();
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final ObservableBoolean getIsSupportAutoOff() {
        return this.isSupportAutoOff;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final ObservableBoolean getIsSupportFan() {
        return this.isSupportFan;
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public final ObservableBoolean getIsSupportSmartSwitch() {
        return this.isSupportSmartSwitch;
    }

    /* JADX INFO: renamed from: g1, reason: from getter */
    public final ObservableBoolean getIsSwitchOn() {
        return this.isSwitchOn;
    }

    public final void h1(int i11) {
        ze0.a aVarD3 = Y0().D3(i11);
        if (aVarD3 != null) {
            aVarD3.C();
        }
    }

    public final void i1(int i11, boolean z11) {
        ze0.a aVarE3 = Y0().E3(i11, z11);
        if (aVarE3 != null) {
            aVarE3.C();
        }
    }

    public final void j1(List<Integer> brightnessList) {
        kotlin.jvm.internal.j.h(brightnessList, "brightnessList");
        Y0().F3(brightnessList, true);
    }

    public final void k1(boolean z11) {
        this.isSwitchOn.set(z11);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ze0.a aVarL = Y0().P3(z11).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.c
            @Override // df0.a
            public final void run() {
                WiFiSwitchDetailViewModel.l1(this.f42020a, jCurrentTimeMillis);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel$setDeviceOn$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                uo.j.c(this.this$0.getMDeviceIdMD5(), System.currentTimeMillis() - jCurrentTimeMillis, false);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchDetailViewModel.m1(lVar, obj);
            }
        }).C();
    }

    public final void n1(boolean z11) {
        Y0().S3(z11);
    }

    public final ze0.a o1(boolean enabled) {
        return Y0().c4(enabled);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        s1();
    }

    public final ze0.a p1(int level) {
        return Y0().X3(level);
    }

    public final void q1(boolean z11) {
        Y0().e4(z11).C();
    }

    public final void s1() {
        io.reactivex.disposables.b bVar = this.mGetControlledDeviceResultDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        V0();
        if (this.isSupportSmartSwitch.get()) {
            Y0().p3().C();
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = Y0().getFirmwareLatestInfoData();
        final l<ThingFirmware, pf0.j> lVar = new l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchDetailViewModel.r1(lVar, obj);
            }
        });
    }
}
