package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: KasaSubGQsFirmwareFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class KasaSubGQsFirmwareFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<FwDownloadStatus, pf0.j> {
    KasaSubGQsFirmwareFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, KasaSubGQsFirmwareFragment.class, "handleFirmwareDownloadStatus", "handleFirmwareDownloadStatus(Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
        invoke2(fwDownloadStatus);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FwDownloadStatus fwDownloadStatus) {
        ((KasaSubGQsFirmwareFragment) this.receiver).Od(fwDownloadStatus);
    }
}
