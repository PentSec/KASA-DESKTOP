package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotDoNotDisturbModeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0007R\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotDoNotDisturbModeViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "", "status", "", "startTime", "endTime", "Lpf0/j;", "r1", "q1", "", "p0", "Ljava/lang/String;", "deviceRegion", "Landroidx/lifecycle/MutableLiveData;", "b1", "Landroidx/lifecycle/MutableLiveData;", "_saveResultLiveData", "Landroidx/lifecycle/LiveData;", "i1", "Landroidx/lifecycle/LiveData;", "p1", "()Landroidx/lifecycle/LiveData;", "saveResultLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotDoNotDisturbModeViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> _saveResultLiveData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> saveResultLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotDoNotDisturbModeViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._saveResultLiveData = mutableLiveData;
        this.saveResultLiveData = mutableLiveData;
        if (iotDeviceContext.getIoTDevice() == null || iotDeviceContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        RobotBaseDeviceInfo localIoTDevice = iotDeviceContext.getIoTDevice().getLocalIoTDevice();
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo");
        this.deviceRegion = localIoTDevice.getRegion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t1(RobotDoNotDisturbModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<Integer> p1() {
        return this.saveResultLiveData;
    }

    public final void q1() {
        r10.d.H0().d2(getIotDeviceContext().getDeviceIdMD5(), true);
    }

    public final void r1(boolean z11, int i11, int i12) {
        ze0.q<Boolean> qVarS3 = w0().S3(z11, i11, i12);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel$setDoNotDisturb$1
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
        ze0.q<Boolean> qVarA = qVarS3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.i
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDoNotDisturbModeViewModel.s1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.j
            @Override // df0.a
            public final void run() {
                RobotDoNotDisturbModeViewModel.t1(this.f48555a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel$setDoNotDisturb$3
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
                this.this$0._saveResultLiveData.setValue(0);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.k
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDoNotDisturbModeViewModel.u1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel$setDoNotDisturb$4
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
                this.this$0._saveResultLiveData.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : Integer.valueOf(g80.u.a(th2)));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.l
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDoNotDisturbModeViewModel.v1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setDoNotDisturb(stat…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }
}
