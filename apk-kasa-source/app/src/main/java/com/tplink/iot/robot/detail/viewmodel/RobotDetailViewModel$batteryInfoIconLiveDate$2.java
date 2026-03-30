package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a8\u00124\u00122\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\u0004\u0012\u00020\u0005 \u0004*\u0018\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$batteryInfoIconLiveDate$2 extends Lambda implements yf0.a<LiveData<Pair<? extends Integer, ? extends Boolean>>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$batteryInfoIconLiveDate$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair b(RobotDetailViewModel this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotState value = this$0.B5().getValue();
        return new Pair(num, Boolean.valueOf((value instanceof AtBaseState) || (value instanceof CollectDustState)));
    }

    @Override // yf0.a
    public final LiveData<Pair<? extends Integer, ? extends Boolean>> invoke() {
        LiveData<Integer> liveDataO4 = this.this$0.O4();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataO4, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.f2
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$batteryInfoIconLiveDate$2.b(robotDetailViewModel, (Integer) obj);
            }
        });
    }
}
