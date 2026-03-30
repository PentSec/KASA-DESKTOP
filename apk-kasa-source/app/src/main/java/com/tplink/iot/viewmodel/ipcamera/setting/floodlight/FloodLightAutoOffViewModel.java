package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightAutoOffViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0006\u0010\u0003\u001a\u00020\u0002J2\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006J:\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoOffViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "checked", "Lkotlin/Function0;", "onSuccess", "onFailure", "G", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "B", "Landroidx/lifecycle/MutableLiveData;", "a", "Landroidx/lifecycle/MutableLiveData;", "w", "()Landroidx/lifecycle/MutableLiveData;", "autoOffSwitchChecked", "b", "y", "mAutoOffDurationLiveData", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "z", "()Landroidx/databinding/ObservableBoolean;", "setLoading", "(Landroidx/databinding/ObservableBoolean;)V", "isLoading", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "d", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "getMRepository", "()Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightAutoOffViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> autoOffSwitchChecked;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mAutoOffDurationLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isLoading;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FloodLightSettingRepository mRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightAutoOffViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.autoOffSwitchChecked = new MutableLiveData<>();
        this.mAutoOffDurationLiveData = new MutableLiveData<>();
        this.isLoading = new ObservableBoolean(false);
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB, "create(deviceContext, Fl…ngRepository::class.java)");
        this.mRepository = (FloodLightSettingRepository) bVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(FloodLightAutoOffViewModel this$0, yf0.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.a aVar, FloodLightAutoOffViewModel this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.autoOffSwitchChecked.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(FloodLightAutoOffViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    public final void A() {
        this.autoOffSwitchChecked.setValue(Boolean.valueOf(this.mRepository.h2()));
        if (!kotlin.jvm.internal.j.c(this.autoOffSwitchChecked.getValue(), Boolean.TRUE) || this.mRepository.g2() == null) {
            return;
        }
        this.mAutoOffDurationLiveData.setValue(this.mRepository.g2());
    }

    public final void B(boolean z11, int i11, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        FloodLightConfig mFloodLightConfigCache = this.mRepository.getMFloodLightConfigCache();
        FloodLightConfig floodLightConfigCopy = mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : String.valueOf(i11), (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : null, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : (z11 ? Switch.ON : Switch.OFF).getValue(), (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null);
        final Integer value = this.mAutoOffDurationLiveData.getValue();
        ze0.a aVarE2 = this.mRepository.E2(floodLightConfigCopy);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel$setAutoOffDuration$1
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
        ze0.a aVarO = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.s
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoOffViewModel.C(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel$setAutoOffDuration$2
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
                this.this$0.y().postValue(value);
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.t
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoOffViewModel.D(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.u
            @Override // df0.a
            public final void run() {
                FloodLightAutoOffViewModel.E(aVar);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.v
            @Override // df0.a
            public final void run() {
                FloodLightAutoOffViewModel.F(this.f61112a, aVar2);
            }
        }).C();
    }

    public final void G(final boolean z11, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        FloodLightConfig mFloodLightConfigCache = this.mRepository.getMFloodLightConfigCache();
        FloodLightConfig floodLightConfigCopy = mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : null, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : (z11 ? Switch.ON : Switch.OFF).getValue(), (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : null, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null);
        final Boolean value = this.autoOffSwitchChecked.getValue();
        ze0.a aVarE2 = this.mRepository.E2(floodLightConfigCopy);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel$setAutoOffSwitchOpen$1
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
        ze0.a aVarO = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.o
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoOffViewModel.H(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel$setAutoOffSwitchOpen$2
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
                yf0.a<pf0.j> aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.invoke();
                }
                this.w().postValue(value);
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.p
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoOffViewModel.I(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.q
            @Override // df0.a
            public final void run() {
                FloodLightAutoOffViewModel.J(aVar, this, z11);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.r
            @Override // df0.a
            public final void run() {
                FloodLightAutoOffViewModel.K(this.f61104a);
            }
        }).C();
    }

    public final MutableLiveData<Boolean> w() {
        return this.autoOffSwitchChecked;
    }

    public final MutableLiveData<Integer> y() {
        return this.mAutoOffDurationLiveData;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }
}
