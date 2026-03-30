package com.tplink.iot.robot.tab;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$showWorkingDataLiveData$2 extends Lambda implements yf0.a<LiveData<Boolean>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$showWorkingDataLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Boolean b(com.tplink.iot.robot.tab.RobotTabDetailViewModel r2, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState r3) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r2, r0)
            boolean r0 = r3 instanceof com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState
            r1 = 0
            if (r0 != 0) goto L2d
            boolean r0 = r3 instanceof com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState
            if (r0 == 0) goto Lf
            goto L2d
        Lf:
            androidx.lifecycle.LiveData r2 = r2.x6()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.j.c(r2, r0)
            r0 = 1
            if (r2 == 0) goto L22
        L20:
            r1 = r0
            goto L2d
        L22:
            boolean r2 = r3 instanceof com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState
            if (r2 == 0) goto L28
            r2 = r0
            goto L2a
        L28:
            boolean r2 = r3 instanceof com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState
        L2a:
            if (r2 == 0) goto L2d
            goto L20
        L2d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showWorkingDataLiveData$2.b(com.tplink.iot.robot.tab.RobotTabDetailViewModel, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState):java.lang.Boolean");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Boolean> invoke() {
        LiveData<RobotState> liveDataB5 = this.this$0.B5();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        return Transformations.map(liveDataB5, new Function() { // from class: com.tplink.iot.robot.tab.i2
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel$showWorkingDataLiveData$2.b(robotTabDetailViewModel, (RobotState) obj);
            }
        });
    }
}
