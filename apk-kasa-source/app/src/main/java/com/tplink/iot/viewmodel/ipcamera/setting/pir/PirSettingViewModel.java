package com.tplink.iot.viewmodel.ipcamera.setting.pir;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.PirSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.WakeUpConfig;
import com.tplink.libtapocameranetwork.model.WakeUpEnum;
import kotlin.Metadata;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: PirSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001e\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010(\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u001a0\u001a0\u00198\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR%\u0010+\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u001a0\u001a0\u00198\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001eR\u0017\u0010.\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010\u0017R\u0017\u00101\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b/\u0010\u0015\u001a\u0004\b0\u0010\u0017¨\u00068"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/pir/PirSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "Q", "", "sensitivity", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;", "wakeUpConfig", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/libtapocameraapi/repo/PirSettingRepository;", "a", "Lcom/tplink/libtapocameraapi/repo/PirSettingRepository;", "pirRepository", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "kotlin.jvm.PlatformType", "b", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "commonCameraRepository", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "O", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "", "d", "Landroidx/lifecycle/MutableLiveData;", "P", "()Landroidx/lifecycle/MutableLiveData;", "isSetError", "Landroidx/lifecycle/MediatorLiveData;", "e", "Landroidx/lifecycle/MediatorLiveData;", "M", "()Landroidx/lifecycle/MediatorLiveData;", "pirSensitivityLiveData", "f", "N", "supportWakeComponent", "g", "K", "detectionWakeUpLiveData", "i", "J", "detectionWakeUp", "k", "L", "doorbellWakeUp", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PirSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private PirSettingRepository pirRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CommonCameraRepository commonCameraRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isSetError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> pirSensitivityLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> supportWakeComponent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> detectionWakeUpLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean detectionWakeUp;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean doorbellWakeUp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PirSettingViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, PirSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB, "create(deviceContext, Pi…ngRepository::class.java)");
        this.pirRepository = (PirSettingRepository) bVarB;
        this.commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, CommonCameraRepository.class);
        this.isLoading = new ObservableBoolean(false);
        this.isSetError = new MutableLiveData<>();
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.pirSensitivityLiveData = mediatorLiveData;
        Boolean bool = Boolean.FALSE;
        this.supportWakeComponent = new MutableLiveData<>(bool);
        this.detectionWakeUpLiveData = new MutableLiveData<>(bool);
        this.detectionWakeUp = new ObservableBoolean(false);
        this.doorbellWakeUp = new ObservableBoolean(true);
        MutableLiveData<Integer> mutableLiveDataI2 = this.pirRepository.i2();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                PirSettingViewModel.this.M().postValue(num);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataI2, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PirSettingViewModel.C(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(PirSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(PirSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(PirSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void E(WakeUpConfig wakeUpConfig) {
        kotlin.jvm.internal.j.h(wakeUpConfig, "wakeUpConfig");
        q<Boolean> qVarE2 = this.pirRepository.e2(wakeUpConfig);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$changeWakeUpType$1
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
        q<Boolean> qVarH = qVarE2.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.m
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.F(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$changeWakeUpType$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    boolean zC = kotlin.jvm.internal.j.c(this.this$0.pirRepository.getWakeUpConfig().getWakeUpType(), WakeUpEnum.DETECTION.getValue());
                    this.this$0.getDetectionWakeUp().set(zC);
                    this.this$0.getDoorbellWakeUp().set(!zC);
                    this.this$0.K().postValue(Boolean.valueOf(zC));
                }
            }
        };
        q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.b
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.G(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$changeWakeUpType$3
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
                this.this$0.P().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.c
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.H(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.d
            @Override // df0.a
            public final void run() {
                PirSettingViewModel.I(this.f61393a);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final ObservableBoolean getDetectionWakeUp() {
        return this.detectionWakeUp;
    }

    public final MutableLiveData<Boolean> K() {
        return this.detectionWakeUpLiveData;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final ObservableBoolean getDoorbellWakeUp() {
        return this.doorbellWakeUp;
    }

    public final MediatorLiveData<Integer> M() {
        return this.pirSensitivityLiveData;
    }

    public final MutableLiveData<Boolean> N() {
        return this.supportWakeComponent;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final MutableLiveData<Boolean> P() {
        return this.isSetError;
    }

    public final void Q() {
        q<CameraComponent> qVarV1 = this.commonCameraRepository.V1();
        final PirSettingViewModel$loadWakeupConfig$1 pirSettingViewModel$loadWakeupConfig$1 = new PirSettingViewModel$loadWakeupConfig$1(this);
        q<R> qVarP = qVarV1.P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return PirSettingViewModel.R(pirSettingViewModel$loadWakeupConfig$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$loadWakeupConfig$2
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
        q qVarH = qVarP.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.e
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.S(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$loadWakeupConfig$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    boolean zC = kotlin.jvm.internal.j.c(this.this$0.pirRepository.getWakeUpConfig().getWakeUpType(), WakeUpEnum.DETECTION.getValue());
                    this.this$0.getDetectionWakeUp().set(zC);
                    this.this$0.getDoorbellWakeUp().set(!zC);
                    this.this$0.K().postValue(Boolean.valueOf(zC));
                }
            }
        };
        q qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.f
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.T(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$loadWakeupConfig$4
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
                this.this$0.P().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.g
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.U(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.h
            @Override // df0.a
            public final void run() {
                PirSettingViewModel.V(this.f61397a);
            }
        }).L0();
    }

    public final void W(int i11) {
        q<Boolean> qVarS2 = this.pirRepository.s2(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$setPirSensitivity$1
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
        q<Boolean> qVarH = qVarS2.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.i
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.Z(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$setPirSensitivity$2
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
                this.this$0.P().postValue(Boolean.TRUE);
            }
        };
        qVarH.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.j
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingViewModel.X(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.k
            @Override // df0.a
            public final void run() {
                PirSettingViewModel.Y(this.f61400a);
            }
        }).L0();
    }
}
