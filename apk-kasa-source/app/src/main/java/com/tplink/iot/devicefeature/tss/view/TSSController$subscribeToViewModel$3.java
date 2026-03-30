package com.tplink.iot.devicefeature.tss.view;

import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TSSController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TSSController$subscribeToViewModel$3 extends FunctionReferenceImpl implements yf0.l<List<? extends DeviceProvisioneeInfoResult>, pf0.j> {
    TSSController$subscribeToViewModel$3(Object obj) {
        super(1, obj, TSSController.class, "handleNewProvisioneeInfoListResult", "handleNewProvisioneeInfoListResult(Ljava/util/List;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends DeviceProvisioneeInfoResult> list) {
        invoke2(list);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends DeviceProvisioneeInfoResult> list) {
        ((TSSController) this.receiver).A(list);
    }
}
