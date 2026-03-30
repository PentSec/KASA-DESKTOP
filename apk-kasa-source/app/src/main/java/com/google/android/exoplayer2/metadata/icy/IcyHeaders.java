package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f4912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f4913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f4914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4916f;

    class a implements Parcelable.Creator<IcyHeaders> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel in2) {
            return new IcyHeaders(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int size) {
            return new IcyHeaders[size];
        }
    }

    public IcyHeaders(int bitrate, @Nullable String genre, @Nullable String name, @Nullable String url, boolean isPublic, int metadataInterval) {
        com.google.android.exoplayer2.util.a.a(metadataInterval == -1 || metadataInterval > 0);
        this.f4911a = bitrate;
        this.f4912b = genre;
        this.f4913c = name;
        this.f4914d = url;
        this.f4915e = isPublic;
        this.f4916f = metadataInterval;
    }

    @Nullable
    public static IcyHeaders a(Map<String, List<String>> responseHeaders) {
        boolean z11;
        int i11;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i12;
        List<String> list = responseHeaders.get("icy-br");
        boolean z12 = true;
        int i13 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i12 = Integer.parseInt(str4) * 1000;
                if (i12 > 0) {
                    z11 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str4);
                        s.h("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z11 = false;
                        i12 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str4);
                        s.h("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        z11 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i12 = -1;
            }
            i11 = i12;
        } else {
            z11 = false;
            i11 = -1;
        }
        List<String> list2 = responseHeaders.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z11 = true;
        } else {
            str = null;
        }
        List<String> list3 = responseHeaders.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z11 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = responseHeaders.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z11 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = responseHeaders.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z11 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = responseHeaders.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i14 = Integer.parseInt(str5);
                if (i14 > 0) {
                    i13 = i14;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        s.h("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z12 = z11;
                    } catch (NumberFormatException unused3) {
                        i13 = i14;
                        String strValueOf4 = String.valueOf(str5);
                        s.h("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z11 = z12;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z11) {
            return new IcyHeaders(i11, str, str2, str3, zEquals, i13);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f4911a == icyHeaders.f4911a && s0.c(this.f4912b, icyHeaders.f4912b) && s0.c(this.f4913c, icyHeaders.f4913c) && s0.c(this.f4914d, icyHeaders.f4914d) && this.f4915e == icyHeaders.f4915e && this.f4916f == icyHeaders.f4916f;
    }

    public int hashCode() {
        int i11 = (527 + this.f4911a) * 31;
        String str = this.f4912b;
        int iHashCode = (i11 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4913c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4914d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f4915e ? 1 : 0)) * 31) + this.f4916f;
    }

    public String toString() {
        String str = this.f4913c;
        String str2 = this.f4912b;
        int i11 = this.f4911a;
        int i12 = this.f4916f;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 80 + String.valueOf(str2).length());
        sb2.append("IcyHeaders: name=\"");
        sb2.append(str);
        sb2.append("\", genre=\"");
        sb2.append(str2);
        sb2.append("\", bitrate=");
        sb2.append(i11);
        sb2.append(", metadataInterval=");
        sb2.append(i12);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f4911a);
        dest.writeString(this.f4912b);
        dest.writeString(this.f4913c);
        dest.writeString(this.f4914d);
        s0.T0(dest, this.f4915e);
        dest.writeInt(this.f4916f);
    }

    IcyHeaders(Parcel in2) {
        this.f4911a = in2.readInt();
        this.f4912b = in2.readString();
        this.f4913c = in2.readString();
        this.f4914d = in2.readString();
        this.f4915e = s0.C0(in2);
        this.f4916f = in2.readInt();
    }
}
