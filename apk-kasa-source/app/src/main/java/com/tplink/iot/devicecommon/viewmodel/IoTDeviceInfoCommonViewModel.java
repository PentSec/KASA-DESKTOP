package com.tplink.iot.devicecommon.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.NetworkInfo;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.Wan;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingsData;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ThirdPartSetupInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: IoTDeviceInfoCommonViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010@\u001a\u00020?\u0012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0014¢\u0006\u0004\bA\u0010BJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011R\u0018\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R'\u0010,\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010%0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001cR\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00105\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0017\u00108\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00101R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00120$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010'R\u0016\u0010>\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "z", "", "H", "Lpf0/j;", "u", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "", "D", "C", "Lcom/tplink/libtapocameranetwork/model/NetworkInfo;", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "F", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/ThirdPartSetupInfo;", "G", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "Lbg0/d;", "t", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "c", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "getMRepository", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "d", "Landroidx/lifecycle/MutableLiveData;", "mLoadInfoEventLiveData", "e", "Landroidx/lifecycle/LiveData;", ExifInterface.LONGITUDE_EAST, "loadInfoEventLiveData", "Landroidx/databinding/ObservableBoolean;", "f", "Landroidx/databinding/ObservableBoolean;", "I", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "g", "K", "isSupportMatterCode", "i", "J", "isSupportHomeKitCode", "k", "mThirdPartSetupInfo", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "o", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "mCameraHubSettingsData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IoTDeviceInfoCommonViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f39238p = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(IoTDeviceInfoCommonViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ThingBaseRepository mRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLoadInfoEventLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> loadInfoEventLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportMatterCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportHomeKitCode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ThirdPartSetupInfo> mThirdPartSetupInfo;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final CameraHubSettingsData mCameraHubSettingsData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IoTDeviceInfoCommonViewModel(Application application, TPBaseDeviceContext<?> mBaseDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(mBaseDeviceContext, "mBaseDeviceContext");
        this.mBaseDeviceContext = mBaseDeviceContext;
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(mBaseDeviceContext);
        String deviceIdMD5 = mBaseDeviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "mBaseDeviceContext.deviceIdMD5");
        this.mRepository = c30.b.k(deviceIdMD5);
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mLoadInfoEventLiveData = mutableLiveData;
        this.loadInfoEventLiveData = mutableLiveData;
        this.isLoading = new ObservableBoolean(false);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.isSupportMatterCode = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.isSupportHomeKitCode = observableBoolean2;
        this.mThirdPartSetupInfo = new MutableLiveData<>();
        this.mCameraHubSettingsData = H() ? z().getSettingsData() : null;
        observableBoolean2.set(so.a.a(mBaseDeviceContext.getDeviceIdMD5(), EnumIoTComponent.HOMEKIT) > 1);
        observableBoolean.set(so.a.a(mBaseDeviceContext.getDeviceIdMD5(), EnumIoTComponent.MATTER) > 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(IoTDeviceInfoCommonViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    private final CameraHubSettingRepository z() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mBaseDeviceContext.getDeviceIdMD5(), CameraHubSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarE, "createCamera(mBaseDevice…ngRepository::class.java)");
        return (CameraHubSettingRepository) bVarE;
    }

    public final String A(ALCameraDevice cameraDevice) {
        CameraHubSettingsData cameraHubSettingsData;
        NetworkConnectInfo networkConnectInfo;
        Wan wan;
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        if (!cameraDevice.isCameraHub() || (cameraHubSettingsData = this.mCameraHubSettingsData) == null || (networkConnectInfo = cameraHubSettingsData.getNetworkConnectInfo()) == null || (wan = networkConnectInfo.getWan()) == null) {
            return null;
        }
        return wan.getIpAddress();
    }

    public final NetworkInfo B(ALCameraDevice cameraDevice) {
        CameraHubSettingsData cameraHubSettingsData;
        NetworkConnectInfo networkConnectInfo;
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        if (!cameraDevice.isCameraHub() || (cameraHubSettingsData = this.mCameraHubSettingsData) == null || (networkConnectInfo = cameraHubSettingsData.getNetworkConnectInfo()) == null) {
            return null;
        }
        return networkConnectInfo.getNetworkInfo();
    }

    public final String C(ALCameraDevice cameraDevice) {
        CameraHubSettingsData cameraHubSettingsData;
        NetworkConnectInfo networkConnectInfo;
        NetworkInfo networkInfo;
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        if (!cameraDevice.isCameraHub() || (cameraHubSettingsData = this.mCameraHubSettingsData) == null || (networkConnectInfo = cameraHubSettingsData.getNetworkConnectInfo()) == null || (networkInfo = networkConnectInfo.getNetworkInfo()) == null) {
            return null;
        }
        return networkInfo.getSsid();
    }

    public final String D(ALCameraDevice cameraDevice) {
        CameraHubSettingsData cameraHubSettingsData;
        Timezone timezone;
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        if (!cameraDevice.isCameraHub() || (cameraHubSettingsData = this.mCameraHubSettingsData) == null || (timezone = cameraHubSettingsData.getTimezone()) == null) {
            return null;
        }
        return timezone.getTimezone();
    }

    public final LiveData<p20.a<Boolean>> E() {
        return this.loadInfoEventLiveData;
    }

    public final void F() {
        if (this.isSupportMatterCode.get() && (this.mRepository instanceof AbstractThingRepository)) {
            String strC = w10.c.C(this.mBaseDeviceContext.getDeviceIdMD5());
            if (!(strC == null || strC.length() == 0)) {
                String strB = w10.c.B(this.mBaseDeviceContext.getDeviceIdMD5());
                if (!(strB == null || strB.length() == 0)) {
                    return;
                }
            }
            ((AbstractThingRepository) this.mRepository).getMatterSetupCode().C();
            return;
        }
        if (this.isSupportHomeKitCode.get() && (this.mRepository instanceof AbstractThingRepository)) {
            String strW = w10.c.w(this.mBaseDeviceContext.getDeviceIdMD5());
            if (!(strW == null || strW.length() == 0)) {
                String strV = w10.c.v(this.mBaseDeviceContext.getDeviceIdMD5());
                if (!(strV == null || strV.length() == 0)) {
                    return;
                }
            }
            ((AbstractThingRepository) this.mRepository).getHomeKitSetupCode().C();
        }
    }

    public final LiveData<ThirdPartSetupInfo> G() {
        if (!(this.mRepository instanceof AbstractThingRepository)) {
            return new MutableLiveData();
        }
        if (this.isSupportMatterCode.get()) {
            LiveData<ThirdPartSetupInfo> matterSetupInfoData = ((AbstractThingRepository) this.mRepository).getMatterSetupInfoData();
            kotlin.jvm.internal.j.g(matterSetupInfoData, "mRepository.matterSetupInfoData");
            return matterSetupInfoData;
        }
        if (!this.isSupportHomeKitCode.get()) {
            return new MutableLiveData();
        }
        LiveData<ThirdPartSetupInfo> homeKitSetupInfoData = ((AbstractThingRepository) this.mRepository).getHomeKitSetupInfoData();
        kotlin.jvm.internal.j.g(homeKitSetupInfoData, "mRepository.homeKitSetupInfoData");
        return homeKitSetupInfoData;
    }

    public final boolean H() {
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        return ioTDevice != null && ioTDevice.isCameraHub();
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final ObservableBoolean getIsSupportHomeKitCode() {
        return this.isSupportHomeKitCode;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final ObservableBoolean getIsSupportMatterCode() {
        return this.isSupportMatterCode;
    }

    public final LiveData<BaseALIoTDevice> t() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f39238p[0]);
    }

    public final void u() {
        if (H()) {
            CameraHubSettingsData cameraHubSettingsData = this.mCameraHubSettingsData;
            if ((cameraHubSettingsData != null ? cameraHubSettingsData.getNetworkConnectInfo() : null) == null) {
                this.isLoading.set(true);
                ze0.q<NetworkConnectInfo> qVarO0 = z().t0().o0(bf0.a.a());
                final yf0.l<NetworkConnectInfo, pf0.j> lVar = new yf0.l<NetworkConnectInfo, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel$getCameraHubInfoIfNeeded$1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(NetworkConnectInfo networkConnectInfo) {
                        invoke2(networkConnectInfo);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(NetworkConnectInfo networkConnectInfo) {
                        CameraHubSettingsData cameraHubSettingsData2 = this.this$0.mCameraHubSettingsData;
                        if (cameraHubSettingsData2 != null) {
                            cameraHubSettingsData2.setNetworkConnectInfo(networkConnectInfo);
                        }
                        this.this$0.mLoadInfoEventLiveData.postValue(new p20.a(Boolean.TRUE));
                    }
                };
                ze0.q<NetworkConnectInfo> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.p
                    @Override // df0.g
                    public final void accept(Object obj) {
                        IoTDeviceInfoCommonViewModel.v(lVar, obj);
                    }
                });
                final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel$getCameraHubInfoIfNeeded$2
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
                        this.this$0.mLoadInfoEventLiveData.postValue(new p20.a(Boolean.FALSE));
                    }
                };
                qVarG.E(new df0.g() { // from class: com.tplink.iot.devicecommon.viewmodel.q
                    @Override // df0.g
                    public final void accept(Object obj) {
                        IoTDeviceInfoCommonViewModel.w(lVar2, obj);
                    }
                }).A(new df0.a() { // from class: com.tplink.iot.devicecommon.viewmodel.r
                    @Override // df0.a
                    public final void run() {
                        IoTDeviceInfoCommonViewModel.y(this.f39278a);
                    }
                }).L0();
            }
        }
    }
}
