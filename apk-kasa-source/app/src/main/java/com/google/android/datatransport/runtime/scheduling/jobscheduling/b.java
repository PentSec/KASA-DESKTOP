package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends SchedulerConfig.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<SchedulerConfig.Flag> f4022c;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class C0071b extends SchedulerConfig.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<SchedulerConfig.Flag> f4025c;

        C0071b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b a() {
            String str = "";
            if (this.f4023a == null) {
                str = " delta";
            }
            if (this.f4024b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f4025c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new b(this.f4023a.longValue(), this.f4024b.longValue(), this.f4025c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a b(long j11) {
            this.f4023a = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a c(Set<SchedulerConfig.Flag> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f4025c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a d(long j11) {
            this.f4024b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long b() {
        return this.f4020a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    Set<SchedulerConfig.Flag> c() {
        return this.f4022c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long d() {
        return this.f4021b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.b)) {
            return false;
        }
        SchedulerConfig.b bVar = (SchedulerConfig.b) obj;
        return this.f4020a == bVar.b() && this.f4021b == bVar.d() && this.f4022c.equals(bVar.c());
    }

    public int hashCode() {
        long j11 = this.f4020a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f4021b;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f4022c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f4020a + ", maxAllowedDelay=" + this.f4021b + ", flags=" + this.f4022c + "}";
    }

    private b(long j11, long j12, Set<SchedulerConfig.Flag> set) {
        this.f4020a = j11;
        this.f4021b = j12;
        this.f4022c = set;
    }
}
