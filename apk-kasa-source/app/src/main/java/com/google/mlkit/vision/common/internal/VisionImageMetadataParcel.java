package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "VisionImageMetadataParcelCreator")
public class VisionImageMetadataParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new h4.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field(id = 1)
    public final int f8389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field(id = 2)
    public final int f8390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.Field(id = 3)
    private final int f8391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field(id = 4)
    public final long f8392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field(id = 5)
    public final int f8393e;

    @SafeParcelable.Constructor
    public VisionImageMetadataParcel(@SafeParcelable.Param(id = 1) int i11, @SafeParcelable.Param(id = 2) int i12, @SafeParcelable.Param(id = 3) int i13, @SafeParcelable.Param(id = 4) long j11, @SafeParcelable.Param(id = 5) int i14) {
        this.f8389a = i11;
        this.f8390b = i12;
        this.f8391c = i13;
        this.f8392d = j11;
        this.f8393e = i14;
    }

    @Nullable
    @KeepForSdk
    public Matrix a() {
        if (this.f8393e == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-this.f8389a) / 2.0f, (-this.f8390b) / 2.0f);
        matrix.postRotate(this.f8393e * 90);
        boolean z11 = this.f8393e % 2 != 0;
        matrix.postTranslate((z11 ? this.f8390b : this.f8389a) / 2.0f, (z11 ? this.f8389a : this.f8390b) / 2.0f);
        return matrix;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.f8389a);
        SafeParcelWriter.writeInt(parcel, 2, this.f8390b);
        SafeParcelWriter.writeInt(parcel, 3, this.f8391c);
        SafeParcelWriter.writeLong(parcel, 4, this.f8392d);
        SafeParcelWriter.writeInt(parcel, 5, this.f8393e);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
