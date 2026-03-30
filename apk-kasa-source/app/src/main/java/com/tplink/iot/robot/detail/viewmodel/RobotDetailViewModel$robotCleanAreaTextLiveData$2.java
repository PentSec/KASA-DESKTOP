package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotCleanAreaTextLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotCleanAreaTextLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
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
    public final MediatorLiveData<String> invoke() {
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataT4 = robotDetailViewModel.T4();
        final yf0.l<RobotCleanInfo, pf0.j> lVar = new yf0.l<RobotCleanInfo, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$robotCleanAreaTextLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanInfo robotCleanInfo) {
                invoke2(robotCleanInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanInfo robotCleanInfo) {
                mediatorLiveData.postValue(robotDetailViewModel.Q2((int) RobotUtils.f48893a.d(Integer.valueOf(robotCleanInfo.getCleanArea()), robotDetailViewModel.V2().getValue())));
            }
        };
        mediatorLiveData.addSource(liveDataT4, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.e5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$robotCleanAreaTextLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataV2 = robotDetailViewModel.V2();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$robotCleanAreaTextLiveData$2$1$2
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
                RobotUtils robotUtils = RobotUtils.f48893a;
                RobotCleanInfo value = robotDetailViewModel.T4().getValue();
                mediatorLiveData.postValue(robotDetailViewModel.Q2((int) robotUtils.d(value != null ? Integer.valueOf(value.getCleanArea()) : null, num)));
            }
        };
        mediatorLiveData.addSource(liveDataV2, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.f5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$robotCleanAreaTextLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
