package com.tplink.iot.view.ipcamera.onboardingv2;

import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CameraHubSetAvatarFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CameraHubSetAvatarFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<p20.a<zy.n<LatestFirmwareInfo>>, pf0.j> {
    CameraHubSetAvatarFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, CameraHubSetAvatarFragment.class, "handleLatestFirmwareInfoCheckResult", "handleLatestFirmwareInfoCheckResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<zy.n<LatestFirmwareInfo>> aVar) {
        invoke2(aVar);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(p20.a<zy.n<LatestFirmwareInfo>> aVar) {
        ((CameraHubSetAvatarFragment) this.receiver).Uc(aVar);
    }
}
