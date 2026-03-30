package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4961d;

    class a implements Parcelable.Creator<MdtaMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel in2) {
            return new MdtaMetadataEntry(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int size) {
            return new MdtaMetadataEntry[size];
        }
    }

    /* synthetic */ MdtaMetadataEntry(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f4958a.equals(mdtaMetadataEntry.f4958a) && Arrays.equals(this.f4959b, mdtaMetadataEntry.f4959b) && this.f4960c == mdtaMetadataEntry.f4960c && this.f4961d == mdtaMetadataEntry.f4961d;
    }

    public int hashCode() {
        return ((((((527 + this.f4958a.hashCode()) * 31) + Arrays.hashCode(this.f4959b)) * 31) + this.f4960c) * 31) + this.f4961d;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f4958a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4958a);
        dest.writeByteArray(this.f4959b);
        dest.writeInt(this.f4960c);
        dest.writeInt(this.f4961d);
    }

    public MdtaMetadataEntry(String key, byte[] value, int localeIndicator, int typeIndicator) {
        this.f4958a = key;
        this.f4959b = value;
        this.f4960c = localeIndicator;
        this.f4961d = typeIndicator;
    }

    private MdtaMetadataEntry(Parcel in2) {
        this.f4958a = (String) s0.j(in2.readString());
        this.f4959b = (byte[]) s0.j(in2.createByteArray());
        this.f4960c = in2.readInt();
        this.f4961d = in2.readInt();
    }
}
