package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.j;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f3980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final NetworkConnectionInfo f3983g;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f3986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3988e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f3989f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private NetworkConnectionInfo f3990g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j a() {
            String str = "";
            if (this.f3984a == null) {
                str = " eventTimeMs";
            }
            if (this.f3986c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3989f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f3984a.longValue(), this.f3985b, this.f3986c.longValue(), this.f3987d, this.f3988e, this.f3989f.longValue(), this.f3990g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a b(@Nullable Integer num) {
            this.f3985b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a c(long j11) {
            this.f3984a = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a d(long j11) {
            this.f3986c = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a e(@Nullable NetworkConnectionInfo networkConnectionInfo) {
            this.f3990g = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a f(@Nullable byte[] bArr) {
            this.f3987d = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a g(@Nullable String str) {
            this.f3988e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a h(long j11) {
            this.f3989f = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public Integer b() {
        return this.f3978b;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long c() {
        return this.f3977a;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long d() {
        return this.f3979c;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public NetworkConnectionInfo e() {
        return this.f3983g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f3977a == jVar.c() && ((num = this.f3978b) != null ? num.equals(jVar.b()) : jVar.b() == null) && this.f3979c == jVar.d()) {
            if (Arrays.equals(this.f3980d, jVar instanceof f ? ((f) jVar).f3980d : jVar.f()) && ((str = this.f3981e) != null ? str.equals(jVar.g()) : jVar.g() == null) && this.f3982f == jVar.h()) {
                NetworkConnectionInfo networkConnectionInfo = this.f3983g;
                if (networkConnectionInfo == null) {
                    if (jVar.e() == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(jVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public byte[] f() {
        return this.f3980d;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public String g() {
        return this.f3981e;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long h() {
        return this.f3982f;
    }

    public int hashCode() {
        long j11 = this.f3977a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3978b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j12 = this.f3979c;
        int iHashCode2 = (((((i11 ^ iHashCode) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3980d)) * 1000003;
        String str = this.f3981e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j13 = this.f3982f;
        int i12 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j13 >>> 32) ^ j13))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f3983g;
        return i12 ^ (networkConnectionInfo != null ? networkConnectionInfo.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3977a + ", eventCode=" + this.f3978b + ", eventUptimeMs=" + this.f3979c + ", sourceExtension=" + Arrays.toString(this.f3980d) + ", sourceExtensionJsonProto3=" + this.f3981e + ", timezoneOffsetSeconds=" + this.f3982f + ", networkConnectionInfo=" + this.f3983g + "}";
    }

    private f(long j11, @Nullable Integer num, long j12, @Nullable byte[] bArr, @Nullable String str, long j13, @Nullable NetworkConnectionInfo networkConnectionInfo) {
        this.f3977a = j11;
        this.f3978b = num;
        this.f3979c = j12;
        this.f3980d = bArr;
        this.f3981e = str;
        this.f3982f = j13;
        this.f3983g = networkConnectionInfo;
    }
}
