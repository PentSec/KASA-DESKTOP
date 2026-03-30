package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.b;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f2.a f4016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Priority, b> f4017b = new HashMap();

        public a a(Priority priority, b bVar) {
            this.f4017b.put(priority, bVar);
            return this;
        }

        public SchedulerConfig b() {
            if (this.f4016a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f4017b.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<Priority, b> map = this.f4017b;
            this.f4017b = new HashMap();
            return SchedulerConfig.d(this.f4016a, map);
        }

        public a c(f2.a aVar) {
            this.f4016a = aVar;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j11);

            public abstract a c(Set<Flag> set);

            public abstract a d(long j11);
        }

        public static a a() {
            return new b.C0071b().c(Collections.emptySet());
        }

        abstract long b();

        abstract Set<Flag> c();

        abstract long d();
    }

    private long a(int i11, long j11) {
        return (long) (Math.pow(3.0d, i11 - 1) * j11 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j11 > 1 ? j11 : 2L) * ((long) r7))));
    }

    public static a b() {
        return new a();
    }

    static SchedulerConfig d(f2.a aVar, Map<Priority, b> map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(aVar, map);
    }

    public static SchedulerConfig f(f2.a aVar) {
        return b().a(Priority.DEFAULT, b.a().b(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).d(86400000L).a()).a(Priority.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(Priority.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(Flag.NETWORK_UNMETERED, Flag.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    @RequiresApi(api = 21)
    private void j(JobInfo.Builder builder, Set<Flag> set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    @RequiresApi(api = 21)
    public JobInfo.Builder c(JobInfo.Builder builder, Priority priority, long j11, int i11) {
        builder.setMinimumLatency(g(priority, j11, i11));
        j(builder, h().get(priority).c());
        return builder;
    }

    abstract f2.a e();

    public long g(Priority priority, long j11, int i11) {
        long jA = j11 - e().a();
        b bVar = h().get(priority);
        return Math.min(Math.max(a(i11, bVar.b()), jA), bVar.d());
    }

    abstract Map<Priority, b> h();
}
