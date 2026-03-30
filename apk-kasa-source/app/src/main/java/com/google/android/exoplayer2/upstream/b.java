package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f6412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final byte[] f6415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f6416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f6417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f6420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Object f6422k;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataSpec.java */
    public static final class C0086b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Uri f6423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f6424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private byte[] f6426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f6427e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f6428f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f6429g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        private String f6430h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f6431i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        private Object f6432j;

        public b a() {
            com.google.android.exoplayer2.util.a.j(this.f6423a, "The uri must be set.");
            return new b(this.f6423a, this.f6424b, this.f6425c, this.f6426d, this.f6427e, this.f6428f, this.f6429g, this.f6430h, this.f6431i, this.f6432j);
        }

        public C0086b b(int flags) {
            this.f6431i = flags;
            return this;
        }

        public C0086b c(@Nullable byte[] httpBody) {
            this.f6426d = httpBody;
            return this;
        }

        public C0086b d(int httpMethod) {
            this.f6425c = httpMethod;
            return this;
        }

        public C0086b e(Map<String, String> httpRequestHeaders) {
            this.f6427e = httpRequestHeaders;
            return this;
        }

        public C0086b f(@Nullable String key) {
            this.f6430h = key;
            return this;
        }

        public C0086b g(long length) {
            this.f6429g = length;
            return this;
        }

        public C0086b h(long position) {
            this.f6428f = position;
            return this;
        }

        public C0086b i(Uri uri) {
            this.f6423a = uri;
            return this;
        }

        public C0086b j(String uriString) {
            this.f6423a = Uri.parse(uriString);
            return this;
        }

        public C0086b k(long uriPositionOffset) {
            this.f6424b = uriPositionOffset;
            return this;
        }

        public C0086b() {
            this.f6425c = 1;
            this.f6427e = Collections.emptyMap();
            this.f6429g = -1L;
        }

        private C0086b(b dataSpec) {
            this.f6423a = dataSpec.f6412a;
            this.f6424b = dataSpec.f6413b;
            this.f6425c = dataSpec.f6414c;
            this.f6426d = dataSpec.f6415d;
            this.f6427e = dataSpec.f6416e;
            this.f6428f = dataSpec.f6418g;
            this.f6429g = dataSpec.f6419h;
            this.f6430h = dataSpec.f6420i;
            this.f6431i = dataSpec.f6421j;
            this.f6432j = dataSpec.f6422k;
        }
    }

    public static String c(int httpMethod) {
        if (httpMethod == 1) {
            return SSLClient.HTTP_GET;
        }
        if (httpMethod == 2) {
            return SSLClient.HTTP_POST;
        }
        if (httpMethod == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public C0086b a() {
        return new C0086b();
    }

    public final String b() {
        return c(this.f6414c);
    }

    public boolean d(int flag) {
        return (this.f6421j & flag) == flag;
    }

    public b e(long offset) {
        long j11 = this.f6419h;
        return f(offset, j11 != -1 ? j11 - offset : -1L);
    }

    public b f(long offset, long length) {
        return (offset == 0 && this.f6419h == length) ? this : new b(this.f6412a, this.f6413b, this.f6414c, this.f6415d, this.f6416e, this.f6418g + offset, length, this.f6420i, this.f6421j, this.f6422k);
    }

    public String toString() {
        String strB = b();
        String strValueOf = String.valueOf(this.f6412a);
        long j11 = this.f6418g;
        long j12 = this.f6419h;
        String str = this.f6420i;
        int i11 = this.f6421j;
        StringBuilder sb2 = new StringBuilder(String.valueOf(strB).length() + 70 + strValueOf.length() + String.valueOf(str).length());
        sb2.append("DataSpec[");
        sb2.append(strB);
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", ");
        sb2.append(j12);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append("]");
        return sb2.toString();
    }

    public b(Uri uri, long position, long length) {
        this(uri, 0L, 1, null, Collections.emptyMap(), position, length, null, 0, null);
    }

    private b(Uri uri, long uriPositionOffset, int httpMethod, @Nullable byte[] httpBody, Map<String, String> httpRequestHeaders, long position, long length, @Nullable String key, int flags, @Nullable Object customData) {
        byte[] bArr = httpBody;
        long j11 = uriPositionOffset + position;
        boolean z11 = true;
        com.google.android.exoplayer2.util.a.a(j11 >= 0);
        com.google.android.exoplayer2.util.a.a(position >= 0);
        if (length <= 0 && length != -1) {
            z11 = false;
        }
        com.google.android.exoplayer2.util.a.a(z11);
        this.f6412a = uri;
        this.f6413b = uriPositionOffset;
        this.f6414c = httpMethod;
        this.f6415d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f6416e = Collections.unmodifiableMap(new HashMap(httpRequestHeaders));
        this.f6418g = position;
        this.f6417f = j11;
        this.f6419h = length;
        this.f6420i = key;
        this.f6421j = flags;
        this.f6422k = customData;
    }
}
