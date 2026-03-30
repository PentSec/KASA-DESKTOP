package com.google.mlkit.vision.barcode;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.RetainForClient;
import com.google.mlkit.vision.barcode.internal.BarcodeScannerOptionsParcel;
import f4.j;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
@RetainForClient
@KeepForSdk
@DynamiteApi
public class BarcodeScannerCreator extends j {
    @Override // f4.k
    @KeepForSdk
    public f4.a newBarcodeScanner(BarcodeScannerOptionsParcel barcodeScannerOptionsParcel) {
        return new a(barcodeScannerOptionsParcel);
    }
}
