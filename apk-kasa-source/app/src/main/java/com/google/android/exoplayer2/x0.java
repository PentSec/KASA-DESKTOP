package com.google.android.exoplayer2;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: MediaItem.java */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x0 f6850f = new c().a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.exoplayer2.h<x0> f6851g = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final g f6853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f6854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y0 f6855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f6856e;

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Object f6858b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6857a.equals(bVar.f6857a) && com.google.android.exoplayer2.util.s0.c(this.f6858b, bVar.f6858b);
        }

        public int hashCode() {
            int iHashCode = this.f6857a.hashCode() * 31;
            Object obj = this.f6858b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        private b(Uri adTagUri, @Nullable Object adsId) {
            this.f6857a = adTagUri;
            this.f6858b = adsId;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class c {
        private float A;
        private float B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private String f6859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Uri f6860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f6861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f6862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6864f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6865g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6866h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        private Uri f6867i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Map<String, String> f6868j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        private UUID f6869k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f6870l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f6871m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f6872n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List<Integer> f6873o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @Nullable
        private byte[] f6874p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List<StreamKey> f6875q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Nullable
        private String f6876r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List<h> f6877s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        private Uri f6878t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Nullable
        private Object f6879u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @Nullable
        private Object f6880v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @Nullable
        private y0 f6881w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private long f6882x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private long f6883y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private long f6884z;

        public x0 a() {
            g gVar;
            com.google.android.exoplayer2.util.a.g(this.f6867i == null || this.f6869k != null);
            Uri uri = this.f6860b;
            if (uri != null) {
                String str = this.f6861c;
                UUID uuid = this.f6869k;
                e eVar = uuid != null ? new e(uuid, this.f6867i, this.f6868j, this.f6870l, this.f6872n, this.f6871m, this.f6873o, this.f6874p) : null;
                Uri uri2 = this.f6878t;
                gVar = new g(uri, str, eVar, uri2 != null ? new b(uri2, this.f6879u) : null, this.f6875q, this.f6876r, this.f6877s, this.f6880v);
            } else {
                gVar = null;
            }
            String str2 = this.f6859a;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            d dVar = new d(this.f6862d, this.f6863e, this.f6864f, this.f6865g, this.f6866h);
            f fVar = new f(this.f6882x, this.f6883y, this.f6884z, this.A, this.B);
            y0 y0Var = this.f6881w;
            if (y0Var == null) {
                y0Var = y0.E;
            }
            return new x0(str3, dVar, gVar, fVar, y0Var);
        }

        public c b(@Nullable String customCacheKey) {
            this.f6876r = customCacheKey;
            return this;
        }

        public c c(long liveMaxOffsetMs) {
            this.f6884z = liveMaxOffsetMs;
            return this;
        }

        public c d(float maxPlaybackSpeed) {
            this.B = maxPlaybackSpeed;
            return this;
        }

        public c e(long liveMinOffsetMs) {
            this.f6883y = liveMinOffsetMs;
            return this;
        }

        public c f(float minPlaybackSpeed) {
            this.A = minPlaybackSpeed;
            return this;
        }

        public c g(long liveTargetOffsetMs) {
            this.f6882x = liveTargetOffsetMs;
            return this;
        }

        public c h(String mediaId) {
            this.f6859a = (String) com.google.android.exoplayer2.util.a.e(mediaId);
            return this;
        }

        public c i(@Nullable String mimeType) {
            this.f6861c = mimeType;
            return this;
        }

        public c j(@Nullable List<StreamKey> streamKeys) {
            this.f6875q = (streamKeys == null || streamKeys.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(streamKeys));
            return this;
        }

        public c k(@Nullable List<h> subtitles) {
            this.f6877s = (subtitles == null || subtitles.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(subtitles));
            return this;
        }

        public c l(@Nullable Object tag) {
            this.f6880v = tag;
            return this;
        }

        public c m(@Nullable Uri uri) {
            this.f6860b = uri;
            return this;
        }

        public c() {
            this.f6863e = Long.MIN_VALUE;
            this.f6873o = Collections.emptyList();
            this.f6868j = Collections.emptyMap();
            this.f6875q = Collections.emptyList();
            this.f6877s = Collections.emptyList();
            this.f6882x = -9223372036854775807L;
            this.f6883y = -9223372036854775807L;
            this.f6884z = -9223372036854775807L;
            this.A = -3.4028235E38f;
            this.B = -3.4028235E38f;
        }

        private c(x0 mediaItem) {
            this();
            d dVar = mediaItem.f6856e;
            this.f6863e = dVar.f6887b;
            this.f6864f = dVar.f6888c;
            this.f6865g = dVar.f6889d;
            this.f6862d = dVar.f6886a;
            this.f6866h = dVar.f6890e;
            this.f6859a = mediaItem.f6852a;
            this.f6881w = mediaItem.f6855d;
            f fVar = mediaItem.f6854c;
            this.f6882x = fVar.f6901a;
            this.f6883y = fVar.f6902b;
            this.f6884z = fVar.f6903c;
            this.A = fVar.f6904d;
            this.B = fVar.f6905e;
            g gVar = mediaItem.f6853b;
            if (gVar != null) {
                this.f6876r = gVar.f6911f;
                this.f6861c = gVar.f6907b;
                this.f6860b = gVar.f6906a;
                this.f6875q = gVar.f6910e;
                this.f6877s = gVar.f6912g;
                this.f6880v = gVar.f6913h;
                e eVar = gVar.f6908c;
                if (eVar != null) {
                    this.f6867i = eVar.f6892b;
                    this.f6868j = eVar.f6893c;
                    this.f6870l = eVar.f6894d;
                    this.f6872n = eVar.f6896f;
                    this.f6871m = eVar.f6895e;
                    this.f6873o = eVar.f6897g;
                    this.f6869k = eVar.f6891a;
                    this.f6874p = eVar.a();
                }
                b bVar = gVar.f6909d;
                if (bVar != null) {
                    this.f6878t = bVar.f6857a;
                    this.f6879u = bVar.f6858b;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final com.google.android.exoplayer2.h<d> f6885f = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f6889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6890e;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f6886a == dVar.f6886a && this.f6887b == dVar.f6887b && this.f6888c == dVar.f6888c && this.f6889d == dVar.f6889d && this.f6890e == dVar.f6890e;
        }

        public int hashCode() {
            long j11 = this.f6886a;
            int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
            long j12 = this.f6887b;
            return ((((((i11 + ((int) ((j12 >>> 32) ^ j12))) * 31) + (this.f6888c ? 1 : 0)) * 31) + (this.f6889d ? 1 : 0)) * 31) + (this.f6890e ? 1 : 0);
        }

        private d(long startPositionMs, long endPositionMs, boolean relativeToLiveWindow, boolean relativeToDefaultPosition, boolean startsAtKeyFrame) {
            this.f6886a = startPositionMs;
            this.f6887b = endPositionMs;
            this.f6888c = relativeToLiveWindow;
            this.f6889d = relativeToDefaultPosition;
            this.f6890e = startsAtKeyFrame;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f6891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Uri f6892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<String, String> f6893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f6894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f6896f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List<Integer> f6897g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        private final byte[] f6898h;

        @Nullable
        public byte[] a() {
            byte[] bArr = this.f6898h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f6891a.equals(eVar.f6891a) && com.google.android.exoplayer2.util.s0.c(this.f6892b, eVar.f6892b) && com.google.android.exoplayer2.util.s0.c(this.f6893c, eVar.f6893c) && this.f6894d == eVar.f6894d && this.f6896f == eVar.f6896f && this.f6895e == eVar.f6895e && this.f6897g.equals(eVar.f6897g) && Arrays.equals(this.f6898h, eVar.f6898h);
        }

        public int hashCode() {
            int iHashCode = this.f6891a.hashCode() * 31;
            Uri uri = this.f6892b;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f6893c.hashCode()) * 31) + (this.f6894d ? 1 : 0)) * 31) + (this.f6896f ? 1 : 0)) * 31) + (this.f6895e ? 1 : 0)) * 31) + this.f6897g.hashCode()) * 31) + Arrays.hashCode(this.f6898h);
        }

        private e(UUID uuid, @Nullable Uri licenseUri, Map<String, String> requestHeaders, boolean multiSession, boolean forceDefaultLicenseUri, boolean playClearContentWithoutKey, List<Integer> drmSessionForClearTypes, @Nullable byte[] keySetId) {
            com.google.android.exoplayer2.util.a.a((forceDefaultLicenseUri && licenseUri == null) ? false : true);
            this.f6891a = uuid;
            this.f6892b = licenseUri;
            this.f6893c = requestHeaders;
            this.f6894d = multiSession;
            this.f6896f = forceDefaultLicenseUri;
            this.f6895e = playClearContentWithoutKey;
            this.f6897g = drmSessionForClearTypes;
            this.f6898h = keySetId != null ? Arrays.copyOf(keySetId, keySetId.length) : null;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final f f6899f = new f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final com.google.android.exoplayer2.h<f> f6900g = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f6904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f6905e;

        public f(long targetOffsetMs, long minOffsetMs, long maxOffsetMs, float minPlaybackSpeed, float maxPlaybackSpeed) {
            this.f6901a = targetOffsetMs;
            this.f6902b = minOffsetMs;
            this.f6903c = maxOffsetMs;
            this.f6904d = minPlaybackSpeed;
            this.f6905e = maxPlaybackSpeed;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f6901a == fVar.f6901a && this.f6902b == fVar.f6902b && this.f6903c == fVar.f6903c && this.f6904d == fVar.f6904d && this.f6905e == fVar.f6905e;
        }

        public int hashCode() {
            long j11 = this.f6901a;
            long j12 = this.f6902b;
            int i11 = ((((int) (j11 ^ (j11 >>> 32))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31;
            long j13 = this.f6903c;
            int i12 = (i11 + ((int) ((j13 >>> 32) ^ j13))) * 31;
            float f11 = this.f6904d;
            int iFloatToIntBits = (i12 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f6905e;
            return iFloatToIntBits + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f6907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final e f6908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final b f6909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<StreamKey> f6910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f6911f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List<h> f6912g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final Object f6913h;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f6906a.equals(gVar.f6906a) && com.google.android.exoplayer2.util.s0.c(this.f6907b, gVar.f6907b) && com.google.android.exoplayer2.util.s0.c(this.f6908c, gVar.f6908c) && com.google.android.exoplayer2.util.s0.c(this.f6909d, gVar.f6909d) && this.f6910e.equals(gVar.f6910e) && com.google.android.exoplayer2.util.s0.c(this.f6911f, gVar.f6911f) && this.f6912g.equals(gVar.f6912g) && com.google.android.exoplayer2.util.s0.c(this.f6913h, gVar.f6913h);
        }

        public int hashCode() {
            int iHashCode = this.f6906a.hashCode() * 31;
            String str = this.f6907b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            e eVar = this.f6908c;
            int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
            b bVar = this.f6909d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f6910e.hashCode()) * 31;
            String str2 = this.f6911f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f6912g.hashCode()) * 31;
            Object obj = this.f6913h;
            return iHashCode5 + (obj != null ? obj.hashCode() : 0);
        }

        private g(Uri uri, @Nullable String mimeType, @Nullable e drmConfiguration, @Nullable b adsConfiguration, List<StreamKey> streamKeys, @Nullable String customCacheKey, List<h> subtitles, @Nullable Object tag) {
            this.f6906a = uri;
            this.f6907b = mimeType;
            this.f6908c = drmConfiguration;
            this.f6909d = adsConfiguration;
            this.f6910e = streamKeys;
            this.f6911f = customCacheKey;
            this.f6912g = subtitles;
            this.f6913h = tag;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f6916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6917d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6918e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f6919f;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f6914a.equals(hVar.f6914a) && this.f6915b.equals(hVar.f6915b) && com.google.android.exoplayer2.util.s0.c(this.f6916c, hVar.f6916c) && this.f6917d == hVar.f6917d && this.f6918e == hVar.f6918e && com.google.android.exoplayer2.util.s0.c(this.f6919f, hVar.f6919f);
        }

        public int hashCode() {
            int iHashCode = ((this.f6914a.hashCode() * 31) + this.f6915b.hashCode()) * 31;
            String str = this.f6916c;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f6917d) * 31) + this.f6918e) * 31;
            String str2 = this.f6919f;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }
    }

    public c a() {
        return new c();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return com.google.android.exoplayer2.util.s0.c(this.f6852a, x0Var.f6852a) && this.f6856e.equals(x0Var.f6856e) && com.google.android.exoplayer2.util.s0.c(this.f6853b, x0Var.f6853b) && com.google.android.exoplayer2.util.s0.c(this.f6854c, x0Var.f6854c) && com.google.android.exoplayer2.util.s0.c(this.f6855d, x0Var.f6855d);
    }

    public int hashCode() {
        int iHashCode = this.f6852a.hashCode() * 31;
        g gVar = this.f6853b;
        return ((((((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31) + this.f6854c.hashCode()) * 31) + this.f6856e.hashCode()) * 31) + this.f6855d.hashCode();
    }

    private x0(String mediaId, d clippingProperties, @Nullable g playbackProperties, f liveConfiguration, y0 mediaMetadata) {
        this.f6852a = mediaId;
        this.f6853b = playbackProperties;
        this.f6854c = liveConfiguration;
        this.f6855d = mediaMetadata;
        this.f6856e = clippingProperties;
    }
}
