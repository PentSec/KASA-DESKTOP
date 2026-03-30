package com.tplink.iot.robot.tab;

import android.text.SpannableStringBuilder;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Landroid/text/SpannableStringBuilder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$stateTextLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<SpannableStringBuilder>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$stateTextLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<SpannableStringBuilder> invoke() {
        final MediatorLiveData<SpannableStringBuilder> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        LiveData liveDataB5 = robotTabDetailViewModel.B5();
        final yf0.l<RobotState, pf0.j> lVar = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$stateTextLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState it) {
                MediatorLiveData<SpannableStringBuilder> mediatorLiveData2 = mediatorLiveData;
                RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                kotlin.jvm.internal.j.g(it, "it");
                mediatorLiveData2.postValue(robotTabDetailViewModel2.K9(it));
            }
        };
        mediatorLiveData.addSource(liveDataB5, new Observer() { // from class: com.tplink.iot.robot.tab.l2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$stateTextLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
