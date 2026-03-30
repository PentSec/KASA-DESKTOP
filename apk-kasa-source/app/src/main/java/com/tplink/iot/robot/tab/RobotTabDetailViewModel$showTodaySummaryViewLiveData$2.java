package com.tplink.iot.robot.tab;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$showTodaySummaryViewLiveData$2 extends Lambda implements yf0.a<LiveData<Boolean>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$showTodaySummaryViewLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(RobotTabDetailViewModel this$0, RobotState robotState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (!(robotState instanceof BuildMapState) && !(robotState instanceof BuildMapPauseState) && !kotlin.jvm.internal.j.c(this$0.x6().getValue(), Boolean.TRUE)) {
            if (!(robotState instanceof CleanState ? true : robotState instanceof PauseState)) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Boolean> invoke() {
        LiveData<RobotState> liveDataB5 = this.this$0.B5();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        return Transformations.map(liveDataB5, new Function() { // from class: com.tplink.iot.robot.tab.h2
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel$showTodaySummaryViewLiveData$2.b(robotTabDetailViewModel, (RobotState) obj);
            }
        });
    }
}
