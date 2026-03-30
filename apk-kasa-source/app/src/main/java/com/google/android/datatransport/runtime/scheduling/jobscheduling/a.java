package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.a f4018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Priority, SchedulerConfig.b> f4019b;

    a(f2.a aVar, Map<Priority, SchedulerConfig.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f4018a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f4019b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    f2.a e() {
        return this.f4018a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f4018a.equals(schedulerConfig.e()) && this.f4019b.equals(schedulerConfig.h());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map<Priority, SchedulerConfig.b> h() {
        return this.f4019b;
    }

    public int hashCode() {
        return ((this.f4018a.hashCode() ^ 1000003) * 1000003) ^ this.f4019b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f4018a + ", values=" + this.f4019b + "}";
    }
}
