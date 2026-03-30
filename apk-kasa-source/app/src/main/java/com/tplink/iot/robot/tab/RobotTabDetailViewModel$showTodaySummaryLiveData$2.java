package com.tplink.iot.robot.tab;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$showTodaySummaryLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$showTodaySummaryLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        LiveData liveDataS2 = robotTabDetailViewModel.Y3().S2();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showTodaySummaryLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                MediatorLiveData<Boolean> mediatorLiveData2 = mediatorLiveData;
                Collection collection = (Collection) robotTabDetailViewModel.O9().getValue();
                mediatorLiveData2.postValue(Boolean.valueOf(!(collection == null || collection.isEmpty())));
            }
        };
        mediatorLiveData.addSource(liveDataS2, new Observer() { // from class: com.tplink.iot.robot.tab.f2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$showTodaySummaryLiveData$2.c(lVar, obj);
            }
        });
        LiveData<S> liveDataO9 = robotTabDetailViewModel.O9();
        final yf0.l<List<? extends CleanRecord>, pf0.j> lVar2 = new yf0.l<List<? extends CleanRecord>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showTodaySummaryLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CleanRecord> list) {
                invoke2((List<CleanRecord>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CleanRecord> list) {
                MediatorLiveData<Boolean> mediatorLiveData2 = mediatorLiveData;
                List<CleanRecord> list2 = list;
                boolean z11 = false;
                if (!(list2 == null || list2.isEmpty()) && robotTabDetailViewModel.Y3().S2().getValue() != null) {
                    z11 = true;
                }
                mediatorLiveData2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveData.addSource(liveDataO9, new Observer() { // from class: com.tplink.iot.robot.tab.g2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$showTodaySummaryLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
