package com.tplink.iot.robot.mapmanage.view;

import android.view.View;
import com.tplink.iot.databinding.ActivityRobotMapManageBinding;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotMapManageActivity$initSubscribe$1$13 extends Lambda implements yf0.l<RobotMapEditOperation, pf0.j> {
    final /* synthetic */ RobotMapManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageActivity$initSubscribe$1$13(RobotMapManageActivity robotMapManageActivity) {
        super(1);
        this.this$0 = robotMapManageActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RobotMapManageActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mMapEdited = false;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapEditOperation robotMapEditOperation) {
        invoke2(robotMapEditOperation);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RobotMapEditOperation robotMapEditOperation) {
        this.this$0.mMapEdited = false;
        ActivityRobotMapManageBinding activityRobotMapManageBinding = this.this$0.mBinding;
        if (activityRobotMapManageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotMapManageBinding = null;
        }
        View root = activityRobotMapManageBinding.getRoot();
        final RobotMapManageActivity robotMapManageActivity = this.this$0;
        root.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.mapmanage.view.y
            @Override // java.lang.Runnable
            public final void run() {
                RobotMapManageActivity$initSubscribe$1$13.b(robotMapManageActivity);
            }
        }, 500L);
    }
}
