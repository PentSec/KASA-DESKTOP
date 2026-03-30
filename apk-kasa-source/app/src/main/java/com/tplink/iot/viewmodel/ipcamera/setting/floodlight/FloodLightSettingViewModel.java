package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FloodLightCapability;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.Switch;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u00020\u0006H\u0014R\u001c\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u0017\u0010$\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u0017\u0010'\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\u0017R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u001dR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u001dR\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u0006;"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "it", "", "y", "Lpf0/j;", "M", "H", "N", "", "triggerDuration", "O", "onCleared", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mFloodLightRepository", "Landroidx/databinding/ObservableBoolean;", "b", "Landroidx/databinding/ObservableBoolean;", "D", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "B", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", "d", "F", "isSupportBrightnessSetting", "e", "G", "isSupportFloodLightAutoOff", "f", ExifInterface.LONGITUDE_EAST, "isSupportAutoTriggerSetting", "g", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "autoTriggerDurationLiveData", "i", "z", "autoOffDurationLiveData", "k", "C", "lightScheduleEnabledLiveData", "Lio/reactivex/disposables/a;", "o", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FloodLightSettingRepository mFloodLightRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> errorMessage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBrightnessSetting;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportFloodLightAutoOff;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportAutoTriggerSetting;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> autoTriggerDurationLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> autoOffDurationLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> lightScheduleEnabledLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mCompositeDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightSettingViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mFloodLightRepository = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        this.isLoading = new ObservableBoolean(false);
        this.errorMessage = new MutableLiveData<>();
        this.isSupportBrightnessSetting = new ObservableBoolean(true);
        this.isSupportFloodLightAutoOff = new ObservableBoolean(true);
        this.isSupportAutoTriggerSetting = new ObservableBoolean(true);
        this.autoTriggerDurationLiveData = new MutableLiveData<>();
        this.autoOffDurationLiveData = new MutableLiveData<>();
        this.lightScheduleEnabledLiveData = new MutableLiveData<>();
        this.mCompositeDisposable = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(FloodLightSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void M() {
        FloodLightCapability mFloodLightCapabilityCache = this.mFloodLightRepository.getMFloodLightCapabilityCache();
        String intensityLevelMax = mFloodLightCapabilityCache.getIntensityLevelMax();
        if (!(intensityLevelMax == null || intensityLevelMax.length() == 0)) {
            this.isSupportBrightnessSetting.set(true);
        }
        String manualDurationMax = mFloodLightCapabilityCache.getManualDurationMax();
        if (!(manualDurationMax == null || manualDurationMax.length() == 0)) {
            this.isSupportFloodLightAutoOff.set(true);
        }
        String triggerDurationMax = mFloodLightCapabilityCache.getTriggerDurationMax();
        if (!(triggerDurationMax == null || triggerDurationMax.length() == 0)) {
            this.isSupportAutoTriggerSetting.set(true);
        }
        N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(FloodLightSettingViewModel this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.autoTriggerDurationLiveData.postValue(String.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(FloodLightSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String y(FloodLightConfig it) {
        String strC;
        String manualDuration = it.getManualDuration();
        if (manualDuration == null || manualDuration.length() == 0) {
            return "Off";
        }
        if (Integer.parseInt(it.getManualDuration()) < 60) {
            strC = com.tplink.libbaseui.base.utils.q.c(R.string.time_second_abbr, Integer.valueOf(Integer.parseInt(it.getManualDuration())));
            kotlin.jvm.internal.j.g(strC, "getString(\n             …ion.toInt()\n            )");
        } else {
            strC = com.tplink.libbaseui.base.utils.q.c(R.string.time_min, Integer.valueOf(Integer.parseInt(it.getManualDuration()) / 60));
            kotlin.jvm.internal.j.g(strC, "getString(R.string.time_…ualDuration.toInt() / 60)");
        }
        if (!kotlin.jvm.internal.j.c(it.getAutoOffEnabled(), Switch.OFF.getValue())) {
            return strC;
        }
        String strB = com.tplink.libbaseui.base.utils.q.b(R.string.status_off);
        kotlin.jvm.internal.j.g(strB, "getString(R.string.status_off)");
        return strB;
    }

    public final MutableLiveData<String> A() {
        return this.autoTriggerDurationLiveData;
    }

    public final MutableLiveData<String> B() {
        return this.errorMessage;
    }

    public final MutableLiveData<String> C() {
        return this.lightScheduleEnabledLiveData;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final ObservableBoolean getIsSupportAutoTriggerSetting() {
        return this.isSupportAutoTriggerSetting;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ObservableBoolean getIsSupportBrightnessSetting() {
        return this.isSupportBrightnessSetting;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final ObservableBoolean getIsSupportFloodLightAutoOff() {
        return this.isSupportFloodLightAutoOff;
    }

    public final void H() {
        M();
        ze0.q<FloodLightCapability> qVarM2 = this.mFloodLightRepository.m2();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel$loadData$disposable$1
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
        ze0.q<FloodLightCapability> qVarA = qVarM2.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.z0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingViewModel.I(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.a1
            @Override // df0.a
            public final void run() {
                FloodLightSettingViewModel.J(this.f61064a);
            }
        });
        final yf0.l<FloodLightCapability, pf0.j> lVar2 = new yf0.l<FloodLightCapability, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel$loadData$disposable$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightCapability floodLightCapability) {
                invoke2(floodLightCapability);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightCapability floodLightCapability) {
                String intensityLevelMax = floodLightCapability.getIntensityLevelMax();
                if (!(intensityLevelMax == null || intensityLevelMax.length() == 0)) {
                    this.this$0.getIsSupportBrightnessSetting().set(true);
                }
                String manualDurationMax = floodLightCapability.getManualDurationMax();
                if (!(manualDurationMax == null || manualDurationMax.length() == 0)) {
                    this.this$0.getIsSupportFloodLightAutoOff().set(true);
                }
                String triggerDurationMax = floodLightCapability.getTriggerDurationMax();
                if (triggerDurationMax == null || triggerDurationMax.length() == 0) {
                    return;
                }
                this.this$0.getIsSupportAutoTriggerSetting().set(true);
            }
        };
        io.reactivex.disposables.b bVarM0 = qVarA.M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.b1
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingViewModel.K(lVar2, obj);
            }
        });
        ze0.q<FloodLightConfig> qVarI2 = this.mFloodLightRepository.i2();
        final yf0.l<FloodLightConfig, pf0.j> lVar3 = new yf0.l<FloodLightConfig, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel$loadData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightConfig floodLightConfig) {
                invoke2(floodLightConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightConfig it) {
                this.this$0.C().postValue(it.getLightScheduleEnabled());
                this.this$0.A().postValue(it.getTriggerDuration());
                FloodLightSettingViewModel floodLightSettingViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                this.this$0.z().postValue(floodLightSettingViewModel.y(it));
            }
        };
        qVarI2.M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.c1
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingViewModel.L(lVar3, obj);
            }
        });
        this.mCompositeDisposable.c(bVarM0);
    }

    public final void N() {
        FloodLightConfig mFloodLightConfigCache = this.mFloodLightRepository.getMFloodLightConfigCache();
        if (mFloodLightConfigCache != null) {
            this.lightScheduleEnabledLiveData.postValue(mFloodLightConfigCache.getLightScheduleEnabled());
            this.autoOffDurationLiveData.postValue(y(mFloodLightConfigCache));
        }
    }

    public final void O(final int i11) {
        FloodLightConfig mFloodLightConfigCache = this.mFloodLightRepository.getMFloodLightConfigCache();
        ze0.a aVarE2 = this.mFloodLightRepository.E2(mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : String.valueOf(i11), (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : null, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : null, (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel$setAutoLightDuration$1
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
        ze0.a aVarO = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.d1
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingViewModel.P(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel$setAutoLightDuration$2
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
                this.this$0.B().postValue(this.this$0.getApplication().getString(R.string.general_failed));
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.e1
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingViewModel.Q(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.f1
            @Override // df0.a
            public final void run() {
                FloodLightSettingViewModel.R(this.f61078a, i11);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.g1
            @Override // df0.a
            public final void run() {
                FloodLightSettingViewModel.S(this.f61082a);
            }
        }).C();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.mCompositeDisposable.e();
    }

    public final MutableLiveData<String> z() {
        return this.autoOffDurationLiveData;
    }
}
