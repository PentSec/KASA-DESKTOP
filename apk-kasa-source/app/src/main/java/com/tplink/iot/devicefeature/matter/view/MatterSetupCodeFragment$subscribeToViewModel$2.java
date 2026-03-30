package com.tplink.iot.devicefeature.matter.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MatterSetupCodeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class MatterSetupCodeFragment$subscribeToViewModel$2 extends FunctionReferenceImpl implements yf0.l<MatterSetupInfo, pf0.j> {
    MatterSetupCodeFragment$subscribeToViewModel$2(Object obj) {
        super(1, obj, MatterSetupCodeFragment.class, "handleMatterSetupInfo", "handleMatterSetupInfo(Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(MatterSetupInfo matterSetupInfo) {
        invoke2(matterSetupInfo);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MatterSetupInfo matterSetupInfo) {
        ((MatterSetupCodeFragment) this.receiver).Dd(matterSetupInfo);
    }
}
