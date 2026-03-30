package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightOnTimeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\bC\u0010DJ\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006R\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n \u0019*\u0004\u0018\u00010\u001d0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010@\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006E"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightOnTimeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "v", "", "scheduleMode", "", "sunriseOffset", "sunsetOffset", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "u", "startTime", "endTime", "w", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "setDeviceContext", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "deviceContext", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "kotlin.jvm.PlatformType", "b", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mRepository", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "c", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "mCameraSettingRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "d", "Landroidx/lifecycle/MutableLiveData;", "s", "()Landroidx/lifecycle/MutableLiveData;", "setFloodLightConfig", "(Landroidx/lifecycle/MutableLiveData;)V", "floodLightConfig", "e", "t", "setSetFloodLightOnTimeSuccess", "setFloodLightOnTimeSuccess", "Lio/reactivex/disposables/a;", "f", "Lio/reactivex/disposables/a;", "compositeDisposable", "g", "Ljava/lang/String;", "deviceRegion", "i", "mDeviceIdMD5", "k", "I", "HAS_SET_LOCATION_INFO", "o", "Z", "getMHasSetLocationInfo", "()Z", "setMHasSetLocationInfo", "(Z)V", "mHasSetLocationInfo", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightOnTimeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TPCameraDeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FloodLightSettingRepository mRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CameraSettingRepository mCameraSettingRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<FloodLightConfig> floodLightConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> setFloodLightOnTimeSuccess;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int HAS_SET_LOCATION_INFO;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mHasSetLocationInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightOnTimeViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.mRepository = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        this.mCameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.deviceContext.getDeviceIdMD5(), CameraSettingRepository.class);
        this.floodLightConfig = new MutableLiveData<>();
        this.setFloodLightOnTimeSuccess = new MutableLiveData<>();
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.HAS_SET_LOCATION_INFO = 1;
        this.mDeviceIdMD5 = this.deviceContext.getDeviceIdMD5();
        this.mHasSetLocationInfo = this.deviceContext.getIoTDevice().getHasSetLocationInfo() == 1;
        this.deviceRegion = this.mCameraSettingRepository.u0().getZoneId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(FloodLightOnTimeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setFloodLightOnTimeSuccess.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(FloodLightOnTimeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setFloodLightOnTimeSuccess.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A() {
        this.mHasSetLocationInfo = true;
        this.deviceContext.getIoTDevice().getCameraBasicInfo().setHasSetLocationInfo(Integer.valueOf(this.HAS_SET_LOCATION_INFO));
    }

    public final void B(String scheduleMode, int i11, int i12) {
        kotlin.jvm.internal.j.h(scheduleMode, "scheduleMode");
        FloodLightConfig mFloodLightConfigCache = this.mRepository.getMFloodLightConfigCache();
        ze0.a aVarL = this.mRepository.E2(mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : scheduleMode, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : null, (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : String.valueOf(i11), (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : String.valueOf(i12), (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null)).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.r0
            @Override // df0.a
            public final void run() {
                FloodLightOnTimeViewModel.C(this.f61105a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightOnTimeViewModel$setSunriseSunsetMode$2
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
                this.this$0.t().postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.s0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightOnTimeViewModel.D(lVar, obj);
            }
        }).C();
    }

    public final MutableLiveData<FloodLightConfig> s() {
        return this.floodLightConfig;
    }

    public final MutableLiveData<Boolean> t() {
        return this.setFloodLightOnTimeSuccess;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getMHasSetLocationInfo() {
        return this.mHasSetLocationInfo;
    }

    public final void v() {
        this.floodLightConfig.postValue(this.mRepository.getMFloodLightConfigCache());
    }

    public final void w(int i11, int i12) {
        FloodLightConfig mFloodLightConfigCache = this.mRepository.getMFloodLightConfigCache();
        ze0.a aVarL = this.mRepository.E2(mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : "custom", (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : null, (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : String.valueOf(i11), (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : String.valueOf(i12))).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.t0
            @Override // df0.a
            public final void run() {
                FloodLightOnTimeViewModel.y(this.f61109a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightOnTimeViewModel$setCustomMode$2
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
                this.this$0.t().postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.u0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightOnTimeViewModel.z(lVar, obj);
            }
        }).C();
    }
}
