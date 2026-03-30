package com.tplink.iot.robot.mapmanage.view;

import android.widget.CompoundButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageActivity$mAutoChangeMapSwitchListener$2 extends Lambda implements yf0.a<CompoundButton.OnCheckedChangeListener> {
    final /* synthetic */ RobotMapManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageActivity$mAutoChangeMapSwitchListener$2(RobotMapManageActivity robotMapManageActivity) {
        super(0);
        this.this$0 = robotMapManageActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RobotMapManageActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uh().Y2(z11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final CompoundButton.OnCheckedChangeListener invoke() {
        final RobotMapManageActivity robotMapManageActivity = this.this$0;
        return new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.robot.mapmanage.view.z
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                RobotMapManageActivity$mAutoChangeMapSwitchListener$2.b(robotMapManageActivity, compoundButton, z11);
            }
        };
    }
}
