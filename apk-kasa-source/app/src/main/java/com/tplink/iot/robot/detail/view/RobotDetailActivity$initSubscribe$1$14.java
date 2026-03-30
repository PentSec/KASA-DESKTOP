package com.tplink.iot.robot.detail.view;

import android.view.ViewGroup;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "inAdvanced", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailActivity$initSubscribe$1$14 extends Lambda implements yf0.l<Boolean, pf0.j> {
    final /* synthetic */ RobotDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailActivity$initSubscribe$1$14(RobotDetailActivity robotDetailActivity) {
        super(1);
        this.this$0 = robotDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RobotDetailActivity this$0, ViewGroup container) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN);
        ra0.b.H(this$0.mDeviceIdMD5, container, false);
        this$0.Gk();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
        invoke2(bool);
        return pf0.j.f86523a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke2(java.lang.Boolean r6) {
        /*
            r5 = this;
            com.tplink.iot.robot.detail.view.RobotDetailActivity r0 = r5.this$0
            android.view.ViewGroup r0 = com.tplink.iot.robot.detail.view.RobotDetailActivity.ti(r0)
            java.lang.String r1 = "inAdvanced"
            if (r0 == 0) goto L3b
            com.tplink.iot.robot.detail.view.RobotDetailActivity r2 = r5.this$0
            boolean r2 = com.tplink.iot.robot.detail.view.RobotDetailActivity.Ji(r2)
            r3 = 0
            if (r2 != 0) goto L1e
            kotlin.jvm.internal.j.g(r6, r1)
            boolean r2 = r6.booleanValue()
            if (r2 == 0) goto L1e
            r2 = 1
            goto L1f
        L1e:
            r2 = r3
        L1f:
            if (r2 == 0) goto L22
            goto L23
        L22:
            r0 = 0
        L23:
            if (r0 == 0) goto L3b
            com.tplink.iot.robot.detail.view.RobotDetailActivity r2 = r5.this$0
            java.lang.String r4 = com.tplink.iot.robot.detail.view.RobotDetailActivity.xi(r2)
            ze0.a r3 = ra0.b.i(r4, r0, r3)
            com.tplink.iot.robot.detail.view.s1 r4 = new com.tplink.iot.robot.detail.view.s1
            r4.<init>()
            ze0.a r0 = r3.l(r4)
            r0.C()
        L3b:
            com.tplink.iot.robot.detail.view.RobotDetailActivity r0 = r5.this$0
            kotlin.jvm.internal.j.g(r6, r1)
            boolean r6 = r6.booleanValue()
            com.tplink.iot.robot.detail.view.RobotDetailActivity.Wi(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$14.invoke2(java.lang.Boolean):void");
    }
}
