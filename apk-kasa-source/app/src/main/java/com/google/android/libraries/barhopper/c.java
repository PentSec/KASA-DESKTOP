package com.google.android.libraries.barhopper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class c implements Parcelable.Creator<Barcode.CalendarDateTime> {
    c() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.CalendarDateTime createFromParcel(Parcel parcel) {
        return new Barcode.CalendarDateTime(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.CalendarDateTime[] newArray(int i11) {
        return new Barcode.CalendarDateTime[i11];
    }
}
