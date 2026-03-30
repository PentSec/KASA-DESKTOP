package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.internal.mlkit_vision_barcode.zzeg;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.d;
import com.google.mlkit.vision.barcode.internal.BarcodeScannerImpl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class b implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ComponentFactory f8383a = new b();

    private b() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new BarcodeScannerImpl.a((zzeg) componentContainer.get(zzeg.class), (f4.b) componentContainer.get(f4.b.class), (d) componentContainer.get(d.class));
    }
}
