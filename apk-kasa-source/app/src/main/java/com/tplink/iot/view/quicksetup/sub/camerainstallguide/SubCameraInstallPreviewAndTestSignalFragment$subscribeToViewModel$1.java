package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SubCameraInstallPreviewAndTestSignalFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SubCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<Integer, pf0.j> {
    SubCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, SubCameraInstallPreviewAndTestSignalFragment.class, "handleRssiResult", "handleRssiResult(Ljava/lang/Integer;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
        invoke2(num);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        ((SubCameraInstallPreviewAndTestSignalFragment) this.receiver).Gd(num);
    }
}
