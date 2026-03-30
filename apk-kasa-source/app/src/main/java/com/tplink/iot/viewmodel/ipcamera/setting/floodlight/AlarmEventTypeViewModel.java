package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AlarmEventTypeInfo;
import com.tplink.libtapocameranetwork.model.AlarmType;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlarmEventTypeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004JB\u0010\u000f\u001a\u00020\u00042\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R8\u0010\u001d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00168\u0006¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u001aR\u001c\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b+\u0010,\u0012\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u0006:"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmEventTypeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "homeAwayStatus", "Lpf0/j;", "B", "F", "D", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/AlarmType;", "Lkotlin/collections/ArrayList;", "typeList", "Lkotlin/Function0;", "onSuccess", "onFail", "K", "Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "a", "Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "getMRepository", "()Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "mRepository", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/MutableLiveData;", "setMEventTypeStatusLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "mEventTypeStatusLiveData", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/databinding/ObservableBoolean;", "d", "Landroidx/databinding/ObservableBoolean;", "C", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "e", "z", "errorMessage", "f", "I", "getMHomeAwayStatus$annotations", "()V", "mHomeAwayStatus", "", "g", "Z", "mInHomeMode", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmEventTypeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AlarmSettingRepository mRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<ArrayList<AlarmType>> mEventTypeStatusLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> errorMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mHomeAwayStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mInHomeMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlarmEventTypeViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, AlarmSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB, "create(deviceContext, Al…ngRepository::class.java)");
        this.mRepository = (AlarmSettingRepository) bVarB;
        this.mEventTypeStatusLiveData = new MutableLiveData<>();
        String deviceIdMD5 = deviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "deviceContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.isLoading = new ObservableBoolean();
        this.errorMessage = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(AlarmEventTypeViewModel this$0, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "info");
        if (info.q() == null || info.q().isEmpty()) {
            this$0.F();
        } else {
            this$0.mEventTypeStatusLiveData.postValue(com.tplink.iot.view.ipcamera.preview.mode.a.d(info.q()));
        }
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
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(AlarmEventTypeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(yf0.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(AlarmEventTypeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(ArrayList typeList, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(typeList, "$typeList");
        kotlin.jvm.internal.j.h(info, "info");
        info.B0(com.tplink.iot.view.ipcamera.preview.mode.a.h(typeList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<ArrayList<AlarmType>> A() {
        return this.mEventTypeStatusLiveData;
    }

    public final void B(int i11) {
        this.mHomeAwayStatus = i11;
        this.mInHomeMode = i11 == 1;
        if (i11 == 3) {
            F();
        } else {
            D();
        }
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final void D() {
        z70.o.s(this.mDeviceIdMD5, this.mInHomeMode, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.e
            @Override // h80.b
            public final void a(Object obj) {
                AlarmEventTypeViewModel.E(this.f61073a, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public final void F() {
        ze0.q<AlarmEventTypeInfo> qVarX0 = this.mRepository.x0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel$loadDataFromDeviceNet$1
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
        ze0.q<AlarmEventTypeInfo> qVarH = qVarX0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.k
            @Override // df0.g
            public final void accept(Object obj) {
                AlarmEventTypeViewModel.G(lVar, obj);
            }
        });
        final yf0.l<AlarmEventTypeInfo, pf0.j> lVar2 = new yf0.l<AlarmEventTypeInfo, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel$loadDataFromDeviceNet$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AlarmEventTypeInfo alarmEventTypeInfo) {
                invoke2(alarmEventTypeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AlarmEventTypeInfo alarmEventTypeInfo) {
                this.this$0.A().postValue(alarmEventTypeInfo.getAlarmTypeList());
            }
        };
        ze0.q<AlarmEventTypeInfo> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.l
            @Override // df0.g
            public final void accept(Object obj) {
                AlarmEventTypeViewModel.H(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel$loadDataFromDeviceNet$3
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
                this.this$0.z().postValue(this.this$0.getApplication().getString(R.string.general_failed));
                th2.printStackTrace();
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.m
            @Override // df0.g
            public final void accept(Object obj) {
                AlarmEventTypeViewModel.I(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.n
            @Override // df0.a
            public final void run() {
                AlarmEventTypeViewModel.J(this.f61094a);
            }
        }).L0();
    }

    public final void K(final ArrayList<AlarmType> typeList, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        kotlin.jvm.internal.j.h(typeList, "typeList");
        if (this.mHomeAwayStatus != 3) {
            z70.o.H(this.mDeviceIdMD5, this.mInHomeMode, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.j
                @Override // h80.b
                public final void a(Object obj) {
                    AlarmEventTypeViewModel.O(typeList, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        ze0.a aVarJ1 = this.mRepository.j1(typeList);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel$setAlertEventType$1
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
        ze0.a aVarO = aVarJ1.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.f
            @Override // df0.g
            public final void accept(Object obj) {
                AlarmEventTypeViewModel.P(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel$setAlertEventType$2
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
                this.A().postValue(this.A().getValue());
                th2.printStackTrace();
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.g
            @Override // df0.g
            public final void accept(Object obj) {
                AlarmEventTypeViewModel.L(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.h
            @Override // df0.a
            public final void run() {
                AlarmEventTypeViewModel.M(aVar);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.i
            @Override // df0.a
            public final void run() {
                AlarmEventTypeViewModel.N(this.f61085a);
            }
        }).C();
    }

    public final MutableLiveData<String> z() {
        return this.errorMessage;
    }
}
