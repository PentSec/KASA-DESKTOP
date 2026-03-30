package com.tplink.iot.viewmodel.ipcamera.setting.targettrack;

import android.app.Application;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.TargetTrackRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import uo.z;
import z70.o;
import ze0.q;

/* JADX INFO: compiled from: TargetTrackViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\nH\u0002J \u0010\u0011\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u0002H\u0014J\u0006\u0010\u001f\u001a\u00020\u0002R\u001f\u0010%\u001a\n  *\u0004\u0018\u00010\u000e0\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010(\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0006¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b:\u00100R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f8\u0006¢\u0006\f\n\u0004\b<\u0010.\u001a\u0004\b=\u00100R#\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f8\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b\t\u00100R\"\u0010\u0017\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u000b\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006L"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/targettrack/TargetTrackViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "O", "Q", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "e0", "g0", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/q;", "I", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "", "t", "a0", "subscribedStatus", "X", "", "throwable", ExifInterface.LONGITUDE_WEST, "homeAwayStatus", "Y", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "b0", "N", "d0", "onCleared", ExifInterface.LONGITUDE_EAST, "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "R", "()Ljava/lang/String;", "tag", "b", "getMDeviceIdMD5", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/TargetTrackRepository;", "c", "Lcom/tplink/libtapocameraapi/repo/TargetTrackRepository;", "targetTrackRepository", "d", "Landroidx/lifecycle/MutableLiveData;", "U", "()Landroidx/lifecycle/MutableLiveData;", "targetTrackEnabled", "e", "Z", "isLoading", "Lio/reactivex/disposables/a;", "f", "Lio/reactivex/disposables/a;", "compositeDisposable", "g", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "toast", "i", ExifInterface.LATITUDE_SOUTH, "tapoCareDialogShowEvent", "k", "tapoCareTrialDialogShowEvent", "o", "getHomeAwayStatus", "()I", "setHomeAwayStatus", "(I)V", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TargetTrackViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TargetTrackRepository targetTrackRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> targetTrackEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<String>> toast;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> tapoCareDialogShowEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> tapoCareTrialDialogShowEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TargetTrackViewModel(Application application, TPCameraDeviceContext context) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(context, "context");
        this.tag = TargetTrackViewModel.class.getSimpleName();
        String deviceIdMD5 = context.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "context.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.targetTrackEnabled = new MutableLiveData<>();
        this.isLoading = new MutableLiveData<>();
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.toast = new MutableLiveData<>();
        this.tapoCareDialogShowEvent = new MutableLiveData<>();
        this.tapoCareTrialDialogShowEvent = new MutableLiveData<>();
        this.homeAwayStatus = 3;
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, TargetTrackRepository.class);
        kotlin.jvm.internal.j.g(bVarE, "createCamera(mDeviceIdMD…ckRepository::class.java)");
        this.targetTrackRepository = (TargetTrackRepository) bVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(TargetTrackViewModel this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.setValue(bool);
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

    private final <T> void I(q<T> qVar) {
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$commonSubscribe$1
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
                this.this$0.Z().postValue(Boolean.TRUE);
            }
        };
        q<T> qVarA = qVar.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.a
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.J(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.d
            @Override // df0.a
            public final void run() {
                TargetTrackViewModel.K(this.f61518a);
            }
        });
        final TargetTrackViewModel$commonSubscribe$3 targetTrackViewModel$commonSubscribe$3 = new yf0.l<T, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$commonSubscribe$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t11) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke2(obj);
                return pf0.j.f86523a;
            }
        };
        df0.g<? super T> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.e
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.L(targetTrackViewModel$commonSubscribe$3, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$commonSubscribe$4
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
                qb0.a.f(this.this$0.getTag(), Log.getStackTraceString(th2));
                TargetTrackViewModel targetTrackViewModel = this.this$0;
                targetTrackViewModel.a0(targetTrackViewModel.V(), R.string.general_failed);
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.f
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.M(lVar2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(TargetTrackViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void O() {
        o.s(this.mDeviceIdMD5, this.homeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.g
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackViewModel.P(this.f61521a, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(TargetTrackViewModel this$0, com.tplink.libtpmediaother.database.model.e eVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.targetTrackEnabled.setValue(Boolean.valueOf(eVar.g0()));
    }

    private final void Q() {
        q<Boolean> qVarF = this.targetTrackRepository.F();
        kotlin.jvm.internal.j.g(qVarF, "targetTrackRepository\n  …       .targetTrackConfig");
        I(qVarF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.toast.setValue(new p20.a<>(getApplication().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(int i11) {
        if (i11 == 1) {
            this.tapoCareTrialDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
            z.m(this.mDeviceIdMD5);
        } else if (i11 == 2) {
            d0(true);
        } else if (i11 != 3) {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
            z.l(this.mDeviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(MutableLiveData<p20.a<String>> mutableLiveData, int i11) {
        mutableLiveData.postValue(new p20.a<>(getApplication().getResources().getString(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(TargetTrackViewModel this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MutableLiveData<Boolean> mutableLiveData = this$0.targetTrackEnabled;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        mutableLiveData.setValue(bool);
    }

    private final void e0(final boolean z11) {
        this.targetTrackEnabled.setValue(Boolean.valueOf(z11));
        o.H(this.mDeviceIdMD5, this.homeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.c
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackViewModel.f0(z11, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(boolean z11, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.q1(z11);
    }

    private final void g0(final boolean z11) {
        q<Boolean> qVarM = this.targetTrackRepository.M(z11);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$switchTargetTrackToDevice$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.U().setValue(Boolean.valueOf(z11));
            }
        };
        q<Boolean> qVarG = qVarM.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.l
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.h0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$switchTargetTrackToDevice$2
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
                this.this$0.U().setValue(Boolean.valueOf(!z11));
            }
        };
        q<Boolean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.b
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.i0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "private fun switchTarget… .commonSubscribe()\n    }");
        I(qVarE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void E() {
        q<Integer> qVarF = m.f(this.mDeviceIdMD5, true, ComponentType.TARGET_TRACK, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.i
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackViewModel.F(this.f61523a, (Boolean) obj);
            }
        });
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$checkSubscribe$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                TargetTrackViewModel targetTrackViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                targetTrackViewModel.X(it.intValue());
            }
        };
        df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.j
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.G(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel$checkSubscribe$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                TargetTrackViewModel targetTrackViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                targetTrackViewModel.W(it);
            }
        };
        this.compositeDisposable.c(qVarF.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.k
            @Override // df0.g
            public final void accept(Object obj) {
                TargetTrackViewModel.H(lVar2, obj);
            }
        }));
    }

    public final void N() {
        if (this.homeAwayStatus == 3) {
            Q();
        } else {
            O();
        }
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final MutableLiveData<p20.a<Boolean>> S() {
        return this.tapoCareDialogShowEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> T() {
        return this.tapoCareTrialDialogShowEvent;
    }

    public final MutableLiveData<Boolean> U() {
        return this.targetTrackEnabled;
    }

    public final MutableLiveData<p20.a<String>> V() {
        return this.toast;
    }

    public final void Y(int i11) {
        this.homeAwayStatus = i11;
        N();
    }

    public final MutableLiveData<Boolean> Z() {
        return this.isLoading;
    }

    public final void b0(LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.j.h(lifecycleOwner, "lifecycleOwner");
        if (this.homeAwayStatus == 3) {
            this.targetTrackRepository.f66181b.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.targettrack.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TargetTrackViewModel.c0(this.f61522a, (Boolean) obj);
                }
            });
        }
    }

    public final void d0(boolean z11) {
        if (this.homeAwayStatus == 3) {
            g0(z11);
        } else {
            e0(z11);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.e();
    }
}
