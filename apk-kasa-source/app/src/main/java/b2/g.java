package b2;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements x1.b<SchedulerConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<f2.a> f975a;

    public g(lf0.a<f2.a> aVar) {
        this.f975a = aVar;
    }

    public static SchedulerConfig a(f2.a aVar) {
        return (SchedulerConfig) x1.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(lf0.a<f2.a> aVar) {
        return new g(aVar);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a(this.f975a.get());
    }
}
