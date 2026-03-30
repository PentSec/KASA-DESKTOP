package com.tplink.iot.view.smart.automation;

import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SmartAutomationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SmartAutomationFragment$subscribeData$1$4 extends FunctionReferenceImpl implements yf0.l<IoTDataWrapper<Integer>, pf0.j> {
    SmartAutomationFragment$subscribeData$1$4(Object obj) {
        super(1, obj, SmartAutomationFragment.class, "handleDeleteActionResult", "handleDeleteActionResult(Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(IoTDataWrapper<Integer> ioTDataWrapper) {
        invoke2(ioTDataWrapper);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IoTDataWrapper<Integer> ioTDataWrapper) {
        ((SmartAutomationFragment) this.receiver).Dd(ioTDataWrapper);
    }
}
