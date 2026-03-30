package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f5037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f5038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<StreamKey> f5039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final byte[] f5040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f5041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f5042g;

    public static class UnsupportedRequestException extends IOException {
    }

    class a implements Parcelable.Creator<DownloadRequest> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel in2) {
            return new DownloadRequest(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int size) {
            return new DownloadRequest[size];
        }
    }

    DownloadRequest(Parcel in2) {
        this.f5036a = (String) s0.j(in2.readString());
        this.f5037b = Uri.parse((String) s0.j(in2.readString()));
        this.f5038c = in2.readString();
        int i11 = in2.readInt();
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add((StreamKey) in2.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f5039d = Collections.unmodifiableList(arrayList);
        this.f5040e = in2.createByteArray();
        this.f5041f = in2.readString();
        this.f5042g = (byte[]) s0.j(in2.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object o11) {
        if (!(o11 instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) o11;
        return this.f5036a.equals(downloadRequest.f5036a) && this.f5037b.equals(downloadRequest.f5037b) && s0.c(this.f5038c, downloadRequest.f5038c) && this.f5039d.equals(downloadRequest.f5039d) && Arrays.equals(this.f5040e, downloadRequest.f5040e) && s0.c(this.f5041f, downloadRequest.f5041f) && Arrays.equals(this.f5042g, downloadRequest.f5042g);
    }

    public final int hashCode() {
        int iHashCode = ((this.f5036a.hashCode() * 31 * 31) + this.f5037b.hashCode()) * 31;
        String str = this.f5038c;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f5039d.hashCode()) * 31) + Arrays.hashCode(this.f5040e)) * 31;
        String str2 = this.f5041f;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f5042g);
    }

    public String toString() {
        String str = this.f5038c;
        String str2 = this.f5036a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(SSLClient.COLON);
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f5036a);
        dest.writeString(this.f5037b.toString());
        dest.writeString(this.f5038c);
        dest.writeInt(this.f5039d.size());
        for (int i11 = 0; i11 < this.f5039d.size(); i11++) {
            dest.writeParcelable(this.f5039d.get(i11), 0);
        }
        dest.writeByteArray(this.f5040e);
        dest.writeString(this.f5041f);
        dest.writeByteArray(this.f5042g);
    }
}
