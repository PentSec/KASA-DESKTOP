package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.k;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientInfo f3993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f3994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<j> f3996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final QosTier f3997g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ClientInfo f4000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<j> f4003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private QosTier f4004g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k a() {
            String str = "";
            if (this.f3998a == null) {
                str = " requestTimeMs";
            }
            if (this.f3999b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f3998a.longValue(), this.f3999b.longValue(), this.f4000c, this.f4001d, this.f4002e, this.f4003f, this.f4004g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a b(@Nullable ClientInfo clientInfo) {
            this.f4000c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a c(@Nullable List<j> list) {
            this.f4003f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        k.a d(@Nullable Integer num) {
            this.f4001d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        k.a e(@Nullable String str) {
            this.f4002e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a f(@Nullable QosTier qosTier) {
            this.f4004g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a g(long j11) {
            this.f3998a = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a h(long j11) {
            this.f3999b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.k
    @Nullable
    public ClientInfo b() {
        return this.f3993c;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    @Nullable
    @Encodable.Field(name = "logEvent")
    public List<j> c() {
        return this.f3996f;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    @Nullable
    public Integer d() {
        return this.f3994d;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    @Nullable
    public String e() {
        return this.f3995e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<j> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f3991a == kVar.g() && this.f3992b == kVar.h() && ((clientInfo = this.f3993c) != null ? clientInfo.equals(kVar.b()) : kVar.b() == null) && ((num = this.f3994d) != null ? num.equals(kVar.d()) : kVar.d() == null) && ((str = this.f3995e) != null ? str.equals(kVar.e()) : kVar.e() == null) && ((list = this.f3996f) != null ? list.equals(kVar.c()) : kVar.c() == null)) {
            QosTier qosTier = this.f3997g;
            if (qosTier == null) {
                if (kVar.f() == null) {
                    return true;
                }
            } else if (qosTier.equals(kVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    @Nullable
    public QosTier f() {
        return this.f3997g;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public long g() {
        return this.f3991a;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public long h() {
        return this.f3992b;
    }

    public int hashCode() {
        long j11 = this.f3991a;
        long j12 = this.f3992b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        ClientInfo clientInfo = this.f3993c;
        int iHashCode = (i11 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f3994d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3995e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<j> list = this.f3996f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f3997g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f3991a + ", requestUptimeMs=" + this.f3992b + ", clientInfo=" + this.f3993c + ", logSource=" + this.f3994d + ", logSourceName=" + this.f3995e + ", logEvents=" + this.f3996f + ", qosTier=" + this.f3997g + "}";
    }

    private g(long j11, long j12, @Nullable ClientInfo clientInfo, @Nullable Integer num, @Nullable String str, @Nullable List<j> list, @Nullable QosTier qosTier) {
        this.f3991a = j11;
        this.f3992b = j12;
        this.f3993c = clientInfo;
        this.f3994d = num;
        this.f3995e = str;
        this.f3996f = list;
        this.f3997g = qosTier;
    }
}
