package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AIDetectionViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AIDetectionViewModel$getComponentList$disposable$2 extends FunctionReferenceImpl implements yf0.l<Throwable, pf0.j> {
    public static final AIDetectionViewModel$getComponentList$disposable$2 INSTANCE = new AIDetectionViewModel$getComponentList$disposable$2();

    AIDetectionViewModel$getComponentList$disposable$2() {
        super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        invoke2(th2);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p02) {
        kotlin.jvm.internal.j.h(p02, "p0");
        p02.printStackTrace();
    }
}
