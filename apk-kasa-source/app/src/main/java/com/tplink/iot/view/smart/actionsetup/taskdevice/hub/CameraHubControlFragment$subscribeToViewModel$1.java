package com.tplink.iot.view.smart.actionsetup.taskdevice.hub;

import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: CameraHubControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CameraHubControlFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<SirenConfig, j> {
    CameraHubControlFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, CameraHubControlFragment.class, "updateSirenViews", "updateSirenViews(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ j invoke(SirenConfig sirenConfig) {
        invoke2(sirenConfig);
        return j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SirenConfig sirenConfig) {
        ((CameraHubControlFragment) this.receiver).Ld(sirenConfig);
    }
}
