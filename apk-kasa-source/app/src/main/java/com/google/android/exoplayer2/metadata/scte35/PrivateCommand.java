package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f4976c;

    class a implements Parcelable.Creator<PrivateCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel in2) {
            return new PrivateCommand(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int size) {
            return new PrivateCommand[size];
        }
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static PrivateCommand a(d0 sectionData, int commandLength, long ptsAdjustment) {
        long jF = sectionData.F();
        int i11 = commandLength - 4;
        byte[] bArr = new byte[i11];
        sectionData.j(bArr, 0, i11);
        return new PrivateCommand(jF, bArr, ptsAdjustment);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f4974a);
        dest.writeLong(this.f4975b);
        dest.writeByteArray(this.f4976c);
    }

    private PrivateCommand(long identifier, byte[] commandBytes, long ptsAdjustment) {
        this.f4974a = ptsAdjustment;
        this.f4975b = identifier;
        this.f4976c = commandBytes;
    }

    private PrivateCommand(Parcel in2) {
        this.f4974a = in2.readLong();
        this.f4975b = in2.readLong();
        this.f4976c = (byte[]) s0.j(in2.createByteArray());
    }
}
