package com.tplink.iot.devices.lightstrip.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel;
import com.tplink.iot.musicphonerhythm.repository.MusicNetworkRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import ze0.t;

/* JADX INFO: compiled from: LightStripDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fJ\u0016\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\bJ\u0006\u0010\u001d\u001a\u00020\bJ\u000e\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eJ\u000e\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!J\u0006\u0010$\u001a\u00020\bJ\u000e\u0010%\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010'\u001a\u0004\u0018\u00010&J\u0006\u0010)\u001a\u00020\bJ\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u0004R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0=8\u0006¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR%\u0010K\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010H0=8\u0006¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010BR\u001b\u0010P\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010Q\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010M\u001a\u0004\bQ\u0010OR\u001b\u0010T\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010OR\u0017\u0010Y\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bR\u0010XR\u0016\u0010[\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010ZR\u001a\u0010a\u001a\u00020\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0011\u0010c\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bb\u0010OR\u0011\u0010d\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bV\u0010OR\u0011\u0010f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\be\u0010OR\u0011\u0010h\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bg\u0010O¨\u0006o"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "", "deviceIdMD5", "Lze0/q;", "Lcom/tplink/libtdp/bean/TDPIoTDevice;", "y1", "w1", "Lpf0/j;", "h1", "Y0", "Z0", "", "on", "C1", "", DefaultStatesBean.KEY_BRIGHTNESS, "isDataRollback", "B1", "H1", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "F1", "s1", "t1", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "effectData", "G1", "b1", "j1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/colorbulb/EditPresetRule;", "editPresetRule", "V0", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/AutoLightBean;", "autoLight", "z1", "W0", "q1", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "v1", "u1", "u0", "x0", "J1", "Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "P", "Lbg0/d;", "d1", "()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "mLightStripRepository", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "Q", "e1", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Lcom/tplink/iot/musicphonerhythm/repository/MusicNetworkRepository;", ExifInterface.LONGITUDE_WEST, "g1", "()Lcom/tplink/iot/musicphonerhythm/repository/MusicNetworkRepository;", "musicNetworkRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "X", "Landroidx/lifecycle/LiveData;", "X0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "Y", "a1", "deviceUsageLiveData", "", "Z", "c1", "lightingEffectPresetsLiveData", "p0", "Lpf0/f;", "r1", "()Z", "isSupportPreset", "isSupportSegment", "i1", "n1", "isSupportColorTemp", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "p1", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "()Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "nextEventFeatureHelper", "I", "mGetPresetRetryCount", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "x1", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "f1", "()Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "mThingBaseRepository", "o1", "isSupportLightingEffect", "isSupportMusicRhythm", "l1", "isOldMusicRhythmComponent", "m1", "isSupportAutoLight", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40484y1 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripDetailViewModel.class, "mLightStripRepository", "getMLightStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripDetailViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripDetailViewModel.class, "musicNetworkRepository", "getMusicNetworkRepository()Lcom/tplink/iot/musicphonerhythm/repository/MusicNetworkRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mLightStripRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final bg0.d musicNetworkRepository;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<IoTLightStripDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<List<LightStateBean>> lightingEffectPresetsLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f isSupportSegment;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f isSupportColorTemp;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final pf0.f isSupportPreset;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final NextEventFeature.b nextEventFeatureHelper;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private int mGetPresetRetryCount;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final AbstractThingRepository mThingBaseRepository;

    /* JADX INFO: compiled from: LightStripDetailViewModel.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel$a", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f40491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightStripDetailViewModel f40492b;

        a(ThingContext thingContext, LightStripDetailViewModel lightStripDetailViewModel) {
            this.f40491a = thingContext;
            this.f40492b = lightStripDetailViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NextEvent f(NextEvent nextEvent) {
            return new BulbNextEvent(nextEvent);
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            this.f40492b.Y0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            LiveData<NextEvent> map = Transformations.map(this.f40492b.d1().getNextEventLiveData(), new Function() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.l
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return LightStripDetailViewModel.a.f((NextEvent) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(mLightStripRepositor…xtEvent(it)\n            }");
            return map;
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            this.f40492b.h1();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            LocalIoTBaseDevice localIoTDevice;
            ALIoTDevice ioTDevice = this.f40491a.getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return null;
            }
            return localIoTDevice.getRegion();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public b(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, LightStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.LightStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, LightStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, MusicNetworkRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final MusicNetworkRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.iot.musicphonerhythm.repository.MusicNetworkRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public d(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, MusicNetworkRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MusicNetworkRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mLightStripRepository = new c(iotDeviceContext);
        this.mLightingEffectRepository = new b(iotDeviceContext);
        this.musicNetworkRepository = new d(iotDeviceContext);
        LiveData<IoTLightStripDevice> map = Transformations.map(d1().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return LightStripDetailViewModel.U0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mLightStripRepositor…IoTLightStripDevice\n    }");
        this.deviceInfoLiveData = map;
        LiveData<ThingUsage> deviceUsageLiveData = d1().getDeviceUsageLiveData();
        kotlin.jvm.internal.j.g(deviceUsageLiveData, "mLightStripRepository.deviceUsageLiveData");
        this.deviceUsageLiveData = deviceUsageLiveData;
        this.lightingEffectPresetsLiveData = d1().F2();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.isSupportPreset = kotlin.b.a(lazyThreadSafetyMode, new yf0.a<Boolean>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$isSupportPreset$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Boolean invoke() {
                return Boolean.valueOf(so.a.h(this.this$0.getMDeviceIdMD5(), EnumIoTComponent.PRESET));
            }
        });
        this.isSupportSegment = kotlin.b.a(lazyThreadSafetyMode, new yf0.a<Boolean>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$isSupportSegment$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Boolean invoke() {
                return Boolean.valueOf(so.a.h(this.this$0.getMDeviceIdMD5(), EnumIoTComponent.SEGMENT));
            }
        });
        this.isSupportColorTemp = kotlin.b.a(lazyThreadSafetyMode, new yf0.a<Boolean>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$isSupportColorTemp$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Boolean invoke() {
                return Boolean.valueOf(so.a.h(this.this$0.getMDeviceIdMD5(), EnumIoTComponent.COLOR_TEMPERATURE));
            }
        });
        this.nextEventFeatureHelper = new a(iotDeviceContext, this);
        this.mThingBaseRepository = d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(LightStripDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.d1().isHttpTMPAvailable()) {
            this$0.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(LightStripDetailViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(final LightStripDetailViewModel this$0, final ze0.r emitter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this$0.g1().l2().L0();
        ze0.a aVarL = this$0.d1().Z2(false).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.i
            @Override // df0.a
            public final void run() {
                LightStripDetailViewModel.M1(emitter, this$0, jCurrentTimeMillis);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$stopMusicRhythm$1$2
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
                emitter.onNext(Boolean.FALSE);
                uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - jCurrentTimeMillis, false);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.j
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailViewModel.L1(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(ze0.r emitter, LightStripDetailViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        emitter.onNext(Boolean.TRUE);
        uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTLightStripDevice U0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return (IoTLightStripDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        d1().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightStripRepository d1() {
        return (LightStripRepository) this.mLightStripRepository.getValue(this, f40484y1[0]);
    }

    private final LightingEffectRepository e1() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40484y1[1]);
    }

    private final MusicNetworkRepository g1() {
        return (MusicNetworkRepository) this.musicNetworkRepository.getValue(this, f40484y1[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h1() {
        d1().getNextEvent().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    private final ze0.q<TDPIoTDevice> w1(String deviceIdMD5) {
        ze0.q<i80.a> qVarG3 = W().g3(AppContext.f64084c, 6, deviceIdMD5);
        final LightStripDetailViewModel$sendTDPBroadcastByOwner$1 lightStripDetailViewModel$sendTDPBroadcastByOwner$1 = new yf0.l<i80.a, TDPIoTDevice>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$sendTDPBroadcastByOwner$1
            @Override // yf0.l
            public final TDPIoTDevice invoke(i80.a tdpConnectResult) {
                ALIoTDevice ioTDevice;
                TPDiscoverDevice tDPDevice;
                kotlin.jvm.internal.j.h(tdpConnectResult, "tdpConnectResult");
                if (!tdpConnectResult.d()) {
                    return new TDPIoTDevice();
                }
                ThingContext thingContextC = tdpConnectResult.c();
                TDPIoTDevice tdpIoTDevice = (thingContextC == null || (ioTDevice = thingContextC.getIoTDevice()) == null || (tDPDevice = ioTDevice.getTDPDevice()) == null) ? null : tDPDevice.getTdpIoTDevice();
                return tdpIoTDevice == null ? new TDPIoTDevice() : tdpIoTDevice;
            }
        };
        ze0.q qVarI0 = qVarG3.i0(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripDetailViewModel.x1(lightStripDetailViewModel$sendTDPBroadcastByOwner$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "mTPIoTClientManager.send…          }\n            }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TDPIoTDevice x1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (TDPIoTDevice) tmp0.invoke(obj);
    }

    private final ze0.q<TDPIoTDevice> y1(String deviceIdMD5) {
        ze0.q<TDPIoTDevice> qVarP = i80.d.f(AppContext.f64084c, null, 6, deviceIdMD5, null).p(new TDPIoTDevice());
        kotlin.jvm.internal.j.g(qVarP, "sendTDPBroadcast(AppCont…ltIfEmpty(TDPIoTDevice())");
        return qVarP;
    }

    public final void B1(int i11, boolean z11) {
        d1().X2(i11, z11).C();
    }

    public final void C1(boolean z11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ze0.a aVarL = d1().Z2(z11).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.e
            @Override // df0.a
            public final void run() {
                LightStripDetailViewModel.D1(this.f40519a, jCurrentTimeMillis);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$setDeviceOn$2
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.f
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailViewModel.E1(lVar, obj);
            }
        }).C();
    }

    public final void F1(LightStateBean lightState) {
        kotlin.jvm.internal.j.h(lightState, "lightState");
        d1().m3(lightState).C();
    }

    public final void G1(LightingEffectData effectData) {
        kotlin.jvm.internal.j.h(effectData, "effectData");
        effectData.enable = 1;
        d1().x3(effectData).C();
    }

    public final void H1(int i11, boolean z11) {
        d1().q3(i11, z11).C();
    }

    public final ze0.q<Boolean> J1() {
        ze0.q<Boolean> qVarO = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.h
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                LightStripDetailViewModel.K1(this.f40574a, rVar);
            }
        });
        kotlin.jvm.internal.j.g(qVarO, "create { emitter ->\n    …   .subscribe()\n        }");
        return qVarO;
    }

    public final void V0(EditPresetRule editPresetRule) {
        kotlin.jvm.internal.j.h(editPresetRule, "editPresetRule");
        d1().w2(editPresetRule).C();
    }

    public final void W0() {
        if (d1().isHttpTMPAvailable()) {
            d1().x2().L0();
        }
    }

    public final LiveData<IoTLightStripDevice> X0() {
        return this.deviceInfoLiveData;
    }

    public final void Z0() {
        d1().getDeviceUsage().L0();
    }

    public final LiveData<ThingUsage> a1() {
        return this.deviceUsageLiveData;
    }

    public final void b1() {
        d1().G2().L0();
    }

    public final LiveData<List<LightStateBean>> c1() {
        return this.lightingEffectPresetsLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    /* JADX INFO: renamed from: f1, reason: from getter and merged with bridge method [inline-methods] */
    public AbstractThingRepository getMThingBaseRepository() {
        return this.mThingBaseRepository;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public final NextEventFeature.b getNextEventFeatureHelper() {
        return this.nextEventFeatureHelper;
    }

    public final void j1() {
        ze0.q<BrightnessPresetsBean> qVarI2 = d1().I2();
        final LightStripDetailViewModel$getPresets$1 lightStripDetailViewModel$getPresets$1 = new LightStripDetailViewModel$getPresets$1(this);
        qVarI2.D0(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripDetailViewModel.k1(lightStripDetailViewModel$getPresets$1, obj);
            }
        }).L0();
    }

    public final boolean l1() {
        return so.a.a(getMDeviceIdMD5(), EnumIoTComponent.MUSIC_RHYTHM) == 1;
    }

    public final boolean m1() {
        return so.a.h(getMDeviceIdMD5(), EnumIoTComponent.AUTO_LIGHT);
    }

    public final boolean n1() {
        return ((Boolean) this.isSupportColorTemp.getValue()).booleanValue();
    }

    public final boolean o1() {
        return so.a.h(getMDeviceIdMD5(), EnumIoTComponent.LIGHT_STRIP_LIGHTING_EFFECT);
    }

    public final boolean p1() {
        return so.a.h(getMDeviceIdMD5(), EnumIoTComponent.MUSIC_RHYTHM);
    }

    public final boolean q1(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ThingModel thingModel = TPIoTClientManager.M1(deviceIdMD5).getThingModel();
        return (thingModel != null ? thingModel.getThingProperty("music_rhythm_mode") : null) != null;
    }

    public final boolean r1() {
        return ((Boolean) this.isSupportPreset.getValue()).booleanValue();
    }

    public final void s1() {
        e1().o0().L0();
    }

    public final void t1() {
        e1().x0().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        Y0();
        if (o1()) {
            b1();
        }
    }

    public final void u1() {
        d1().getDeviceInfo().L0();
    }

    public final ze0.q<TDPIoTDevice> v1(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5;
        if (baseALIoTDevice != null && (deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5()) != null) {
            return baseALIoTDevice.isUserRoleTypeDevice() ? y1(deviceIdMD5) : w1(deviceIdMD5);
        }
        ze0.q<TDPIoTDevice> qVarH0 = ze0.q.h0(new TDPIoTDevice());
        kotlin.jvm.internal.j.g(qVarH0, "just(TDPIoTDevice())");
        return qVarH0;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = d1().getFirmwareLatestInfoData();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripDetailViewModel.I1(lVar, obj);
            }
        });
    }

    public final void z1(AutoLightBean autoLight) {
        kotlin.jvm.internal.j.h(autoLight, "autoLight");
        d1().U2(autoLight).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.b
            @Override // df0.a
            public final void run() {
                LightStripDetailViewModel.A1(this.f40517a);
            }
        }).C();
    }
}
