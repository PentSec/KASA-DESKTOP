package com.tplink.iot.robot.tab;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$todayRecordsLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<List<? extends CleanRecord>>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$todayRecordsLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.a
    public final MediatorLiveData<List<? extends CleanRecord>> invoke() {
        final MediatorLiveData<List<? extends CleanRecord>> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        CleanRecords cleanRecordsCache = robotTabDetailViewModel.W3().getCleanRecordsCache();
        if (cleanRecordsCache != null) {
            mediatorLiveData.postValue(robotTabDetailViewModel.N9(cleanRecordsCache));
        }
        LiveData liveDataC3 = robotTabDetailViewModel.e4().c3();
        final yf0.l<CleanRecords, pf0.j> lVar = new yf0.l<CleanRecords, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$todayRecordsLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CleanRecords cleanRecords) {
                invoke2(cleanRecords);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CleanRecords cleanRecords) {
                mediatorLiveData.postValue(robotTabDetailViewModel.N9(cleanRecords));
            }
        };
        mediatorLiveData.addSource(liveDataC3, new Observer() { // from class: com.tplink.iot.robot.tab.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$todayRecordsLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
