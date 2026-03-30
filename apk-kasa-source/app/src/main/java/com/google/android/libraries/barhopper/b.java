package com.google.android.libraries.barhopper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class b implements Parcelable.Creator<Barcode.BoardingPass> {
    b() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.BoardingPass createFromParcel(Parcel parcel) {
        return new Barcode.BoardingPass(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.BoardingPass[] newArray(int i11) {
        return new Barcode.BoardingPass[i11];
    }
}
