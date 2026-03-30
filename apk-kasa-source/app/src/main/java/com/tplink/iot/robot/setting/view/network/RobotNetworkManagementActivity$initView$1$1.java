package com.tplink.iot.robot.setting.view.network;

import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotNetworkManagementActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "position", "Lpf0/j;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotNetworkManagementActivity$initView$1$1 extends Lambda implements yf0.l<Integer, pf0.j> {
    final /* synthetic */ RobotNetworkManagementActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotNetworkManagementActivity$initView$1$1(RobotNetworkManagementActivity robotNetworkManagementActivity) {
        super(1);
        this.this$0 = robotNetworkManagementActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(RobotNetworkManagementActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotNetworkManagementActivity.sh(this$0).h1(((WirelessConnectedStatus) this$0.wirelessList.get(i11)).getSsid());
        this$0.deleteWirelessPosition = i11;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
        invoke(num.intValue());
        return pf0.j.f86523a;
    }

    public final void invoke(final int i11) {
        TPMaterialDialogV2.Builder builderM = new TPMaterialDialogV2.Builder(this.this$0).setTitle(R.string.robot_network_remove).setMessage(R.string.robot_network_remove_msg).m(R.string.common_cancel, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.network.o
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                RobotNetworkManagementActivity$initView$1$1.c(view);
            }
        });
        final RobotNetworkManagementActivity robotNetworkManagementActivity = this.this$0;
        builderM.p(R.string.common_remove, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.network.p
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                RobotNetworkManagementActivity$initView$1$1.d(robotNetworkManagementActivity, i11, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(View view) {
    }
}
