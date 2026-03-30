package com.tplink.iot.devices.powerstrip.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: PowerStripSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\tJ\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00190\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001b\u0010%\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b#\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00105R\"\u0010=\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0014\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R!\u0010A\u001a\b\u0012\u0004\u0012\u00020,0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010*R \u0010D\u001a\b\u0012\u0004\u0012\u00020,0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010\u001a\u001a\u0004\bC\u0010\u001cR!\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010*R \u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010\u001a\u001a\u0004\bI\u0010\u001cR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u001cR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\f0\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u001c¨\u0006T"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "Lpf0/j;", "P", "O", "", "deviceIdMD5", "B", "minutes", "E0", "G0", "n0", "Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "I", "Lbg0/d;", "J0", "()Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "mParentPowerStripRepository", "", "Landroidx/lifecycle/LiveData;", "D0", "()Landroidx/lifecycle/LiveData;", "childDeviceListLiveData", "Lcom/tplink/libtapoiotnetwork/bean/powerstrip/IoTPowerStripDevice;", "M", "getDeviceInfoLiveData", "deviceInfoLiveData", "Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "H0", "()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "mFeatureRepository", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "Landroidx/lifecycle/MediatorLiveData;", "I0", "()Landroidx/lifecycle/MediatorLiveData;", "mLedInfoLiveData", "", ExifInterface.LONGITUDE_WEST, "Z", "isSupportDeviceLocalTime", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "X", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "Y", "Ljava/lang/String;", "deviceRegion", "mSpecs", "p0", "K0", "()I", "M0", "(I)V", "startPosition", "b1", "Lpf0/f;", "L0", "isSupportFirmwareMediatorLiveData", "i1", "j0", "isSupportFirmware", "p1", "F0", "fwVersionMediatorLiveData", "v1", "R", "fwVersion", "K", "avatar", "nickname", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripSettingsViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40794x1 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(PowerStripSettingsViewModel.class, "mParentPowerStripRepository", "getMParentPowerStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(PowerStripSettingsViewModel.class, "mFeatureRepository", "getMFeatureRepository()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mParentPowerStripRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> childDeviceListLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<IoTPowerStripDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mFeatureRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MediatorLiveData<LedInfoBean> mLedInfoLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final boolean isSupportDeviceLocalTime;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private LocalIoTBaseDevice localIoTBaseDevice;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final String mSpecs;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f isSupportFirmwareMediatorLiveData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportFirmware;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f fwVersionMediatorLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> fwVersion;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/powerstrip/viewmodel/PowerStripSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, PowerStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final PowerStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.PowerStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PowerStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/powerstrip/viewmodel/PowerStripSettingsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, IoTCommonFeatureRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final IoTCommonFeatureRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IoTCommonFeatureRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerStripSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mParentPowerStripRepository = new a(iotDeviceContext);
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataG1 = J0().G1();
        kotlin.jvm.internal.j.g(mediatorLiveDataG1, "mParentPowerStripReposit…y.childDeviceListLiveData");
        this.childDeviceListLiveData = mediatorLiveDataG1;
        LiveData<IoTPowerStripDevice> liveDataH1 = J0().H1();
        kotlin.jvm.internal.j.g(liveDataH1, "mParentPowerStripRepository.deviceInfoData");
        this.deviceInfoLiveData = liveDataH1;
        this.mFeatureRepository = new b(iotDeviceContext);
        MediatorLiveData<LedInfoBean> mediatorLiveData = new MediatorLiveData<>();
        this.mLedInfoLiveData = mediatorLiveData;
        this.isSupportDeviceLocalTime = iotDeviceContext.getIoTDevice().isSupportDeviceLocalTime();
        LocalIoTBaseDevice localIoTDevice = iotDeviceContext.getIoTDevice().getLocalIoTDevice();
        this.localIoTBaseDevice = localIoTDevice;
        this.deviceRegion = localIoTDevice != null ? localIoTDevice.getRegion() : null;
        LiveData<LedInfoBean> liveDataO0 = H0().O0();
        final yf0.l<LedInfoBean, pf0.j> lVar = new yf0.l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoBean ledInfoBean) {
                invoke2(ledInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoBean ledInfoBean) {
                PowerStripSettingsViewModel.this.I0().postValue(ledInfoBean);
            }
        };
        mediatorLiveData.addSource(liveDataO0, new Observer() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripSettingsViewModel.z0(lVar, obj);
            }
        });
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.mSpecs = ioTDevice != null ? ioTDevice.getSpecs() : null;
        this.startPosition = -1;
        this.isSupportFirmwareMediatorLiveData = kotlin.b.b(new PowerStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2(this));
        this.isSupportFirmware = L0();
        this.fwVersionMediatorLiveData = kotlin.b.b(new PowerStripSettingsViewModel$fwVersionMediatorLiveData$2(this));
        this.fwVersion = F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(PowerStripSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.V().setValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final MediatorLiveData<String> F0() {
        return (MediatorLiveData) this.fwVersionMediatorLiveData.getValue();
    }

    private final IoTCommonFeatureRepository H0() {
        return (IoTCommonFeatureRepository) this.mFeatureRepository.getValue(this, f40794x1[1]);
    }

    private final PowerStripRepository J0() {
        return (PowerStripRepository) this.mParentPowerStripRepository.getValue(this, f40794x1[0]);
    }

    private final MediatorLiveData<Boolean> L0() {
        return (MediatorLiveData) this.isSupportFirmwareMediatorLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer x0(PowerStripSettingsViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.startPosition != -1) {
            List list2 = list;
            if (!(list2 == null || list2.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                    if (z.k(baseALIoTDevice, this$0.startPosition)) {
                        return Integer.valueOf(z.e(baseALIoTDevice));
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String y0(PowerStripSettingsViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String string = this$0.getApplication().getString(R.string.plug);
        kotlin.jvm.internal.j.g(string, "getApplication<Applicati….getString(R.string.plug)");
        if (this$0.startPosition == -1) {
            return string;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return string;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
            if (z.k(baseALIoTDevice, this$0.startPosition)) {
                String strF = com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), baseALIoTDevice);
                kotlin.jvm.internal.j.g(strF, "getDeviceName(getApplication(), device)");
                return strF;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void B(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> value = this.childDeviceListLiveData.getValue();
        if (value != null) {
            if (this.startPosition != -1) {
                Iterator<BaseALIoTDevice> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseALIoTDevice next = it.next();
                    if (z.k(next, this.startPosition)) {
                        arrayList.add(next.getDeviceIdMD5());
                        break;
                    }
                }
            } else {
                Iterator<BaseALIoTDevice> it2 = value.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getDeviceIdMD5());
                }
            }
        }
        ze0.a aVarL = U().f(arrayList).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.j
            @Override // df0.a
            public final void run() {
                PowerStripSettingsViewModel.A0(this.f40824a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel$abandonDeviceUserRole$3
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
                if (th2 instanceof CloudException) {
                    this.this$0.V().setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.V().setValue(new zy.n(1, null));
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.k
            @Override // df0.g
            public final void accept(Object obj) {
                PowerStripSettingsViewModel.B0(lVar, obj);
            }
        }).C();
    }

    public final LiveData<List<BaseALIoTDevice>> D0() {
        return this.childDeviceListLiveData;
    }

    public final int E0(int minutes) {
        return com.tplink.libbaseui.base.utils.z.c(minutes, this.isSupportDeviceLocalTime, this.deviceRegion);
    }

    public final void G0() {
        H0().M0().L0();
    }

    public final MediatorLiveData<LedInfoBean> I0() {
        return this.mLedInfoLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<Integer> K() {
        LiveData<Integer> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripSettingsViewModel.x0(this.f40826a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…   return@map 0\n        }");
        return map;
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final int getStartPosition() {
        return this.startPosition;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return y.o(EnumIoTAvatarType.fromString(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, this.mSpecs);
    }

    public final void M0(int i11) {
        this.startPosition = i11;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        Object next;
        if (!getIsDeviceUser()) {
            J0().getDeviceRunningInfo().L0();
            List<BaseALIoTDevice> value = J0().G1().getValue();
            if (value != null) {
                int size = value.size();
                for (int i11 = 1; i11 < size; i11++) {
                    ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(value.get(i11).getDeviceIdMD5(), PowerStripRepository.class)).getDeviceRunningInfo().L0();
                }
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(value);
                if (baseALIoTDevice != null) {
                    ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), PowerStripRepository.class)).getDeviceRunningInfoWithRealTimeInfo().L0();
                    return;
                }
                return;
            }
            return;
        }
        List<BaseALIoTDevice> value2 = this.childDeviceListLiveData.getValue();
        String deviceIdMD5 = null;
        if (value2 != null) {
            Iterator<T> it = value2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (z.k((BaseALIoTDevice) next, this.startPosition)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseALIoTDevice baseALIoTDevice2 = (BaseALIoTDevice) next;
            if (baseALIoTDevice2 != null) {
                deviceIdMD5 = baseALIoTDevice2.getDeviceIdMD5();
            }
        }
        if (deviceIdMD5 != null) {
            ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).getDeviceRunningInfoWithRealTimeInfo().L0();
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        J0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = J0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "mParentPowerStripRepository.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<String> R() {
        return this.fwVersion;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<String> Z() {
        LiveData<String> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.m
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripSettingsViewModel.y0(this.f40827a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…       nickname\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<Boolean> j0() {
        return this.isSupportFirmware;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
    }
}
