package com.tplink.iot.kasadevices.switchstrip.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: StripChildBaseFragmentKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class StripChildBaseFragmentKasaUi$subscribeToViewModel$2 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
    StripChildBaseFragmentKasaUi$subscribeToViewModel$2(Object obj) {
        super(1, obj, StripChildBaseFragmentKasaUi.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
        invoke2(nVar);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
        ((StripChildBaseFragmentKasaUi) this.receiver).Ld(nVar);
    }
}
