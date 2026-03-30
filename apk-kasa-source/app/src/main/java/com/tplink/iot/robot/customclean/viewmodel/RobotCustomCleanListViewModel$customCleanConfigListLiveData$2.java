package com.tplink.iot.robot.customclean.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import cu.RobotCustomCleanItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotCustomCleanListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/LiveData;", "", "Lcu/c;", "kotlin.jvm.PlatformType", "invoke", "()Landroidx/lifecycle/LiveData;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotCustomCleanListViewModel$customCleanConfigListLiveData$2 extends Lambda implements yf0.a<LiveData<List<? extends RobotCustomCleanItem>>> {
    final /* synthetic */ RobotCustomCleanListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotCustomCleanListViewModel$customCleanConfigListLiveData$2(RobotCustomCleanListViewModel robotCustomCleanListViewModel) {
        super(0);
        this.this$0 = robotCustomCleanListViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List it) {
        kotlin.jvm.internal.j.g(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            RobotCustomCleanItem robotCustomCleanItemA = RobotCustomCleanItem.INSTANCE.a((CustomCleanRuleInfo) it2.next());
            if (robotCustomCleanItemA != null) {
                arrayList.add(robotCustomCleanItemA);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList == null) {
            return r.i();
        }
        ((RobotCustomCleanItem) arrayList.get(0)).g(true);
        return arrayList;
    }

    @Override // yf0.a
    public final LiveData<List<? extends RobotCustomCleanItem>> invoke() {
        return Transformations.map(this.this$0.v().A2(), new Function() { // from class: com.tplink.iot.robot.customclean.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotCustomCleanListViewModel$customCleanConfigListLiveData$2.b((List) obj);
            }
        });
    }
}
