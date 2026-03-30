package com.tplink.iot.robot.customclean.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotCustomCleanDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotCustomCleanDetailViewModel$curCustomCleanRuleNameLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotCustomCleanDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotCustomCleanDetailViewModel$curCustomCleanRuleNameLiveData$2(RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModel) {
        super(0);
        this.this$0 = robotCustomCleanDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(CustomCleanRuleData customCleanRuleData) {
        return customCleanRuleData.getRuleName();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        return Transformations.map(this.this$0.U(), new Function() { // from class: com.tplink.iot.robot.customclean.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotCustomCleanDetailViewModel$curCustomCleanRuleNameLiveData$2.b((CustomCleanRuleData) obj);
            }
        });
    }
}
