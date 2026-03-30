package com.tplink.iot.debug.device;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.DeviceTimeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 d2\u00020\u0001:\u0001dB\u0017\u0012\u0006\u0010`\u001a\u00020_\u0012\u0006\u0010a\u001a\u00020$¢\u0006\u0004\bb\u0010cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0004J\u001e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0004J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001eJ\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 J\u0006\u0010#\u001a\u00020\u0004R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020:058\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R'\u0010?\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010>\u0018\u00010=028\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u0010AR\u0017\u0010B\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\u0017\u0010E\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bE\u0010DR\u0017\u0010G\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006058\u0006¢\u0006\f\n\u0004\bK\u00107\u001a\u0004\bL\u00109R\u0017\u0010N\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bN\u0010PR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060Q8\u0006¢\u0006\f\n\u0004\bV\u0010S\u001a\u0004\bW\u0010UR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060Q8\u0006¢\u0006\f\n\u0004\bX\u0010S\u001a\u0004\bY\u0010UR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060Q8\u0006¢\u0006\f\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010UR\u0011\u0010^\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006e"}, d2 = {"Lcom/tplink/iot/debug/device/DeviceDebugViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "status", "Lpf0/j;", "processFwDownloadStatus", "", "url", "Lze0/a;", "sendDownloadFwCmd", "", "initCheck", "startDownload", "stopDownload", "serverType", "setServerInfo", "getServerInfo", AppMeasurementSdk.ConditionalUserProperty.NAME, "psd", "keyType", "setWirelessInfo", "getDeviceTime", "", "Lcom/tplink/libtapoiotnetwork/bean/common/result/ComponentBean;", "getDeviceComponents", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "getThingModel", "Lcom/tplink/iot/debug/device/HomeKitInfo;", "homeKitInfo", "setHomeKitInfo", "Lze0/q;", "getHomeKitInfo", "Lcom/tplink/iot/debug/device/Sub1gSetInfoParams;", "params", "setSub1gSetInfo", AbstractDevice.getDeviceInfo, "Lcom/tplink/libtapoiotnetwork/ThingContext;", "mThingContext", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "Lcom/tplink/iot/debug/device/DeviceDebugRepository;", "mDebugRepository", "Lcom/tplink/iot/debug/device/DeviceDebugRepository;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Lio/reactivex/disposables/b;", "mDownloadDisposable", "Lio/reactivex/disposables/b;", "Landroidx/lifecycle/MutableLiveData;", "mFwStatusLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "fwStatusLiveData", "Landroidx/lifecycle/LiveData;", "getFwStatusLiveData", "()Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/DeviceTimeInfo;", "deviceTimeLiveData", "getDeviceTimeLiveData", "Lp20/a;", "", "requestEvent", "getRequestEvent", "()Landroidx/lifecycle/MutableLiveData;", "isHttpTMPAvailable", "Z", "()Z", "isBLETMPAvailable", "Landroidx/databinding/ObservableInt;", "deviceEnvPos", "Landroidx/databinding/ObservableInt;", "getDeviceEnvPos", "()Landroidx/databinding/ObservableInt;", "serverTypeLiveData", "getServerTypeLiveData", "Landroidx/databinding/ObservableBoolean;", "isHomeKitInfoVisible", "Landroidx/databinding/ObservableBoolean;", "()Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableField;", "mfiTokenUuid", "Landroidx/databinding/ObservableField;", "getMfiTokenUuid", "()Landroidx/databinding/ObservableField;", "mfiTokenToken", "getMfiTokenToken", "mfiSetupId", "getMfiSetupId", "mfiSetupCode", "getMfiSetupCode", "getDeviceEnv", "()Ljava/lang/String;", "deviceEnv", "Landroid/app/Application;", "application", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Companion", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceDebugViewModel extends AndroidViewModel {
    public static final List<String> DeviceEnvironments = kotlin.collections.r.l("uat", "uat2", "uat3", "uat4", "uat5", "uat6", "dev", "dist");
    private final BaseALIoTDevice baseALIoTDevice;
    private final ObservableInt deviceEnvPos;
    private final LiveData<DeviceTimeInfo> deviceTimeLiveData;
    private final LiveData<FwDownloadStatus> fwStatusLiveData;
    private final boolean isBLETMPAvailable;
    private final ObservableBoolean isHomeKitInfoVisible;
    private final boolean isHttpTMPAvailable;
    private final DeviceDebugRepository mDebugRepository;
    private io.reactivex.disposables.b mDownloadDisposable;
    private final MutableLiveData<FwDownloadStatus> mFwStatusLiveData;
    private final ThingContext mThingContext;
    private final ObservableField<String> mfiSetupCode;
    private final ObservableField<String> mfiSetupId;
    private final ObservableField<String> mfiTokenToken;
    private final ObservableField<String> mfiTokenUuid;
    private final MutableLiveData<p20.a<Integer>> requestEvent;
    private final LiveData<String> serverTypeLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDebugViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mThingContext = iotDeviceContext;
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, DeviceDebugRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…ugRepository::class.java)");
        DeviceDebugRepository deviceDebugRepository = (DeviceDebugRepository) bVarC;
        this.mDebugRepository = deviceDebugRepository;
        this.baseALIoTDevice = iotDeviceContext.getIoTDevice();
        MutableLiveData<FwDownloadStatus> mutableLiveData = new MutableLiveData<>();
        this.mFwStatusLiveData = mutableLiveData;
        this.fwStatusLiveData = mutableLiveData;
        LiveData<DeviceTimeInfo> deviceTimeInfoLiveData = deviceDebugRepository.getDeviceTimeInfoLiveData();
        kotlin.jvm.internal.j.g(deviceTimeInfoLiveData, "mDebugRepository.deviceTimeInfoLiveData");
        this.deviceTimeLiveData = deviceTimeInfoLiveData;
        this.requestEvent = new MutableLiveData<>();
        this.isHttpTMPAvailable = deviceDebugRepository.isHttpTMPAvailable();
        this.isBLETMPAvailable = deviceDebugRepository.isBLETMPAvailable();
        this.deviceEnvPos = new ObservableInt(0);
        this.serverTypeLiveData = deviceDebugRepository.getServerTypeLiveData();
        this.isHomeKitInfoVisible = new ObservableBoolean(false);
        this.mfiTokenUuid = new ObservableField<>();
        this.mfiTokenToken = new ObservableField<>();
        this.mfiSetupId = new ObservableField<>();
        this.mfiSetupCode = new ObservableField<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void processFwDownloadStatus(final FwDownloadStatus fwDownloadStatus) {
        this.mFwStatusLiveData.postValue(fwDownloadStatus);
        if (fwDownloadStatus.getErrorCode() == 5) {
            if (fwDownloadStatus.getInstallTime() <= 0) {
                fwDownloadStatus.setErrorCode(6);
                this.mFwStatusLiveData.postValue(fwDownloadStatus);
            } else {
                ze0.q<Long> qVarF1 = ze0.q.f1(fwDownloadStatus.getInstallTime(), TimeUnit.SECONDS);
                final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugViewModel.processFwDownloadStatus.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        fwDownloadStatus.setErrorCode(6);
                        this.mFwStatusLiveData.postValue(fwDownloadStatus);
                    }
                };
                qVarF1.M0(new df0.g() { // from class: com.tplink.iot.debug.device.w0
                    @Override // df0.g
                    public final void accept(Object obj) {
                        DeviceDebugViewModel.processFwDownloadStatus$lambda$2(lVar, obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processFwDownloadStatus$lambda$2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDownload$lambda$0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDownload$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.baseALIoTDevice;
    }

    public final List<ComponentBean> getDeviceComponents() {
        LocalIoTBaseDevice localIoTDevice;
        ALIoTDevice ioTDevice = this.mThingContext.getIoTDevice();
        List<ComponentBean> components = (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) ? null : localIoTDevice.getComponents();
        return components == null ? kotlin.collections.r.i() : components;
    }

    public final String getDeviceEnv() {
        return DeviceEnvironments.get(this.deviceEnvPos.get());
    }

    public final ObservableInt getDeviceEnvPos() {
        return this.deviceEnvPos;
    }

    public final void getDeviceInfo() {
        this.mDebugRepository.getDeviceInfo().k(RxJavaTransformersKt.i(this.requestEvent)).L0();
    }

    public final void getDeviceTime() {
        this.mDebugRepository.getDeviceTime().k(RxJavaTransformersKt.i(this.requestEvent)).L0();
    }

    public final LiveData<DeviceTimeInfo> getDeviceTimeLiveData() {
        return this.deviceTimeLiveData;
    }

    public final LiveData<FwDownloadStatus> getFwStatusLiveData() {
        return this.fwStatusLiveData;
    }

    public final ze0.q<HomeKitInfo> getHomeKitInfo() {
        ze0.q qVarK = this.mDebugRepository.getHomeKitInfo().k(RxJavaTransformersKt.i(this.requestEvent));
        kotlin.jvm.internal.j.g(qVarK, "mDebugRepository\n       …ransformer(requestEvent))");
        return qVarK;
    }

    public final ObservableField<String> getMfiSetupCode() {
        return this.mfiSetupCode;
    }

    public final ObservableField<String> getMfiSetupId() {
        return this.mfiSetupId;
    }

    public final ObservableField<String> getMfiTokenToken() {
        return this.mfiTokenToken;
    }

    public final ObservableField<String> getMfiTokenUuid() {
        return this.mfiTokenUuid;
    }

    public final MutableLiveData<p20.a<Integer>> getRequestEvent() {
        return this.requestEvent;
    }

    public final void getServerInfo() {
        this.mDebugRepository.getServerInfo().k(RxJavaTransformersKt.i(this.requestEvent)).L0();
    }

    public final LiveData<String> getServerTypeLiveData() {
        return this.serverTypeLiveData;
    }

    public final ThingModel getThingModel() {
        return this.mDebugRepository.getThingModel();
    }

    /* JADX INFO: renamed from: isBLETMPAvailable, reason: from getter */
    public final boolean getIsBLETMPAvailable() {
        return this.isBLETMPAvailable;
    }

    /* JADX INFO: renamed from: isHomeKitInfoVisible, reason: from getter */
    public final ObservableBoolean getIsHomeKitInfoVisible() {
        return this.isHomeKitInfoVisible;
    }

    /* JADX INFO: renamed from: isHttpTMPAvailable, reason: from getter */
    public final boolean getIsHttpTMPAvailable() {
        return this.isHttpTMPAvailable;
    }

    public final ze0.a sendDownloadFwCmd(String url) {
        kotlin.jvm.internal.j.h(url, "url");
        return this.mDebugRepository.sendDownloadFwCommand(url);
    }

    public final ze0.a setHomeKitInfo(HomeKitInfo homeKitInfo) {
        kotlin.jvm.internal.j.h(homeKitInfo, "homeKitInfo");
        return this.mDebugRepository.setHomeKitInfo(homeKitInfo);
    }

    public final ze0.a setServerInfo(String serverType) {
        kotlin.jvm.internal.j.h(serverType, "serverType");
        return this.mDebugRepository.setServerInfo(serverType);
    }

    public final void setSub1gSetInfo(Sub1gSetInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        this.mDebugRepository.setSub1gSetInfo(params).f(RxJavaTransformersKt.n(this.requestEvent)).C();
    }

    public final ze0.a setWirelessInfo(String name, String psd, String keyType) {
        kotlin.jvm.internal.j.h(name, "name");
        kotlin.jvm.internal.j.h(psd, "psd");
        kotlin.jvm.internal.j.h(keyType, "keyType");
        return this.mDebugRepository.setWirelessInfo(name, psd, keyType);
    }

    public final void startDownload(final boolean z11) {
        ze0.q<FwDownloadStatus> qVarStartFirmwareDownload = this.mDebugRepository.startFirmwareDownload();
        final yf0.l<FwDownloadStatus, pf0.j> lVar = new yf0.l<FwDownloadStatus, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugViewModel.startDownload.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
                invoke2(fwDownloadStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FwDownloadStatus it) {
                DeviceDebugViewModel deviceDebugViewModel = DeviceDebugViewModel.this;
                kotlin.jvm.internal.j.g(it, "it");
                deviceDebugViewModel.processFwDownloadStatus(it);
            }
        };
        ze0.q<FwDownloadStatus> qVarG = qVarStartFirmwareDownload.G(new df0.g() { // from class: com.tplink.iot.debug.device.u0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugViewModel.startDownload$lambda$0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugViewModel.startDownload.2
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
                DeviceDebugViewModel.this.mFwStatusLiveData.postValue(new FwDownloadStatus(z11 ? 0 : 3));
            }
        };
        this.mDownloadDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.debug.device.v0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugViewModel.startDownload$lambda$1(lVar2, obj);
            }
        }).L0();
    }

    public final void stopDownload() {
        io.reactivex.disposables.b bVar;
        io.reactivex.disposables.b bVar2 = this.mDownloadDisposable;
        boolean z11 = false;
        if (bVar2 != null && !bVar2.isDisposed()) {
            z11 = true;
        }
        if (!z11 || (bVar = this.mDownloadDisposable) == null) {
            return;
        }
        bVar.dispose();
    }
}
