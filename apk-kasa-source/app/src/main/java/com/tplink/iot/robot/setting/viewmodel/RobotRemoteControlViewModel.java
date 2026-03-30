package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanWhileMoving;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DirectionAwayStationTimeParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotSwitchCleanParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotRemoteControlViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u0001:\u0001iB\u0017\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010&\u001a\u00020!¢\u0006\u0004\bf\u0010gJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0014J\u0006\u0010\u000f\u001a\u00020\u0002J\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010 \u001a\u00020\u0002R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002040'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010*R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120(078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(078\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R#\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120(078\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0002078\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010;R#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(078\u0006¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\bG\u0010;R\u001d\u0010K\u001a\b\u0012\u0004\u0012\u000204078\u0006¢\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010;R\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020L078\u0006¢\u0006\f\n\u0004\bM\u00109\u001a\u0004\bN\u0010;R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010V\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR)\u0010a\u001a\u0010\u0012\f\u0012\n ]*\u0004\u0018\u00010\u00020\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\bM\u0010`R!\u0010c\u001a\b\u0012\u0004\u0012\u00020\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010_\u001a\u0004\bI\u0010;¨\u0006j"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotRemoteControlViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "", "L2", "Lze0/q;", "Lcom/tplink/libtdp/bean/TDPIoTDevice;", "T2", "", "deviceIdMD5", "j2", "Lpf0/j;", "e2", "Z2", "i3", "onCleared", "J2", "B2", "S2", "", "direction", "d2", "h3", "E2", "m2", "c3", "N2", DefaultStatesBean.KEY_STATE, "U2", "o2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState$RobotOperation;", "operation", "M2", "K2", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "p0", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "getRobotDeviceContext", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "robotDeviceContext", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "b1", "Landroidx/lifecycle/MutableLiveData;", "_actionResultLiveData", "i1", "_stopCleanResultLiveData", "p1", "_startSpotCleaningResultLiveData", "v1", "_recallResultLiveData", "x1", "_cleanWhileMovingLiveData", "", "y1", "_leaveDockTimeLiveData", "Landroidx/lifecycle/LiveData;", "M1", "Landroidx/lifecycle/LiveData;", "n2", "()Landroidx/lifecycle/LiveData;", "actionResultLiveData", "V1", "A2", "stopCleanResultLiveData", "b2", "z2", "startSpotCleaningResultLiveData", "i2", "y2", "recallResultLiveData", "p2", "t2", "cleanWhileMovingLiveData", "v2", "w2", "leaveDockTimeLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "x2", "u2", "globalCleanConfigLiveData", "Ljava/lang/Integer;", "mWaitingDirection", "V2", "mExecutingDirection", "p3", "Z", "mDirectionControlTiming", "Lio/reactivex/disposables/b;", "v3", "Lio/reactivex/disposables/b;", "mDirectionDisposable", "m4", "mDirectionTimerDisposable", "kotlin.jvm.PlatformType", "n4", "Lpf0/f;", "()Landroidx/lifecycle/MutableLiveData;", "mHttpsTMPAvailableLiveData", "o4", "httpsTMPAvailableLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "p4", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRemoteControlViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final LiveData<p20.a<Integer>> actionResultLiveData;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final LiveData<p20.a<Boolean>> stopCleanResultLiveData;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private Integer mExecutingDirection;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> _actionResultLiveData;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> startSpotCleaningResultLiveData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> _stopCleanResultLiveData;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> recallResultLiveData;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDirectionTimerDisposable;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHttpsTMPAvailableLiveData;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f httpsTMPAvailableLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext robotDeviceContext;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> _startSpotCleaningResultLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> cleanWhileMovingLiveData;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private boolean mDirectionControlTiming;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _recallResultLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Long> leaveDockTimeLiveData;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDirectionDisposable;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> _cleanWhileMovingLiveData;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RobotCleanConfig> globalCleanConfigLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> _leaveDockTimeLiveData;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private Integer mWaitingDirection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotRemoteControlViewModel(Application application, TPRobotDeviceContext robotDeviceContext) {
        super(application, robotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(robotDeviceContext, "robotDeviceContext");
        this.robotDeviceContext = robotDeviceContext;
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this._actionResultLiveData = mutableLiveData;
        MutableLiveData<p20.a<Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this._stopCleanResultLiveData = mutableLiveData2;
        MutableLiveData<p20.a<Integer>> mutableLiveData3 = new MutableLiveData<>();
        this._startSpotCleaningResultLiveData = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._recallResultLiveData = mutableLiveData4;
        MutableLiveData<p20.a<Boolean>> mutableLiveData5 = new MutableLiveData<>();
        this._cleanWhileMovingLiveData = mutableLiveData5;
        MutableLiveData<Long> mutableLiveData6 = new MutableLiveData<>();
        this._leaveDockTimeLiveData = mutableLiveData6;
        this.actionResultLiveData = mutableLiveData;
        this.stopCleanResultLiveData = mutableLiveData2;
        this.startSpotCleaningResultLiveData = mutableLiveData3;
        this.recallResultLiveData = mutableLiveData4;
        this.cleanWhileMovingLiveData = mutableLiveData5;
        this.leaveDockTimeLiveData = mutableLiveData6;
        this.globalCleanConfigLiveData = w0().p3();
        this.mHttpsTMPAvailableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$mHttpsTMPAvailableLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.valueOf(this.this$0.J2()));
            }
        });
        this.httpsTMPAvailableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$httpsTMPAvailableLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.x2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean L2() {
        return wb0.b.i(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<TDPIoTDevice> T2() {
        ALRobotDevice ioTDevice = this.robotDeviceContext.getIoTDevice();
        if (ioTDevice != null) {
            String deviceIdMD5 = ioTDevice.getDeviceIdMD5();
            ze0.q<TDPIoTDevice> qVarJ2 = null;
            if (deviceIdMD5 != null) {
                if (!(!ioTDevice.isUserRoleTypeDevice())) {
                    deviceIdMD5 = null;
                }
                if (deviceIdMD5 != null) {
                    qVarJ2 = j2(deviceIdMD5);
                }
            }
            if (qVarJ2 != null) {
                return qVarJ2;
            }
        }
        ze0.q<TDPIoTDevice> qVarH0 = ze0.q.h0(new TDPIoTDevice());
        kotlin.jvm.internal.j.g(qVarH0, "just(TDPIoTDevice())");
        return qVarH0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z2() {
        io.reactivex.disposables.b bVar = this.mDirectionTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q<Long> qVarF1 = ze0.q.f1(300L, TimeUnit.MILLISECONDS);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$startDirectionControlTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar2) {
                invoke2(bVar2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar2) {
                this.this$0.mDirectionControlTiming = true;
            }
        };
        this.mDirectionTimerDisposable = qVarF1.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.j2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.a3(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.k2
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.b3(this.f48564a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDirectionControlTiming = false;
        this$0.e2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e2() {
        pf0.j jVar;
        Integer num = this.mWaitingDirection;
        if (num != null) {
            final int iIntValue = num.intValue();
            ze0.q qVarH0 = ze0.q.h0(Boolean.TRUE);
            final yf0.l<Boolean, Boolean> lVar = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doDirectionControl$1$1
                {
                    super(1);
                }

                @Override // yf0.l
                public final Boolean invoke(Boolean it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return Boolean.valueOf(this.this$0.mExecutingDirection == null && !this.this$0.mDirectionControlTiming);
                }
            };
            ze0.q qVarN = qVarH0.N(new df0.n() { // from class: com.tplink.iot.robot.setting.viewmodel.t1
                @Override // df0.n
                public final boolean test(Object obj) {
                    return RobotRemoteControlViewModel.f2(lVar, obj);
                }
            });
            final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar2 = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doDirectionControl$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Boolean> invoke(Boolean it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    this.this$0.mExecutingDirection = Integer.valueOf(iIntValue);
                    this.this$0.mWaitingDirection = null;
                    this.this$0.Z2();
                    return this.this$0.w0().R2(iIntValue);
                }
            };
            ze0.q qVarP = qVarN.P(new df0.l() { // from class: com.tplink.iot.robot.setting.viewmodel.e2
                @Override // df0.l
                public final Object apply(Object obj) {
                    return RobotRemoteControlViewModel.g2(lVar2, obj);
                }
            });
            final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doDirectionControl$1$3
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
                    this.this$0.mExecutingDirection = null;
                    this.this$0.e2();
                }
            };
            ze0.q qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.p2
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotRemoteControlViewModel.h2(lVar3, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doDirectionControl$1$4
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
                    this.this$0.i3();
                    this.this$0.mExecutingDirection = null;
                    this.this$0.e2();
                    this.this$0._actionResultLiveData.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
                }
            };
            this.mDirectionDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.q2
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotRemoteControlViewModel.i2(lVar4, obj);
                }
            }).L0();
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            h3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t g2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i3() {
        io.reactivex.disposables.b bVar = this.mDirectionTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.mDirectionTimerDisposable = null;
        this.mDirectionControlTiming = false;
    }

    private final ze0.q<TDPIoTDevice> j2(String deviceIdMD5) {
        ze0.q<i80.b> qVarI3 = getTPIoTClientManager().i3(AppContext.f64084c, 6, deviceIdMD5);
        final RobotRemoteControlViewModel$doSendTDPBroadcast$1 robotRemoteControlViewModel$doSendTDPBroadcast$1 = new yf0.l<i80.b, TDPIoTDevice>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doSendTDPBroadcast$1
            @Override // yf0.l
            public final TDPIoTDevice invoke(i80.b tdpConnectResult) {
                BaseALIoTDevice ioTDevice;
                TPDiscoverDevice tDPDevice;
                TDPIoTDevice tdpIoTDevice;
                kotlin.jvm.internal.j.h(tdpConnectResult, "tdpConnectResult");
                qb0.a.f("RobotRemoteControlViewModel", "doSendTDPBroadcast: \n tdpConnectResult.isConnected = " + tdpConnectResult.d());
                TPBaseDeviceContext tPBaseDeviceContextC = tdpConnectResult.c();
                if (tPBaseDeviceContextC != null && (ioTDevice = tPBaseDeviceContextC.getIoTDevice()) != null && (tDPDevice = ioTDevice.getTDPDevice()) != null && (tdpIoTDevice = tDPDevice.getTdpIoTDevice()) != null) {
                    if (!tdpConnectResult.d()) {
                        tdpIoTDevice = null;
                    }
                    if (tdpIoTDevice != null) {
                        return tdpIoTDevice;
                    }
                }
                return new TDPIoTDevice();
            }
        };
        ze0.q<R> qVarI0 = qVarI3.i0(new df0.l() { // from class: com.tplink.iot.robot.setting.viewmodel.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRemoteControlViewModel.k2(robotRemoteControlViewModel$doSendTDPBroadcast$1, obj);
            }
        });
        final RobotRemoteControlViewModel$doSendTDPBroadcast$2 robotRemoteControlViewModel$doSendTDPBroadcast$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$doSendTDPBroadcast$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("doSendTDPBroadcast failed: \n [");
                sb2.append(th2 != null ? th2.getClass().getSimpleName() : null);
                sb2.append("] \n cause: ");
                sb2.append(th2 != null ? th2.getCause() : null);
                sb2.append(" \n ");
                sb2.append(th2 != null ? th2.getMessage() : null);
                qb0.a.f("RobotRemoteControlViewModel", sb2.toString());
                if (th2 != null) {
                    th2.printStackTrace();
                }
            }
        };
        ze0.q<TDPIoTDevice> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.o2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.l2(robotRemoteControlViewModel$doSendTDPBroadcast$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "tPIoTClientManager.sendT…intStackTrace()\n        }");
        return qVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TDPIoTDevice k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (TDPIoTDevice) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(RobotRemoteControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> x2() {
        return (MutableLiveData) this.mHttpsTMPAvailableLiveData.getValue();
    }

    public final LiveData<p20.a<Boolean>> A2() {
        return this.stopCleanResultLiveData;
    }

    public final void B2() {
        if (!L2()) {
            x2().postValue(Boolean.FALSE);
            return;
        }
        ze0.q qVarH0 = ze0.q.h0(Boolean.TRUE);
        final yf0.l<Boolean, ze0.t<? extends TDPIoTDevice>> lVar = new yf0.l<Boolean, ze0.t<? extends TDPIoTDevice>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$handleNetworkConnectivity$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends TDPIoTDevice> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.T2();
            }
        };
        ze0.q qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.iot.robot.setting.viewmodel.l2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRemoteControlViewModel.C2(lVar, obj);
            }
        });
        final yf0.l<TDPIoTDevice, pf0.j> lVar2 = new yf0.l<TDPIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$handleNetworkConnectivity$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TDPIoTDevice tDPIoTDevice) {
                invoke2(tDPIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TDPIoTDevice tDPIoTDevice) {
                this.this$0.S2();
            }
        };
        qVarP.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.m2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.D2(lVar2, obj);
            }
        }).L0();
    }

    public final void E2() {
        ze0.q<DirectionAwayStationTimeParams> qVarQ3 = w0().Q3(true);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$intoDirectionControlMode$1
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
        ze0.q<DirectionAwayStationTimeParams> qVarA = qVarQ3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.v2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.G2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.w2
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.H2(this.f48625a);
            }
        });
        final yf0.l<DirectionAwayStationTimeParams, pf0.j> lVar2 = new yf0.l<DirectionAwayStationTimeParams, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$intoDirectionControlMode$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DirectionAwayStationTimeParams directionAwayStationTimeParams) {
                invoke2(directionAwayStationTimeParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DirectionAwayStationTimeParams directionAwayStationTimeParams) {
                Integer awayStationTime;
                Number awayStationTime2 = (directionAwayStationTimeParams.getAwayStationTime() == null || ((awayStationTime = directionAwayStationTimeParams.getAwayStationTime()) != null && awayStationTime.intValue() == 0)) ? 4000L : directionAwayStationTimeParams.getAwayStationTime();
                if (awayStationTime2 != null) {
                    this.this$0._leaveDockTimeLiveData.postValue(Long.valueOf(awayStationTime2.longValue()));
                }
            }
        };
        ze0.q<DirectionAwayStationTimeParams> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.u1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.I2(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$intoDirectionControlMode$4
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
                this.this$0._actionResultLiveData.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.v1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.F2(lVar3, obj);
            }
        }).L0();
    }

    public final boolean J2() {
        x80.e eVarH1 = getTPIoTClientManager().H1(this.robotDeviceContext.getDeviceIdMD5());
        if (eVarH1 != null) {
            return eVarH1.p();
        }
        return false;
    }

    public final boolean K2() {
        RobotComponent robotComponent = getIotDeviceContext().getRobotComponent();
        if (robotComponent != null) {
            return robotComponent.isSupportChargePoseClean();
        }
        return false;
    }

    public final void M2(RobotState.RobotOperation operation) {
        kotlin.jvm.internal.j.h(operation, "operation");
        RobotState curRobotState = this.robotDeviceContext.getCurRobotState();
        if (curRobotState != null) {
            curRobotState.operate(operation);
        }
        w0().T1();
    }

    public final void N2() {
        ze0.q<Boolean> qVarI4 = h0().i4(true);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$recall$1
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
                this.this$0.h0().T3(true);
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarI4.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.f2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.O2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.g2
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.P2(this.f48540a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$recall$3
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
                this.this$0.M2(RobotState.RobotOperation.GOTO_CHARGE);
                this.this$0._recallResultLiveData.postValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.h2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.Q2(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$recall$4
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
                this.this$0.h0().T3(false);
                this.this$0._recallResultLiveData.postValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.i2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.R2(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun recall() {\n        d…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void S2() {
        x2().postValue(Boolean.valueOf(J2()));
    }

    public final void U2(final boolean z11) {
        ze0.q<Boolean> qVarI3 = w0().I3(z11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$setCleanWhileMoving$1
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
        ze0.q<Boolean> qVarA = qVarI3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.w1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.V2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.x1
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.W2(this.f48629a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$setCleanWhileMoving$3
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
                this.this$0._cleanWhileMovingLiveData.setValue(new p20.a(Boolean.valueOf(z11)));
                this.this$0._actionResultLiveData.setValue(new p20.a(0));
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.y1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.X2(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$setCleanWhileMoving$4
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
                this.this$0._actionResultLiveData.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
                this.this$0.o2();
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.z1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.Y2(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setCleanWhileMoving(…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void c3() {
        ze0.q<Boolean> qVarZ3 = h0().Z3(new RobotSwitchCleanParams(true, RobotCleanModeType.PoseType.INSTANCE.getValue(), null, true, false, null, null, null, 244, null));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$startSpotCleaning$1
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
                this.this$0.h0().T3(true);
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarZ3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.d3(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.b2
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.e3(this.f48510a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$startSpotCleaning$3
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
                this.this$0.M2(RobotState.RobotOperation.START_CLEAN);
                this.this$0.h0().r4(RobotCleanModeType.PoseType.INSTANCE);
                this.this$0._startSpotCleaningResultLiveData.postValue(new p20.a(0));
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.c2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.f3(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$startSpotCleaning$4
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
                this.this$0.h0().T3(false);
                int iA = g80.u.a(th2);
                RobotRemoteControlViewModel robotRemoteControlViewModel = this.this$0;
                if (iA == -3001 && (robotRemoteControlViewModel.D0().getValue() instanceof StandbyState)) {
                    robotRemoteControlViewModel.M2(RobotState.RobotOperation.GOTO_CHARGE);
                }
                robotRemoteControlViewModel._startSpotCleaningResultLiveData.postValue(new p20.a(Integer.valueOf(iA)));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.g3(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun startSpotCleaning() …ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void d2(int i11) {
        this.mWaitingDirection = Integer.valueOf(i11);
        Integer num = this.mExecutingDirection;
        if (num != null && num.intValue() == i11) {
            return;
        }
        i3();
        e2();
    }

    public final void h3() {
        io.reactivex.disposables.b bVar = this.mDirectionDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.mDirectionDisposable = null;
        this.mExecutingDirection = null;
        i3();
    }

    public final void m2() {
        w0().Q3(false).L0();
    }

    public final LiveData<p20.a<Integer>> n2() {
        return this.actionResultLiveData;
    }

    public final void o2() {
        ze0.q<CleanWhileMoving> qVarB3 = w0().b3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$getCleanWhileMoving$1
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
        ze0.q<CleanWhileMoving> qVarA = qVarB3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.r2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.p2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.s2
            @Override // df0.a
            public final void run() {
                RobotRemoteControlViewModel.q2(this.f48606a);
            }
        });
        final yf0.l<CleanWhileMoving, pf0.j> lVar2 = new yf0.l<CleanWhileMoving, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$getCleanWhileMoving$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CleanWhileMoving cleanWhileMoving) {
                invoke2(cleanWhileMoving);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CleanWhileMoving cleanWhileMoving) {
                this.this$0._cleanWhileMovingLiveData.setValue(new p20.a(Boolean.valueOf(cleanWhileMoving.getSweepWalk())));
                this.this$0._actionResultLiveData.setValue(new p20.a(0));
            }
        };
        df0.g<? super CleanWhileMoving> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.t2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.r2(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel$getCleanWhileMoving$4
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
                this.this$0._actionResultLiveData.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.u2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlViewModel.s2(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun getCleanWhileMoving(…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    @Override // com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        h3();
    }

    public final LiveData<p20.a<Boolean>> t2() {
        return this.cleanWhileMovingLiveData;
    }

    public final LiveData<RobotCleanConfig> u2() {
        return this.globalCleanConfigLiveData;
    }

    public final LiveData<Boolean> v2() {
        return (LiveData) this.httpsTMPAvailableLiveData.getValue();
    }

    public final LiveData<Long> w2() {
        return this.leaveDockTimeLiveData;
    }

    public final LiveData<Boolean> y2() {
        return this.recallResultLiveData;
    }

    public final LiveData<p20.a<Integer>> z2() {
        return this.startSpotCleaningResultLiveData;
    }
}
