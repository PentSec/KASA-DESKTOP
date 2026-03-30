package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import com.tplink.libtapocameranetwork.model.CameraComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AIDetectionViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AIDetectionViewModel$getComponentList$disposable$1 extends FunctionReferenceImpl implements yf0.l<CameraComponent, pf0.j> {
    AIDetectionViewModel$getComponentList$disposable$1(Object obj) {
        super(1, obj, AIDetectionViewModel.class, "handleComponentList", "handleComponentList(Lcom/tplink/libtapocameranetwork/model/CameraComponent;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(CameraComponent cameraComponent) {
        invoke2(cameraComponent);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CameraComponent p02) {
        kotlin.jvm.internal.j.h(p02, "p0");
        ((AIDetectionViewModel) this.receiver).r0(p02);
    }
}
