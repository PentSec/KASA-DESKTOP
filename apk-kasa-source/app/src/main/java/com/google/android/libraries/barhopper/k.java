package com.google.android.libraries.barhopper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class k implements Parcelable.Creator<Barcode.Phone> {
    k() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.Phone createFromParcel(Parcel parcel) {
        return new Barcode.Phone(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.Phone[] newArray(int i11) {
        return new Barcode.Phone[i11];
    }
}
