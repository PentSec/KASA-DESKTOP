package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ConsumableResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMaintenanceViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotMaintenanceViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "t1", "", "param", "w1", "Landroidx/lifecycle/MutableLiveData;", "", "p0", "Landroidx/lifecycle/MutableLiveData;", "_resultLiveData", "Landroidx/lifecycle/LiveData;", "b1", "Landroidx/lifecycle/LiveData;", "r1", "()Landroidx/lifecycle/LiveData;", "actionResultLiveData", "", "i1", "Lpf0/f;", "s1", "consumableLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMaintenanceViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> actionResultLiveData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f consumableLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _resultLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMaintenanceViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._resultLiveData = mutableLiveData;
        this.actionResultLiveData = mutableLiveData;
        this.consumableLiveData = kotlin.b.b(new RobotMaintenanceViewModel$consumableLiveData$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(RobotMaintenanceViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(RobotMaintenanceViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<Boolean> r1() {
        return this.actionResultLiveData;
    }

    public final LiveData<double[]> s1() {
        return (LiveData) this.consumableLiveData.getValue();
    }

    public final void t1() {
        ze0.q<ConsumableResult> qVarE3 = w0().e3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel$getConsumablesInfo$1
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
        io.reactivex.disposables.b bVarL0 = qVarE3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.s0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMaintenanceViewModel.u1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.t0
            @Override // df0.a
            public final void run() {
                RobotMaintenanceViewModel.v1(this.f48608a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getConsumablesInfo()…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final void w1(String param) {
        kotlin.jvm.internal.j.h(param, "param");
        ze0.q<Boolean> qVarX3 = w0().x3(param);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel$resetConsumablesTime$1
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
        ze0.q<Boolean> qVarA = qVarX3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.u0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMaintenanceViewModel.x1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.v0
            @Override // df0.a
            public final void run() {
                RobotMaintenanceViewModel.y1(this.f48618a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel$resetConsumablesTime$3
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
                this.this$0.t1();
                this.this$0._resultLiveData.postValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.w0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMaintenanceViewModel.z1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel$resetConsumablesTime$4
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
                th2.printStackTrace();
                this.this$0._resultLiveData.postValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.x0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMaintenanceViewModel.A1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun resetConsumablesTime…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }
}
