package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FloodLightCapability;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightBrightnessConfigViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007R\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006)"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightBrightnessConfigViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "z", "", FirebaseAnalytics.Param.LEVEL, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "w", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mFLSettingRepository", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "t", "()Landroidx/lifecycle/MutableLiveData;", "brightnessIntensityLevel", "c", "u", "brightnessIntensityMaxLevel", "", "d", "v", "failedMessage", "Landroidx/databinding/ObservableBoolean;", "e", "Landroidx/databinding/ObservableBoolean;", "y", "()Landroidx/databinding/ObservableBoolean;", "setLoading", "(Landroidx/databinding/ObservableBoolean;)V", "isLoading", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightBrightnessConfigViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FloodLightSettingRepository mFLSettingRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> brightnessIntensityLevel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> brightnessIntensityMaxLevel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> failedMessage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightBrightnessConfigViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mFLSettingRepository = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        this.brightnessIntensityLevel = new MutableLiveData<>();
        this.brightnessIntensityMaxLevel = new MutableLiveData<>();
        this.failedMessage = new MutableLiveData<>();
        this.isLoading = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(FloodLightBrightnessConfigViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mFLSettingRepository.f2() != null) {
            this$0.brightnessIntensityLevel.postValue(this$0.mFLSettingRepository.f2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(FloodLightBrightnessConfigViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    public final void A(int i11) {
        FloodLightConfig mFloodLightConfigCache = this.mFLSettingRepository.getMFloodLightConfigCache();
        ze0.a aVarE2 = this.mFLSettingRepository.E2(mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : String.valueOf(i11), (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : null, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : null, (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightBrightnessConfigViewModel$setBrightnessIntensityLevel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.a aVarL = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.n0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightBrightnessConfigViewModel.B(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.o0
            @Override // df0.a
            public final void run() {
                FloodLightBrightnessConfigViewModel.C(this.f61097a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightBrightnessConfigViewModel$setBrightnessIntensityLevel$3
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
                this.this$0.v().postValue(this.this$0.getApplication().getString(R.string.general_failed));
                this.this$0.t().postValue(this.this$0.mFLSettingRepository.f2());
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.p0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightBrightnessConfigViewModel.D(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.q0
            @Override // df0.a
            public final void run() {
                FloodLightBrightnessConfigViewModel.E(this.f61103a);
            }
        }).C();
    }

    public final MutableLiveData<Integer> t() {
        return this.brightnessIntensityLevel;
    }

    public final MutableLiveData<Integer> u() {
        return this.brightnessIntensityMaxLevel;
    }

    public final MutableLiveData<String> v() {
        return this.failedMessage;
    }

    public final FloodLightCapability w() {
        return this.mFLSettingRepository.getMFloodLightCapabilityCache();
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final void z() {
        if (this.mFLSettingRepository.f2() != null) {
            this.brightnessIntensityLevel.postValue(this.mFLSettingRepository.f2());
        }
        String intensityLevelMax = this.mFLSettingRepository.getMFloodLightCapabilityCache().getIntensityLevelMax();
        if (intensityLevelMax == null || intensityLevelMax.length() == 0) {
            return;
        }
        MutableLiveData<Integer> mutableLiveData = this.brightnessIntensityMaxLevel;
        String intensityLevelMax2 = this.mFLSettingRepository.getMFloodLightCapabilityCache().getIntensityLevelMax();
        kotlin.jvm.internal.j.e(intensityLevelMax2);
        mutableLiveData.postValue(Integer.valueOf(Integer.parseInt(intensityLevelMax2)));
    }
}
