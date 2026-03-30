package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotRunningCleanConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailRepository$robotCleanAreaListLiveData$2 extends Lambda implements yf0.a<LiveData<List<? extends RobotCleanItemParams>>> {
    final /* synthetic */ RobotDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailRepository$robotCleanAreaListLiveData$2(RobotDetailRepository robotDetailRepository) {
        super(0);
        this.this$0 = robotDetailRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(RobotCleanConfig robotCleanConfig) {
        RobotRunningCleanConfig runningCleanConfig;
        if (robotCleanConfig == null || (runningCleanConfig = robotCleanConfig.getRunningCleanConfig()) == null) {
            return null;
        }
        return runningCleanConfig.getCleanItemList();
    }

    @Override // yf0.a
    public final LiveData<List<? extends RobotCleanItemParams>> invoke() {
        return Transformations.map(this.this$0.G3(), new Function() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailRepository$robotCleanAreaListLiveData$2.b((RobotCleanConfig) obj);
            }
        });
    }
}
