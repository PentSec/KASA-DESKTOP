package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new a();
    public final int A;
    public final float B;

    @Nullable
    public final byte[] H;
    public final int I;

    @Nullable
    public final ColorInfo L;
    public final int M;
    public final int P;
    public final int Q;
    public final int W;
    public final int X;
    public final int Y;

    @Nullable
    public final Class<? extends com.google.android.exoplayer2.drm.x> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f4026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f4027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f4028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4032g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4033i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f4034k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final Metadata f4035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f4036p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f4037p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f4038q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4039r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<byte[]> f4040s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final DrmInitData f4041v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f4042w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4043x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4044y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f4045z;

    class a implements Parcelable.Creator<Format> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Format createFromParcel(Parcel in2) {
            return new Format(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Format[] newArray(int size) {
            return new Format[size];
        }
    }

    public static final class b {
        private int A;
        private int B;
        private int C;

        @Nullable
        private Class<? extends com.google.android.exoplayer2.drm.x> D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private String f4046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f4047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f4048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4052g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        private String f4053h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        private Metadata f4054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        private String f4055j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        private String f4056k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f4057l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        private List<byte[]> f4058m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        private DrmInitData f4059n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f4060o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f4061p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f4062q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f4063r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f4064s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private float f4065t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Nullable
        private byte[] f4066u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f4067v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @Nullable
        private ColorInfo f4068w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f4069x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f4070y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f4071z;

        /* synthetic */ b(Format format, a aVar) {
            this(format);
        }

        public Format E() {
            return new Format(this, null);
        }

        public b F(int accessibilityChannel) {
            this.C = accessibilityChannel;
            return this;
        }

        public b G(int averageBitrate) {
            this.f4051f = averageBitrate;
            return this;
        }

        public b H(int channelCount) {
            this.f4069x = channelCount;
            return this;
        }

        public b I(@Nullable String codecs) {
            this.f4053h = codecs;
            return this;
        }

        public b J(@Nullable ColorInfo colorInfo) {
            this.f4068w = colorInfo;
            return this;
        }

        public b K(@Nullable String containerMimeType) {
            this.f4055j = containerMimeType;
            return this;
        }

        public b L(@Nullable DrmInitData drmInitData) {
            this.f4059n = drmInitData;
            return this;
        }

        public b M(int encoderDelay) {
            this.A = encoderDelay;
            return this;
        }

        public b N(int encoderPadding) {
            this.B = encoderPadding;
            return this;
        }

        public b O(@Nullable Class<? extends com.google.android.exoplayer2.drm.x> exoMediaCryptoType) {
            this.D = exoMediaCryptoType;
            return this;
        }

        public b P(float frameRate) {
            this.f4063r = frameRate;
            return this;
        }

        public b Q(int height) {
            this.f4062q = height;
            return this;
        }

        public b R(int id2) {
            this.f4046a = Integer.toString(id2);
            return this;
        }

        public b S(@Nullable String id2) {
            this.f4046a = id2;
            return this;
        }

        public b T(@Nullable List<byte[]> initializationData) {
            this.f4058m = initializationData;
            return this;
        }

        public b U(@Nullable String label) {
            this.f4047b = label;
            return this;
        }

        public b V(@Nullable String language) {
            this.f4048c = language;
            return this;
        }

        public b W(int maxInputSize) {
            this.f4057l = maxInputSize;
            return this;
        }

        public b X(@Nullable Metadata metadata) {
            this.f4054i = metadata;
            return this;
        }

        public b Y(int pcmEncoding) {
            this.f4071z = pcmEncoding;
            return this;
        }

        public b Z(int peakBitrate) {
            this.f4052g = peakBitrate;
            return this;
        }

        public b a0(float pixelWidthHeightRatio) {
            this.f4065t = pixelWidthHeightRatio;
            return this;
        }

        public b b0(@Nullable byte[] projectionData) {
            this.f4066u = projectionData;
            return this;
        }

        public b c0(int roleFlags) {
            this.f4050e = roleFlags;
            return this;
        }

        public b d0(int rotationDegrees) {
            this.f4064s = rotationDegrees;
            return this;
        }

        public b e0(@Nullable String sampleMimeType) {
            this.f4056k = sampleMimeType;
            return this;
        }

        public b f0(int sampleRate) {
            this.f4070y = sampleRate;
            return this;
        }

        public b g0(int selectionFlags) {
            this.f4049d = selectionFlags;
            return this;
        }

        public b h0(int stereoMode) {
            this.f4067v = stereoMode;
            return this;
        }

        public b i0(long subsampleOffsetUs) {
            this.f4060o = subsampleOffsetUs;
            return this;
        }

        public b j0(int width) {
            this.f4061p = width;
            return this;
        }

        public b() {
            this.f4051f = -1;
            this.f4052g = -1;
            this.f4057l = -1;
            this.f4060o = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f4061p = -1;
            this.f4062q = -1;
            this.f4063r = -1.0f;
            this.f4065t = 1.0f;
            this.f4067v = -1;
            this.f4069x = -1;
            this.f4070y = -1;
            this.f4071z = -1;
            this.C = -1;
        }

        private b(Format format) {
            this.f4046a = format.f4026a;
            this.f4047b = format.f4027b;
            this.f4048c = format.f4028c;
            this.f4049d = format.f4029d;
            this.f4050e = format.f4030e;
            this.f4051f = format.f4031f;
            this.f4052g = format.f4032g;
            this.f4053h = format.f4034k;
            this.f4054i = format.f4035o;
            this.f4055j = format.f4036p;
            this.f4056k = format.f4038q;
            this.f4057l = format.f4039r;
            this.f4058m = format.f4040s;
            this.f4059n = format.f4041v;
            this.f4060o = format.f4042w;
            this.f4061p = format.f4043x;
            this.f4062q = format.f4044y;
            this.f4063r = format.f4045z;
            this.f4064s = format.A;
            this.f4065t = format.B;
            this.f4066u = format.H;
            this.f4067v = format.I;
            this.f4068w = format.L;
            this.f4069x = format.M;
            this.f4070y = format.P;
            this.f4071z = format.Q;
            this.A = format.W;
            this.B = format.X;
            this.C = format.Y;
            this.D = format.Z;
        }
    }

    /* synthetic */ Format(b bVar, a aVar) {
        this(bVar);
    }

    public static String e(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(format.f4026a);
        sb2.append(", mimeType=");
        sb2.append(format.f4038q);
        if (format.f4033i != -1) {
            sb2.append(", bitrate=");
            sb2.append(format.f4033i);
        }
        if (format.f4034k != null) {
            sb2.append(", codecs=");
            sb2.append(format.f4034k);
        }
        if (format.f4041v != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i11 = 0;
            while (true) {
                DrmInitData drmInitData = format.f4041v;
                if (i11 >= drmInitData.f4507d) {
                    break;
                }
                UUID uuid = drmInitData.e(i11).f4509b;
                if (uuid.equals(i.f4676b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(i.f4677c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(i.f4679e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(i.f4678d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(i.f4675a)) {
                    linkedHashSet.add("universal");
                } else {
                    String strValueOf = String.valueOf(uuid);
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 10);
                    sb3.append("unknown (");
                    sb3.append(strValueOf);
                    sb3.append(")");
                    linkedHashSet.add(sb3.toString());
                }
                i11++;
            }
            sb2.append(", drm=[");
            sb2.append(com.google.common.base.f.f(StringUtil.COMMA).c(linkedHashSet));
            sb2.append(']');
        }
        if (format.f4043x != -1 && format.f4044y != -1) {
            sb2.append(", res=");
            sb2.append(format.f4043x);
            sb2.append("x");
            sb2.append(format.f4044y);
        }
        if (format.f4045z != -1.0f) {
            sb2.append(", fps=");
            sb2.append(format.f4045z);
        }
        if (format.M != -1) {
            sb2.append(", channels=");
            sb2.append(format.M);
        }
        if (format.P != -1) {
            sb2.append(", sample_rate=");
            sb2.append(format.P);
        }
        if (format.f4028c != null) {
            sb2.append(", language=");
            sb2.append(format.f4028c);
        }
        if (format.f4027b != null) {
            sb2.append(", label=");
            sb2.append(format.f4027b);
        }
        if ((format.f4030e & 16384) != 0) {
            sb2.append(", trick-play-track");
        }
        return sb2.toString();
    }

    public b a() {
        return new b(this, null);
    }

    public Format b(@Nullable Class<? extends com.google.android.exoplayer2.drm.x> exoMediaCryptoType) {
        return a().O(exoMediaCryptoType).E();
    }

    public int c() {
        int i11;
        int i12 = this.f4043x;
        if (i12 == -1 || (i11 = this.f4044y) == -1) {
            return -1;
        }
        return i12 * i11;
    }

    public boolean d(Format other) {
        if (this.f4040s.size() != other.f4040s.size()) {
            return false;
        }
        for (int i11 = 0; i11 < this.f4040s.size(); i11++) {
            if (!Arrays.equals(this.f4040s.get(i11), other.f4040s.get(i11))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        int i11;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i12 = this.f4037p0;
        if (i12 == 0 || (i11 = format.f4037p0) == 0 || i12 == i11) {
            return this.f4029d == format.f4029d && this.f4030e == format.f4030e && this.f4031f == format.f4031f && this.f4032g == format.f4032g && this.f4039r == format.f4039r && this.f4042w == format.f4042w && this.f4043x == format.f4043x && this.f4044y == format.f4044y && this.A == format.A && this.I == format.I && this.M == format.M && this.P == format.P && this.Q == format.Q && this.W == format.W && this.X == format.X && this.Y == format.Y && Float.compare(this.f4045z, format.f4045z) == 0 && Float.compare(this.B, format.B) == 0 && com.google.android.exoplayer2.util.s0.c(this.Z, format.Z) && com.google.android.exoplayer2.util.s0.c(this.f4026a, format.f4026a) && com.google.android.exoplayer2.util.s0.c(this.f4027b, format.f4027b) && com.google.android.exoplayer2.util.s0.c(this.f4034k, format.f4034k) && com.google.android.exoplayer2.util.s0.c(this.f4036p, format.f4036p) && com.google.android.exoplayer2.util.s0.c(this.f4038q, format.f4038q) && com.google.android.exoplayer2.util.s0.c(this.f4028c, format.f4028c) && Arrays.equals(this.H, format.H) && com.google.android.exoplayer2.util.s0.c(this.f4035o, format.f4035o) && com.google.android.exoplayer2.util.s0.c(this.L, format.L) && com.google.android.exoplayer2.util.s0.c(this.f4041v, format.f4041v) && d(format);
        }
        return false;
    }

    public Format f(Format manifestFormat) {
        String str;
        if (this == manifestFormat) {
            return this;
        }
        int iK = com.google.android.exoplayer2.util.w.k(this.f4038q);
        String str2 = manifestFormat.f4026a;
        String str3 = manifestFormat.f4027b;
        if (str3 == null) {
            str3 = this.f4027b;
        }
        String str4 = this.f4028c;
        if ((iK == 3 || iK == 1) && (str = manifestFormat.f4028c) != null) {
            str4 = str;
        }
        int i11 = this.f4031f;
        if (i11 == -1) {
            i11 = manifestFormat.f4031f;
        }
        int i12 = this.f4032g;
        if (i12 == -1) {
            i12 = manifestFormat.f4032g;
        }
        String str5 = this.f4034k;
        if (str5 == null) {
            String strH = com.google.android.exoplayer2.util.s0.H(manifestFormat.f4034k, iK);
            if (com.google.android.exoplayer2.util.s0.K0(strH).length == 1) {
                str5 = strH;
            }
        }
        Metadata metadata = this.f4035o;
        Metadata metadataB = metadata == null ? manifestFormat.f4035o : metadata.b(manifestFormat.f4035o);
        float f11 = this.f4045z;
        if (f11 == -1.0f && iK == 2) {
            f11 = manifestFormat.f4045z;
        }
        return a().S(str2).U(str3).V(str4).g0(this.f4029d | manifestFormat.f4029d).c0(this.f4030e | manifestFormat.f4030e).G(i11).Z(i12).I(str5).X(metadataB).L(DrmInitData.d(manifestFormat.f4041v, this.f4041v)).P(f11).E();
    }

    public int hashCode() {
        if (this.f4037p0 == 0) {
            String str = this.f4026a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f4027b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f4028c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4029d) * 31) + this.f4030e) * 31) + this.f4031f) * 31) + this.f4032g) * 31;
            String str4 = this.f4034k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f4035o;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f4036p;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f4038q;
            int iHashCode7 = (((((((((((((((((((((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f4039r) * 31) + ((int) this.f4042w)) * 31) + this.f4043x) * 31) + this.f4044y) * 31) + Float.floatToIntBits(this.f4045z)) * 31) + this.A) * 31) + Float.floatToIntBits(this.B)) * 31) + this.I) * 31) + this.M) * 31) + this.P) * 31) + this.Q) * 31) + this.W) * 31) + this.X) * 31) + this.Y) * 31;
            Class<? extends com.google.android.exoplayer2.drm.x> cls = this.Z;
            this.f4037p0 = iHashCode7 + (cls != null ? cls.hashCode() : 0);
        }
        return this.f4037p0;
    }

    public String toString() {
        String str = this.f4026a;
        String str2 = this.f4027b;
        String str3 = this.f4036p;
        String str4 = this.f4038q;
        String str5 = this.f4034k;
        int i11 = this.f4033i;
        String str6 = this.f4028c;
        int i12 = this.f4043x;
        int i13 = this.f4044y;
        float f11 = this.f4045z;
        int i14 = this.M;
        int i15 = this.P;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 104 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length());
        sb2.append("Format(");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(str6);
        sb2.append(", [");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(i13);
        sb2.append(", ");
        sb2.append(f11);
        sb2.append("], [");
        sb2.append(i14);
        sb2.append(", ");
        sb2.append(i15);
        sb2.append("])");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4026a);
        dest.writeString(this.f4027b);
        dest.writeString(this.f4028c);
        dest.writeInt(this.f4029d);
        dest.writeInt(this.f4030e);
        dest.writeInt(this.f4031f);
        dest.writeInt(this.f4032g);
        dest.writeString(this.f4034k);
        dest.writeParcelable(this.f4035o, 0);
        dest.writeString(this.f4036p);
        dest.writeString(this.f4038q);
        dest.writeInt(this.f4039r);
        int size = this.f4040s.size();
        dest.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            dest.writeByteArray(this.f4040s.get(i11));
        }
        dest.writeParcelable(this.f4041v, 0);
        dest.writeLong(this.f4042w);
        dest.writeInt(this.f4043x);
        dest.writeInt(this.f4044y);
        dest.writeFloat(this.f4045z);
        dest.writeInt(this.A);
        dest.writeFloat(this.B);
        com.google.android.exoplayer2.util.s0.T0(dest, this.H != null);
        byte[] bArr = this.H;
        if (bArr != null) {
            dest.writeByteArray(bArr);
        }
        dest.writeInt(this.I);
        dest.writeParcelable(this.L, flags);
        dest.writeInt(this.M);
        dest.writeInt(this.P);
        dest.writeInt(this.Q);
        dest.writeInt(this.W);
        dest.writeInt(this.X);
        dest.writeInt(this.Y);
    }

    private Format(b builder) {
        this.f4026a = builder.f4046a;
        this.f4027b = builder.f4047b;
        this.f4028c = com.google.android.exoplayer2.util.s0.v0(builder.f4048c);
        this.f4029d = builder.f4049d;
        this.f4030e = builder.f4050e;
        int i11 = builder.f4051f;
        this.f4031f = i11;
        int i12 = builder.f4052g;
        this.f4032g = i12;
        this.f4033i = i12 != -1 ? i12 : i11;
        this.f4034k = builder.f4053h;
        this.f4035o = builder.f4054i;
        this.f4036p = builder.f4055j;
        this.f4038q = builder.f4056k;
        this.f4039r = builder.f4057l;
        this.f4040s = builder.f4058m == null ? Collections.emptyList() : builder.f4058m;
        DrmInitData drmInitData = builder.f4059n;
        this.f4041v = drmInitData;
        this.f4042w = builder.f4060o;
        this.f4043x = builder.f4061p;
        this.f4044y = builder.f4062q;
        this.f4045z = builder.f4063r;
        this.A = builder.f4064s == -1 ? 0 : builder.f4064s;
        this.B = builder.f4065t == -1.0f ? 1.0f : builder.f4065t;
        this.H = builder.f4066u;
        this.I = builder.f4067v;
        this.L = builder.f4068w;
        this.M = builder.f4069x;
        this.P = builder.f4070y;
        this.Q = builder.f4071z;
        this.W = builder.A == -1 ? 0 : builder.A;
        this.X = builder.B != -1 ? builder.B : 0;
        this.Y = builder.C;
        if (builder.D != null || drmInitData == null) {
            this.Z = builder.D;
        } else {
            this.Z = com.google.android.exoplayer2.drm.f0.class;
        }
    }

    Format(Parcel in2) {
        this.f4026a = in2.readString();
        this.f4027b = in2.readString();
        this.f4028c = in2.readString();
        this.f4029d = in2.readInt();
        this.f4030e = in2.readInt();
        int i11 = in2.readInt();
        this.f4031f = i11;
        int i12 = in2.readInt();
        this.f4032g = i12;
        this.f4033i = i12 != -1 ? i12 : i11;
        this.f4034k = in2.readString();
        this.f4035o = (Metadata) in2.readParcelable(Metadata.class.getClassLoader());
        this.f4036p = in2.readString();
        this.f4038q = in2.readString();
        this.f4039r = in2.readInt();
        int i13 = in2.readInt();
        this.f4040s = new ArrayList(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            this.f4040s.add((byte[]) com.google.android.exoplayer2.util.a.e(in2.createByteArray()));
        }
        DrmInitData drmInitData = (DrmInitData) in2.readParcelable(DrmInitData.class.getClassLoader());
        this.f4041v = drmInitData;
        this.f4042w = in2.readLong();
        this.f4043x = in2.readInt();
        this.f4044y = in2.readInt();
        this.f4045z = in2.readFloat();
        this.A = in2.readInt();
        this.B = in2.readFloat();
        this.H = com.google.android.exoplayer2.util.s0.C0(in2) ? in2.createByteArray() : null;
        this.I = in2.readInt();
        this.L = (ColorInfo) in2.readParcelable(ColorInfo.class.getClassLoader());
        this.M = in2.readInt();
        this.P = in2.readInt();
        this.Q = in2.readInt();
        this.W = in2.readInt();
        this.X = in2.readInt();
        this.Y = in2.readInt();
        this.Z = drmInitData != null ? com.google.android.exoplayer2.drm.f0.class : null;
    }
}
