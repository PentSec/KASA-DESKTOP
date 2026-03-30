package com.google.mlkit.vision.barcode.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import f4.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "BarcodeScannerOptionsParcelCreator")
public class BarcodeScannerOptionsParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<BarcodeScannerOptionsParcel> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.Field(id = 1)
    public final int f8381a;

    @SafeParcelable.Constructor
    public BarcodeScannerOptionsParcel(@SafeParcelable.Param(id = 1) int i11) {
        this.f8381a = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.f8381a);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
