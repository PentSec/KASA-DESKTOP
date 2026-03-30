package com.tplink.iot.robot.setting.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotScheduleViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotScheduleViewModel$customCleanConfigListLiveData$2 extends Lambda implements yf0.a<LiveData<List<? extends CustomCleanRuleInfo>>> {
    final /* synthetic */ RobotScheduleViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotScheduleViewModel$customCleanConfigListLiveData$2(RobotScheduleViewModel robotScheduleViewModel) {
        super(0);
        this.this$0 = robotScheduleViewModel;
    }

    @Override // yf0.a
    public final LiveData<List<? extends CustomCleanRuleInfo>> invoke() {
        return Transformations.map(this.this$0.customCleanRepository.A2(), new Function() { // from class: com.tplink.iot.robot.setting.viewmodel.q3
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotScheduleViewModel$customCleanConfigListLiveData$2.b((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        return list;
    }
}
