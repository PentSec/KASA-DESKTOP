package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class d implements OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final OnFailureListener f8400a = new d();

    private d() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        MobileVisionBase.f8384e.e("MobileVisionBase", "Error preloading model resource", exc);
    }
}
