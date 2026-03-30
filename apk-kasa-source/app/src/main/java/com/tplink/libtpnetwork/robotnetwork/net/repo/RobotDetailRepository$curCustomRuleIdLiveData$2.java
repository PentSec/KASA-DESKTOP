package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotRunningCleanConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailRepository$curCustomRuleIdLiveData$2 extends Lambda implements yf0.a<LiveData<Integer>> {
    final /* synthetic */ RobotDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailRepository$curCustomRuleIdLiveData$2(RobotDetailRepository robotDetailRepository) {
        super(0);
        this.this$0 = robotDetailRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer b(RobotCleanConfig robotCleanConfig) {
        RobotRunningCleanConfig runningCleanConfig;
        if (robotCleanConfig == null || (runningCleanConfig = robotCleanConfig.getRunningCleanConfig()) == null) {
            return null;
        }
        return runningCleanConfig.getCustomRuleId();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Integer> invoke() {
        return Transformations.map(this.this$0.G3(), new Function() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailRepository$curCustomRuleIdLiveData$2.b((RobotCleanConfig) obj);
            }
        });
    }
}
