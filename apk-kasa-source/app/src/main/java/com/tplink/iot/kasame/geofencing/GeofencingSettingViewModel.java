package com.tplink.iot.kasame.geofencing;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingSettingViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001c¨\u0006&"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LiveData;", "", "J", "H", "G", "Lzy/n;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "F", "Lpf0/j;", "I", "C", "z", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GeofencingRepository;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GeofencingRepository;", "mGeofencingRepository", "Landroidx/lifecycle/MediatorLiveData;", "c", "Landroidx/lifecycle/MediatorLiveData;", "mGeofencingStatus", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mEnableGeofencingEvent", "e", "mDisableGeofencingEvent", "f", "mAddGeofencingEvent", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SmartRepository mSmartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final GeofencingRepository mGeofencingRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> mGeofencingStatus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mEnableGeofencingEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mDisableGeofencingEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<SmartInfo>> mAddGeofencingEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeofencingSettingViewModel(final Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.mGeofencingStatus = mediatorLiveData;
        this.mEnableGeofencingEvent = new MutableLiveData<>();
        this.mDisableGeofencingEvent = new MutableLiveData<>();
        this.mAddGeofencingEvent = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, SmartRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(accountContext, S…rtRepository::class.java)");
        this.mSmartRepository = (SmartRepository) aVarA;
        s7.a aVarA2 = s7.b.a(aVarG, GeofencingRepository.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(accountContext, G…ngRepository::class.java)");
        GeofencingRepository geofencingRepository = (GeofencingRepository) aVarA2;
        this.mGeofencingRepository = geofencingRepository;
        LiveData liveDataL = geofencingRepository.L();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(java.lang.Boolean r3) {
                /*
                    r2 = this;
                    android.app.Application r0 = r1
                    boolean r0 = com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(r0)
                    if (r0 == 0) goto L15
                    java.lang.String r0 = "enabled"
                    kotlin.jvm.internal.j.g(r3, r0)
                    boolean r3 = r3.booleanValue()
                    if (r3 == 0) goto L15
                    r3 = 1
                    goto L16
                L15:
                    r3 = 0
                L16:
                    if (r3 == 0) goto L2e
                    com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$a r0 = com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager.INSTANCE
                    android.app.Application r1 = r1
                    com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager r0 = r0.a(r1)
                    com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel r1 = r2
                    com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository r1 = com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel.y(r1)
                    java.util.List r1 = r1.C0()
                    r0.u(r1)
                    goto L39
                L2e:
                    com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$a r0 = com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager.INSTANCE
                    android.app.Application r1 = r1
                    com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager r0 = r0.a(r1)
                    r0.A()
                L39:
                    com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel r0 = r2
                    androidx.lifecycle.MediatorLiveData r0 = com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel.w(r0)
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    r0.postValue(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel.AnonymousClass1.invoke2(java.lang.Boolean):void");
            }
        };
        mediatorLiveData.addSource(liveDataL, new Observer() { // from class: com.tplink.iot.kasame.geofencing.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSettingViewModel.t(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(GeofencingSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDisableGeofencingEvent.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(GeofencingSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mEnableGeofencingEvent.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void C() {
        this.mEnableGeofencingEvent.postValue(null);
        ze0.a aVarL = this.mGeofencingRepository.G(com.tplink.libbaseui.base.core.h.f64140b).l(new df0.a() { // from class: com.tplink.iot.kasame.geofencing.n
            @Override // df0.a
            public final void run() {
                GeofencingSettingViewModel.D(this.f46102a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel$enableGeofencing$2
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
                this.this$0.mEnableGeofencingEvent.postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasame.geofencing.o
            @Override // df0.g
            public final void accept(Object obj) {
                GeofencingSettingViewModel.E(lVar, obj);
            }
        }).C();
    }

    public final LiveData<zy.n<SmartInfo>> F() {
        return this.mAddGeofencingEvent;
    }

    public final LiveData<Boolean> G() {
        return this.mDisableGeofencingEvent;
    }

    public final LiveData<Boolean> H() {
        return this.mEnableGeofencingEvent;
    }

    public final void I() {
        this.mGeofencingRepository.K(com.tplink.libbaseui.base.core.h.f64140b).C();
    }

    public final LiveData<Boolean> J() {
        return this.mGeofencingStatus;
    }

    public final void z() {
        this.mDisableGeofencingEvent.postValue(null);
        ze0.a aVarL = this.mGeofencingRepository.F(com.tplink.libbaseui.base.core.h.f64140b).l(new df0.a() { // from class: com.tplink.iot.kasame.geofencing.q
            @Override // df0.a
            public final void run() {
                GeofencingSettingViewModel.A(this.f46105a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel$disableGeofencing$2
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
                this.this$0.mDisableGeofencingEvent.postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasame.geofencing.r
            @Override // df0.g
            public final void accept(Object obj) {
                GeofencingSettingViewModel.B(lVar, obj);
            }
        }).C();
    }
}
