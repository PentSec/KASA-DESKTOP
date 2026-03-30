package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Format f4893g = new Format.b().e0("application/id3").E();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Format f4894i = new Format.b().e0("application/x-scte35").E();
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    class a implements Parcelable.Creator<EventMessage> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel in2) {
            return new EventMessage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int size) {
            return new EventMessage[size];
        }
    }

    public EventMessage(String schemeIdUri, String value, long durationMs, long id2, byte[] messageData) {
        this.f4895a = schemeIdUri;
        this.f4896b = value;
        this.f4897c = durationMs;
        this.f4898d = id2;
        this.f4899e = messageData;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public Format E() {
        String str = this.f4895a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f4894i;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f4893g;
            default:
                return null;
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
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f4897c == eventMessage.f4897c && this.f4898d == eventMessage.f4898d && s0.c(this.f4895a, eventMessage.f4895a) && s0.c(this.f4896b, eventMessage.f4896b) && Arrays.equals(this.f4899e, eventMessage.f4899e);
    }

    public int hashCode() {
        if (this.f4900f == 0) {
            String str = this.f4895a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f4896b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j11 = this.f4897c;
            int i11 = (((iHashCode + iHashCode2) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f4898d;
            this.f4900f = ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + Arrays.hashCode(this.f4899e);
        }
        return this.f4900f;
    }

    public String toString() {
        String str = this.f4895a;
        long j11 = this.f4898d;
        long j12 = this.f4897c;
        String str2 = this.f4896b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length());
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(j11);
        sb2.append(", durationMs=");
        sb2.append(j12);
        sb2.append(", value=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4895a);
        dest.writeString(this.f4896b);
        dest.writeLong(this.f4897c);
        dest.writeLong(this.f4898d);
        dest.writeByteArray(this.f4899e);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public byte[] z() {
        if (E() != null) {
            return this.f4899e;
        }
        return null;
    }

    EventMessage(Parcel in2) {
        this.f4895a = (String) s0.j(in2.readString());
        this.f4896b = (String) s0.j(in2.readString());
        this.f4897c = in2.readLong();
        this.f4898d = in2.readLong();
        this.f4899e = (byte[]) s0.j(in2.createByteArray());
    }
}
