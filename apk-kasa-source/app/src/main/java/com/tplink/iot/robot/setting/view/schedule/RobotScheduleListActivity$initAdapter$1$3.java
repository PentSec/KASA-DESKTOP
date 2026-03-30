package com.tplink.iot.robot.setting.view.schedule;

import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotScheduleListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "position", "Lpf0/j;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotScheduleListActivity$initAdapter$1$3 extends Lambda implements yf0.l<Integer, pf0.j> {
    final /* synthetic */ RobotScheduleListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotScheduleListActivity$initAdapter$1$3(RobotScheduleListActivity robotScheduleListActivity) {
        super(1);
        this.this$0 = robotScheduleListActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(RobotScheduleListActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotScheduleListActivity.qh(this$0).f29398e.b();
        RobotScheduleListActivity.uh(this$0).g2(((ScheduleRule) this$0.schedules.get(i11)).getId());
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
        invoke(num.intValue());
        return pf0.j.f86523a;
    }

    public final void invoke(final int i11) {
        TPMaterialDialogV2.Builder builderL = new TPMaterialDialogV2.Builder(this.this$0).setMessage(R.string.robot_schedule_delete_msg).l(R.string.common_cancel, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.schedule.z
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                RobotScheduleListActivity$initAdapter$1$3.c(view);
            }
        });
        final RobotScheduleListActivity robotScheduleListActivity = this.this$0;
        builderL.o(R.string.common_delete, R.color.common_iot_red, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.schedule.a0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                RobotScheduleListActivity$initAdapter$1$3.d(robotScheduleListActivity, i11, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(View view) {
    }
}
