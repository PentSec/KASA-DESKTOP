package com.tplink.iot.devices.camerahub.view.siren;

import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CameraHubSirenSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CameraHubSirenSettingFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<SirenConfig, pf0.j> {
    CameraHubSirenSettingFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, CameraHubSirenSettingFragment.class, "handleSirenConfigResult", "handleSirenConfigResult(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(SirenConfig sirenConfig) {
        invoke2(sirenConfig);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SirenConfig sirenConfig) {
        ((CameraHubSirenSettingFragment) this.receiver).jd(sirenConfig);
    }
}
