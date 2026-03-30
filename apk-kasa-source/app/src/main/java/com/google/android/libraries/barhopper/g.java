package com.google.android.libraries.barhopper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class g implements Parcelable.Creator<Barcode.Email> {
    g() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.Email createFromParcel(Parcel parcel) {
        return new Barcode.Email(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.Email[] newArray(int i11) {
        return new Barcode.Email[i11];
    }
}
