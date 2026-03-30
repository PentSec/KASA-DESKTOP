package com.tplink.iot.devicefeature.doubleclick;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLocation;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import fg0.j;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: DoubleClickViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#R'\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+0%8\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)R$\u00103\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010#R'\u00105\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+0%8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b4\u0010)R\u0017\u0010:\u001a\u0002068\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u0017\u0010?\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b(\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010A\u001a\u0002068\u0006¢\u0006\f\n\u0004\b4\u00107\u001a\u0004\b@\u00109R\u0017\u0010C\u001a\u0002068\u0006¢\u0006\f\n\u0004\b0\u00107\u001a\u0004\bB\u00109¨\u0006J"}, d2 = {"Lcom/tplink/iot/devicefeature/doubleclick/DoubleClickViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "p", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "info", "B", "", "z", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "o", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "a", "Lbg0/d;", "u", "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "b", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "mDoubleClickComponentProxy", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "c", "v", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "e", "Landroidx/lifecycle/MutableLiveData;", "checkedFirmwareDownloadStateLiveData", "Landroidx/lifecycle/LiveData;", "f", "Landroidx/lifecycle/LiveData;", "q", "()Landroidx/lifecycle/LiveData;", "doubleClickInfoLiveData", "Lp20/a;", "", "g", "mGetInfoEvent", "i", "s", "getInfoEvent", "k", "mDoubleClickInfoSetEvent", "r", "doubleClickInfoSetEvent", "Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableBoolean;", "w", "()Landroidx/databinding/ObservableBoolean;", "isDoubleClickEnabled", "Landroidx/databinding/ObservableInt;", "Landroidx/databinding/ObservableInt;", "t", "()Landroidx/databinding/ObservableInt;", "intervalProgress", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isIntervalEnabled", "y", "isDoubleClickIntervalOpen", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoubleClickViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39371v = {m.h(new PropertyReference1Impl(DoubleClickViewModel.class, "mComponentProxyRepository", "getMComponentProxyRepository()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", 0)), m.h(new PropertyReference1Impl(DoubleClickViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mComponentProxyRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a mDoubleClickComponentProxy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSmartRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<FirmwareDownloadState> checkedFirmwareDownloadStateLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DoubleClickInfoBean> doubleClickInfoLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mGetInfoEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> getInfoEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mDoubleClickInfoSetEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> doubleClickInfoSetEvent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isDoubleClickEnabled;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt intervalProgress;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isIntervalEnabled;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isDoubleClickIntervalOpen;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicefeature/doubleclick/DoubleClickViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), SmartRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleClickViewModel(Application application, ThingContext iotDeviceContext) {
        MutableLiveData<FirmwareDownloadState> mutableLiveData;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mComponentProxyRepository = DelegateUtilsKt.c(iotDeviceContext);
        com.tplink.libtapoiotapi.iotcomponent.doubleclick.a aVarU = u().u();
        this.mDoubleClickComponentProxy = aVarU;
        this.mSmartRepository = new a(iotDeviceContext);
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.baseALIoTDevice = ioTDevice;
        if (ioTDevice != null && ioTDevice.isSubDevice()) {
            mutableLiveData = c30.b.a(iotDeviceContext).A1();
            kotlin.jvm.internal.j.g(mutableLiveData, "{\n            IoTDeviceR…adStateLiveData\n        }");
        } else {
            mutableLiveData = new MutableLiveData<>();
        }
        this.checkedFirmwareDownloadStateLiveData = mutableLiveData;
        this.doubleClickInfoLiveData = aVarU.p();
        MutableLiveData<p20.a<Integer>> mutableLiveData2 = new MutableLiveData<>();
        this.mGetInfoEvent = mutableLiveData2;
        this.getInfoEvent = mutableLiveData2;
        MutableLiveData<p20.a<Integer>> mutableLiveData3 = new MutableLiveData<>();
        this.mDoubleClickInfoSetEvent = mutableLiveData3;
        this.doubleClickInfoSetEvent = mutableLiveData3;
        this.isDoubleClickEnabled = new ObservableBoolean(false);
        this.intervalProgress = new ObservableInt(400);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.isIntervalEnabled = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.isDoubleClickIntervalOpen = observableBoolean2;
        ALIoTDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        observableBoolean.set(ioTDevice2 != null && ioTDevice2.isTapoProtocolSwitch());
        observableBoolean2.set(false);
    }

    private final IoTComponentProxyRepository u() {
        return (IoTComponentProxyRepository) this.mComponentProxyRepository.getValue(this, f39371v[0]);
    }

    private final SmartRepository v() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f39371v[1]);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ObservableBoolean getIsIntervalEnabled() {
        return this.isIntervalEnabled;
    }

    public final void B(DoubleClickInfoBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        this.mDoubleClickComponentProxy.m(info).f(RxJavaTransformersKt.n(this.mDoubleClickInfoSetEvent)).C();
    }

    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.baseALIoTDevice;
    }

    public final SmartInfo o() {
        String deviceName;
        String deviceIcon;
        SmartInfo smartInfo = new SmartInfo();
        smartInfo.setId(v().k0());
        smartInfo.setName("");
        smartInfo.setAvatarUrl("");
        smartInfo.setEnabled(true);
        SmartLocation smartLocation = new SmartLocation();
        TimeZone timeZone = TimeZone.getDefault();
        smartLocation.setRegion(timeZone.getID());
        smartLocation.setTimeDiff(Integer.valueOf((timeZone.getRawOffset() / 1000) / 60));
        smartInfo.setAppLocationInfo(smartLocation);
        smartInfo.setEffectivePeriod(new SmartPeriodSetting("ALL_DAY", (byte) 127));
        BaseALIoTDevice baseALIoTDevice = this.baseALIoTDevice;
        if (baseALIoTDevice == null) {
            return smartInfo;
        }
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        smartThingTrigger.setThingName(baseALIoTDevice.getDeviceId());
        smartThingTrigger.setCategory(baseALIoTDevice.getCategory());
        ThingInfo thingInfoI0 = v().i0(baseALIoTDevice.getDeviceId());
        if (thingInfoI0 == null || (deviceName = thingInfoI0.getNickname()) == null) {
            deviceName = baseALIoTDevice.getDeviceName();
        }
        smartThingTrigger.setNickname(deviceName);
        if (thingInfoI0 == null || (deviceIcon = thingInfoI0.getAvatarUrl()) == null) {
            deviceIcon = baseALIoTDevice.getDeviceIcon();
        }
        smartThingTrigger.setAvatarUrl(deviceIcon);
        smartThingTrigger.setSubThing(thingInfoI0 != null ? thingInfoI0.isSubThing() : baseALIoTDevice.isSubDevice());
        smartThingTrigger.setEvent(new ThingEventParams("doubleClick"));
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(false);
        smartTrigger.setCondition((byte) 0);
        smartTrigger.setSchedules(null);
        smartTrigger.setThings(r.n(smartThingTrigger));
        smartInfo.setTriggerSetting(smartTrigger);
        return smartInfo;
    }

    public final void p() {
        if (this.doubleClickInfoLiveData.getValue() == null) {
            this.mDoubleClickComponentProxy.o().k(RxJavaTransformersKt.i(this.mGetInfoEvent)).L0();
        }
    }

    public final LiveData<DoubleClickInfoBean> q() {
        return this.doubleClickInfoLiveData;
    }

    public final LiveData<p20.a<Integer>> r() {
        return this.doubleClickInfoSetEvent;
    }

    public final LiveData<p20.a<Integer>> s() {
        return this.getInfoEvent;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ObservableInt getIntervalProgress() {
        return this.intervalProgress;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final ObservableBoolean getIsDoubleClickEnabled() {
        return this.isDoubleClickEnabled;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ObservableBoolean getIsDoubleClickIntervalOpen() {
        return this.isDoubleClickIntervalOpen;
    }

    public final boolean z() {
        return FirmwareErrorStatusUtils.b(this.checkedFirmwareDownloadStateLiveData.getValue());
    }
}
