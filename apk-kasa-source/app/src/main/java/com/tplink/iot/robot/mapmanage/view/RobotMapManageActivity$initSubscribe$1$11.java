package com.tplink.iot.robot.mapmanage.view;

import android.widget.TextView;
import com.tplink.iot.databinding.ActivityRobotMapManageBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotMapManageActivity$initSubscribe$1$11 extends Lambda implements yf0.l<String, pf0.j> {
    final /* synthetic */ RobotMapManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageActivity$initSubscribe$1$11(RobotMapManageActivity robotMapManageActivity) {
        super(1);
        this.this$0 = robotMapManageActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TextView this_run) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this_run.setVisibility(8);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
        invoke2(str);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        ActivityRobotMapManageBinding activityRobotMapManageBinding = this.this$0.mBinding;
        if (activityRobotMapManageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotMapManageBinding = null;
        }
        final TextView textView = activityRobotMapManageBinding.f29280p1;
        textView.setVisibility(0);
        textView.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.mapmanage.view.x
            @Override // java.lang.Runnable
            public final void run() {
                RobotMapManageActivity$initSubscribe$1$11.b(textView);
            }
        }, 3000L);
    }
}
