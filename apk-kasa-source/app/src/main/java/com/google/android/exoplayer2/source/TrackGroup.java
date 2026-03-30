package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Format[] f5266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5267c;

    class a implements Parcelable.Creator<TrackGroup> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrackGroup createFromParcel(Parcel in2) {
            return new TrackGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TrackGroup[] newArray(int size) {
            return new TrackGroup[size];
        }
    }

    public TrackGroup(Format... formats) {
        com.google.android.exoplayer2.util.a.g(formats.length > 0);
        this.f5266b = formats;
        this.f5265a = formats.length;
        f();
    }

    private static void c(String mismatchField, @Nullable String valueIndex0, @Nullable String otherValue, int otherIndex) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(mismatchField).length() + 78 + String.valueOf(valueIndex0).length() + String.valueOf(otherValue).length());
        sb2.append("Different ");
        sb2.append(mismatchField);
        sb2.append(" combined in one TrackGroup: '");
        sb2.append(valueIndex0);
        sb2.append("' (track 0) and '");
        sb2.append(otherValue);
        sb2.append("' (track ");
        sb2.append(otherIndex);
        sb2.append(")");
        com.google.android.exoplayer2.util.s.d("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    private static String d(@Nullable String language) {
        return (language == null || language.equals("und")) ? "" : language;
    }

    private static int e(int roleFlags) {
        return roleFlags | 16384;
    }

    private void f() {
        String strD = d(this.f5266b[0].f4028c);
        int iE = e(this.f5266b[0].f4030e);
        int i11 = 1;
        while (true) {
            Format[] formatArr = this.f5266b;
            if (i11 >= formatArr.length) {
                return;
            }
            if (!strD.equals(d(formatArr[i11].f4028c))) {
                Format[] formatArr2 = this.f5266b;
                c("languages", formatArr2[0].f4028c, formatArr2[i11].f4028c, i11);
                return;
            } else {
                if (iE != e(this.f5266b[i11].f4030e)) {
                    c("role flags", Integer.toBinaryString(this.f5266b[0].f4030e), Integer.toBinaryString(this.f5266b[i11].f4030e), i11);
                    return;
                }
                i11++;
            }
        }
    }

    public Format a(int index) {
        return this.f5266b[index];
    }

    public int b(Format format) {
        int i11 = 0;
        while (true) {
            Format[] formatArr = this.f5266b;
            if (i11 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i11]) {
                return i11;
            }
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f5265a == trackGroup.f5265a && Arrays.equals(this.f5266b, trackGroup.f5266b);
    }

    public int hashCode() {
        if (this.f5267c == 0) {
            this.f5267c = 527 + Arrays.hashCode(this.f5266b);
        }
        return this.f5267c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f5265a);
        for (int i11 = 0; i11 < this.f5265a; i11++) {
            dest.writeParcelable(this.f5266b[i11], 0);
        }
    }

    TrackGroup(Parcel in2) {
        int i11 = in2.readInt();
        this.f5265a = i11;
        this.f5266b = new Format[i11];
        for (int i12 = 0; i12 < this.f5265a; i12++) {
            this.f5266b[i12] = (Format) in2.readParcelable(Format.class.getClassLoader());
        }
    }
}
