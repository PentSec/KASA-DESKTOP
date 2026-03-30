package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f4950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f4951f;

    class a implements Parcelable.Creator<MlltFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel in2) {
            return new MlltFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int size) {
            return new MlltFrame[size];
        }
    }

    public MlltFrame(int mpegFramesBetweenReference, int bytesBetweenReference, int millisecondsBetweenReference, int[] bytesDeviations, int[] millisecondsDeviations) {
        super("MLLT");
        this.f4947b = mpegFramesBetweenReference;
        this.f4948c = bytesBetweenReference;
        this.f4949d = millisecondsBetweenReference;
        this.f4950e = bytesDeviations;
        this.f4951f = millisecondsDeviations;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f4947b == mlltFrame.f4947b && this.f4948c == mlltFrame.f4948c && this.f4949d == mlltFrame.f4949d && Arrays.equals(this.f4950e, mlltFrame.f4950e) && Arrays.equals(this.f4951f, mlltFrame.f4951f);
    }

    public int hashCode() {
        return ((((((((527 + this.f4947b) * 31) + this.f4948c) * 31) + this.f4949d) * 31) + Arrays.hashCode(this.f4950e)) * 31) + Arrays.hashCode(this.f4951f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f4947b);
        dest.writeInt(this.f4948c);
        dest.writeInt(this.f4949d);
        dest.writeIntArray(this.f4950e);
        dest.writeIntArray(this.f4951f);
    }

    MlltFrame(Parcel in2) {
        super("MLLT");
        this.f4947b = in2.readInt();
        this.f4948c = in2.readInt();
        this.f4949d = in2.readInt();
        this.f4950e = (int[]) s0.j(in2.createIntArray());
        this.f4951f = (int[]) s0.j(in2.createIntArray());
    }
}
