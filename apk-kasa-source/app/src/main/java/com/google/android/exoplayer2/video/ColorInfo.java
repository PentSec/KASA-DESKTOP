package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final byte[] f6731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6732e;

    class a implements Parcelable.Creator<ColorInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ColorInfo createFromParcel(Parcel in2) {
            return new ColorInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ColorInfo[] newArray(int size) {
            return new ColorInfo[size];
        }
    }

    public ColorInfo(int colorSpace, int colorRange, int colorTransfer, @Nullable byte[] hdrStaticInfo) {
        this.f6728a = colorSpace;
        this.f6729b = colorRange;
        this.f6730c = colorTransfer;
        this.f6731d = hdrStaticInfo;
    }

    public static int a(int isoColorPrimaries) {
        if (isoColorPrimaries == 1) {
            return 1;
        }
        if (isoColorPrimaries != 9) {
            return (isoColorPrimaries == 4 || isoColorPrimaries == 5 || isoColorPrimaries == 6 || isoColorPrimaries == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int b(int isoTransferCharacteristics) {
        if (isoTransferCharacteristics == 1) {
            return 3;
        }
        if (isoTransferCharacteristics == 16) {
            return 6;
        }
        if (isoTransferCharacteristics != 18) {
            return (isoTransferCharacteristics == 6 || isoTransferCharacteristics == 7) ? 3 : -1;
        }
        return 7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f6728a == colorInfo.f6728a && this.f6729b == colorInfo.f6729b && this.f6730c == colorInfo.f6730c && Arrays.equals(this.f6731d, colorInfo.f6731d);
    }

    public int hashCode() {
        if (this.f6732e == 0) {
            this.f6732e = ((((((527 + this.f6728a) * 31) + this.f6729b) * 31) + this.f6730c) * 31) + Arrays.hashCode(this.f6731d);
        }
        return this.f6732e;
    }

    public String toString() {
        int i11 = this.f6728a;
        int i12 = this.f6729b;
        int i13 = this.f6730c;
        boolean z11 = this.f6731d != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(i13);
        sb2.append(", ");
        sb2.append(z11);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f6728a);
        dest.writeInt(this.f6729b);
        dest.writeInt(this.f6730c);
        s0.T0(dest, this.f6731d != null);
        byte[] bArr = this.f6731d;
        if (bArr != null) {
            dest.writeByteArray(bArr);
        }
    }

    ColorInfo(Parcel in2) {
        this.f6728a = in2.readInt();
        this.f6729b = in2.readInt();
        this.f6730c = in2.readInt();
        this.f6731d = s0.C0(in2) ? in2.createByteArray() : null;
    }
}
