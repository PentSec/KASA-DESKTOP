package com.tplink.iot.robot.detail.view;

import androidx.cardview.widget.CardView;
import com.tplink.iot.databinding.ActivityRobotDetailBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailActivity$initSubscribe$1$27 extends Lambda implements yf0.l<Boolean, pf0.j> {
    final /* synthetic */ RobotDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailActivity$initSubscribe$1$27(RobotDetailActivity robotDetailActivity) {
        super(1);
        this.this$0 = robotDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(CardView this_run) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this_run.setVisibility(8);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
        invoke2(bool);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean it) {
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            ActivityRobotDetailBinding activityRobotDetailBinding = this.this$0.mBinding;
            if (activityRobotDetailBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityRobotDetailBinding = null;
            }
            final CardView cardView = activityRobotDetailBinding.f29078k;
            cardView.setVisibility(0);
            cardView.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.detail.view.t1
                @Override // java.lang.Runnable
                public final void run() {
                    RobotDetailActivity$initSubscribe$1$27.b(cardView);
                }
            }, 3000L);
        }
    }
}
