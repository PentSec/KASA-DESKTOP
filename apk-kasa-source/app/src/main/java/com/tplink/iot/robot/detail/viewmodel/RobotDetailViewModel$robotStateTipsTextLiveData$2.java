package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapDoneState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotStateTipsTextLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotStateTipsTextLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotDetailViewModel this$0, RobotState robotState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return robotState instanceof BuildMapState ? this$0.mApplication.getString(R.string.robot_initiating_map_tips_info) : robotState instanceof BuildMapPauseState ? this$0.mApplication.getString(R.string.robot_build_map_pause_state_info) : robotState instanceof BuildMapDoneState ? this$0.mApplication.getString(R.string.robot_initiated_map_tips_info) : robotState instanceof GotoChargeState ? this$0.mApplication.getString(R.string.robot_goto_charge_tips_info) : robotState instanceof CollectDustState ? this$0.mApplication.getString(R.string.robot_collecting_dust) : "";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData<RobotState> liveDataB5 = this.this$0.B5();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataB5, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.w5
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$robotStateTipsTextLiveData$2.b(robotDetailViewModel, (RobotState) obj);
            }
        });
    }
}
