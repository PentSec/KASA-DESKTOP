package com.tplink.iot.robot.detail.viewmodel;

import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailViewModel$buildMap$3 extends Lambda implements yf0.l<Throwable, pf0.j> {
    final /* synthetic */ RobotState $oldState;
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$buildMap$3(RobotDetailViewModel robotDetailViewModel, RobotState robotState) {
        super(1);
        this.this$0 = robotDetailViewModel;
        this.$oldState = robotState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RobotDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.r4().postValue(Boolean.FALSE);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        invoke2(th2);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th2) {
        this.this$0.W3().T3(false);
        ze0.a aVarF5 = RobotDetailViewModel.f5(this.this$0, true, false, 2, null);
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        aVarF5.k(new df0.a() { // from class: com.tplink.iot.robot.detail.viewmodel.h2
            @Override // df0.a
            public final void run() {
                RobotDetailViewModel$buildMap$3.b(robotDetailViewModel);
            }
        }).C();
        qb0.a.g("RobotDetailViewModel", th2, "buildMap() failed", new Object[0]);
        int iA = g80.u.a(th2);
        if (iA == -3008) {
            this.this$0.P3().postValue(this.this$0.mApplication.getString(R.string.robot_power_switch_turn_off));
            return;
        }
        if (iA == -3005) {
            this.this$0.P3().postValue(this.this$0.mApplication.getString(R.string.robot_operation_start_clean_failed_upgrading));
            return;
        }
        if (iA == -3003) {
            this.this$0.Q3().postValue(this.this$0.mApplication.getString(R.string.robot_operation_start_clean_failed_emptying));
        } else if (iA != -3001) {
            this.this$0.m4().postValue(Boolean.TRUE);
        } else {
            this.this$0.r6(this.$oldState);
        }
    }
}
