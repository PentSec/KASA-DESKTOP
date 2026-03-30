package com.google.mlkit.vision.barcode;

import androidx.annotation.Nullable;
import com.google.android.libraries.barhopper.Barcode;
import f4.f;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Barcode f8376a;

    b(Barcode barcode) {
        this.f8376a = barcode;
    }

    @Override // f4.f
    @Nullable
    public final String zzc() {
        return this.f8376a.rawValue;
    }

    @Override // f4.f
    public final int zzf() {
        return this.f8376a.format;
    }

    @Override // f4.f
    public final int zzg() {
        return this.f8376a.valueFormat;
    }
}
