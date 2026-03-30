package com.tplink.iot.robot.tab;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$todayTotalTimeLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$todayTotalTimeLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotTabDetailViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format("<%d %s", Arrays.copyOf(new Object[]{1, this$0.mApplication.getString(R.string.unit_minutes2)}, 2));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
        Iterator it = list.iterator();
        int cleanTime = 0;
        while (it.hasNext()) {
            cleanTime += ((CleanRecord) it.next()).getCleanTime();
        }
        int i11 = cleanTime / 60;
        int i12 = cleanTime % 60;
        if (i11 > 0) {
            kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
            String str2 = String.format("%d%s %d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i11), this$0.mApplication.getString(R.string.time_h), Integer.valueOf(i12), this$0.mApplication.getString(R.string.unit_minutes2)}, 4));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            return str2;
        }
        if (i12 > 0) {
            kotlin.jvm.internal.p pVar3 = kotlin.jvm.internal.p.f81172a;
            String str3 = String.format("%d %s", Arrays.copyOf(new Object[]{Integer.valueOf(i12), this$0.mApplication.getString(R.string.unit_minutes2)}, 2));
            kotlin.jvm.internal.j.g(str3, "format(format, *args)");
            return str3;
        }
        kotlin.jvm.internal.p pVar4 = kotlin.jvm.internal.p.f81172a;
        String str4 = String.format("<%d %s", Arrays.copyOf(new Object[]{1, this$0.mApplication.getString(R.string.unit_minutes2)}, 2));
        kotlin.jvm.internal.j.g(str4, "format(format, *args)");
        return str4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData liveDataO9 = this.this$0.O9();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        return Transformations.map(liveDataO9, new Function() { // from class: com.tplink.iot.robot.tab.p2
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel$todayTotalTimeLiveData$2.b(robotTabDetailViewModel, (List) obj);
            }
        });
    }
}
