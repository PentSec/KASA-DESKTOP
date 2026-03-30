package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Entry[] f4883a;

    class a implements Parcelable.Creator<Metadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel in2) {
            return new Metadata(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int size) {
            return new Metadata[size];
        }
    }

    public Metadata(Entry... entries) {
        this.f4883a = entries;
    }

    public Metadata a(Entry... entriesToAppend) {
        return entriesToAppend.length == 0 ? this : new Metadata((Entry[]) s0.x0(this.f4883a, entriesToAppend));
    }

    public Metadata b(@Nullable Metadata other) {
        return other == null ? this : a(other.f4883a);
    }

    public Entry c(int index) {
        return this.f4883a[index];
    }

    public int d() {
        return this.f4883a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4883a, ((Metadata) obj).f4883a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4883a);
    }

    public String toString() {
        String strValueOf = String.valueOf(Arrays.toString(this.f4883a));
        return strValueOf.length() != 0 ? "entries=".concat(strValueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f4883a.length);
        for (Entry entry : this.f4883a) {
            dest.writeParcelable(entry, 0);
        }
    }

    public Metadata(List<? extends Entry> entries) {
        this.f4883a = (Entry[]) entries.toArray(new Entry[0]);
    }

    Metadata(Parcel in2) {
        this.f4883a = new Entry[in2.readInt()];
        int i11 = 0;
        while (true) {
            Entry[] entryArr = this.f4883a;
            if (i11 >= entryArr.length) {
                return;
            }
            entryArr[i11] = (Entry) in2.readParcelable(Entry.class.getClassLoader());
            i11++;
        }
    }

    public interface Entry extends Parcelable {
        @Nullable
        default Format E() {
            return null;
        }

        @Nullable
        default byte[] z() {
            return null;
        }

        default void n(y0.b builder) {
        }
    }
}
