package com.tplink.iot.devicefeature.matter.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class MatterBindToMatterFragment$subscribeToViewModel$4 extends FunctionReferenceImpl implements yf0.l<MatterSetupInfo, pf0.j> {
    MatterBindToMatterFragment$subscribeToViewModel$4(Object obj) {
        super(1, obj, MatterBindToMatterFragment.class, "handleMatterSetupInfo", "handleMatterSetupInfo(Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(MatterSetupInfo matterSetupInfo) {
        invoke2(matterSetupInfo);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MatterSetupInfo matterSetupInfo) {
        ((MatterBindToMatterFragment) this.receiver).je(matterSetupInfo);
    }
}
