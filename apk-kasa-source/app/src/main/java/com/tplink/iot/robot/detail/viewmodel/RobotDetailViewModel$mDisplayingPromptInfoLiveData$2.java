package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPromptStatus;
import cu.RobotPromptInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/MediatorLiveData;", "Lcu/f;", "invoke", "()Landroidx/lifecycle/MediatorLiveData;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailViewModel$mDisplayingPromptInfoLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<RobotPromptInfo>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$mDisplayingPromptInfoLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<RobotPromptInfo> invoke() {
        MediatorLiveData<RobotPromptInfo> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataF3 = robotDetailViewModel.W3().F3();
        final yf0.l<List<? extends RobotPromptStatus>, pf0.j> lVar = new yf0.l<List<? extends RobotPromptStatus>, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mDisplayingPromptInfoLiveData$2$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends RobotPromptStatus> list) {
                invoke2((List<RobotPromptStatus>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RobotPromptStatus> it) {
                RobotDetailViewModel robotDetailViewModel2 = robotDetailViewModel;
                kotlin.jvm.internal.j.g(it, "it");
                robotDetailViewModel2.s6(it);
            }
        };
        mediatorLiveData.addSource(liveDataF3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.f3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mDisplayingPromptInfoLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
