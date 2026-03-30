package com.tplink.iot.kasadevices.common.view;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: IoTMVVMKasaBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IoTMVVMKasaBaseFragment$subscribeToViewModel$3 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
    IoTMVVMKasaBaseFragment$subscribeToViewModel$3(Object obj) {
        super(1, obj, IoTMVVMKasaBaseFragment.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
        invoke2(aVar);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(p20.a<Boolean> aVar) {
        ((IoTMVVMKasaBaseFragment) this.receiver).Dd(aVar);
    }
}
