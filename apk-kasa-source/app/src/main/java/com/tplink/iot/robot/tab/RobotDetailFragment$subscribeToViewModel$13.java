package com.tplink.iot.robot.tab;

import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailFragment$subscribeToViewModel$13 extends Lambda implements yf0.l<Boolean, pf0.j> {
    final /* synthetic */ RobotDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailFragment$subscribeToViewModel$13(RobotDetailFragment robotDetailFragment) {
        super(1);
        this.this$0 = robotDetailFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AppCompatTextView this_run, RobotDetailFragment this$0) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_run.setVisibility(8);
        this$0.Uc().f34174t4.setVisibility(0);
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
            final AppCompatTextView appCompatTextView = this.this$0.Uc().f34175u4;
            final RobotDetailFragment robotDetailFragment = this.this$0;
            appCompatTextView.setVisibility(0);
            robotDetailFragment.Uc().f34174t4.setVisibility(4);
            appCompatTextView.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.tab.s0
                @Override // java.lang.Runnable
                public final void run() {
                    RobotDetailFragment$subscribeToViewModel$13.b(appCompatTextView, robotDetailFragment);
                }
            }, 3000L);
        }
    }
}
