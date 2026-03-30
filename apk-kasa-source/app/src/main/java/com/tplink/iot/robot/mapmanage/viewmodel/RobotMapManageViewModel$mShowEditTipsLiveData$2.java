package com.tplink.iot.robot.mapmanage.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$mShowEditTipsLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$mShowEditTipsLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        mediatorLiveData.postValue(Boolean.FALSE);
        LiveData liveDataE1 = robotMapManageViewModel.E1();
        final yf0.l<RobotMapEditOperation, pf0.j> lVar = new yf0.l<RobotMapEditOperation, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowEditTipsLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapEditOperation robotMapEditOperation) {
                invoke2(robotMapEditOperation);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapEditOperation robotMapEditOperation) {
                mediatorLiveData.postValue(Boolean.valueOf(robotMapEditOperation == RobotMapEditOperation.OPERATION_SPLIT_ROOM || robotMapEditOperation == RobotMapEditOperation.OPERATION_MERGE_ROOM || robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO || robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_CARPET_AREA));
            }
        };
        mediatorLiveData.addSource(liveDataE1, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mShowEditTipsLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
