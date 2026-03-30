package com.tplink.iot.view.quicksetup.sub;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SubGQsFirmwareFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SubGQsFirmwareFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<FwDownloadStatus, pf0.j> {
    SubGQsFirmwareFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, SubGQsFirmwareFragment.class, "handleFirmwareDownloadStatus", "handleFirmwareDownloadStatus(Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
        invoke2(fwDownloadStatus);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FwDownloadStatus fwDownloadStatus) {
        ((SubGQsFirmwareFragment) this.receiver).Gd(fwDownloadStatus);
    }
}
