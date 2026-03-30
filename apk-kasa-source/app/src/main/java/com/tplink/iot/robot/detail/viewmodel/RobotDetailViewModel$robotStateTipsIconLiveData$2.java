package com.tplink.iot.robot.detail.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.arch.core.util.Function;
import androidx.core.content.ContextCompat;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Landroid/graphics/drawable/Drawable;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotStateTipsIconLiveData$2 extends Lambda implements yf0.a<LiveData<Drawable>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotStateTipsIconLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable b(RobotDetailViewModel this$0, RobotState robotState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (robotState instanceof BuildMapState) {
            return ContextCompat.getDrawable(this$0.mApplication, R.mipmap.ic_robot_loading_state);
        }
        if (robotState instanceof BuildMapDoneState) {
            return ContextCompat.getDrawable(this$0.mApplication, R.mipmap.ic_robot_loading_state);
        }
        if (robotState instanceof BuildMapPauseState) {
            return ContextCompat.getDrawable(this$0.mApplication, R.drawable.ic_robot_pause_in_clean_record_card);
        }
        if (robotState instanceof GotoChargeState) {
            return ContextCompat.getDrawable(this$0.mApplication, R.drawable.ic_robot_goto_charge);
        }
        if (robotState instanceof CollectDustState) {
            return ContextCompat.getDrawable(this$0.mApplication, R.drawable.ic_robot_collecting_dust);
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Drawable> invoke() {
        LiveData<RobotState> liveDataB5 = this.this$0.B5();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataB5, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.v5
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$robotStateTipsIconLiveData$2.b(robotDetailViewModel, (RobotState) obj);
            }
        });
    }
}
