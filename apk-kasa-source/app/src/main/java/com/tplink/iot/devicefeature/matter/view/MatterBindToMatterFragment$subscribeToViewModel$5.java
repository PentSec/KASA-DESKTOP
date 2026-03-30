package com.tplink.iot.devicefeature.matter.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class MatterBindToMatterFragment$subscribeToViewModel$5 extends FunctionReferenceImpl implements yf0.l<MatterCommissionedStatusResult, pf0.j> {
    MatterBindToMatterFragment$subscribeToViewModel$5(Object obj) {
        super(1, obj, MatterBindToMatterFragment.class, "handleCommissionedStatusResult", "handleCommissionedStatusResult(Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        invoke2(matterCommissionedStatusResult);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        ((MatterBindToMatterFragment) this.receiver).de(matterCommissionedStatusResult);
    }
}
