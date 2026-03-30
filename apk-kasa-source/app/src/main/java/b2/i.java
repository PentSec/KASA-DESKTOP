package b2;

import android.content.Context;
import c2.u;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements x1.b<u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<d2.d> f977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<SchedulerConfig> f978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<f2.a> f979d;

    public i(lf0.a<Context> aVar, lf0.a<d2.d> aVar2, lf0.a<SchedulerConfig> aVar3, lf0.a<f2.a> aVar4) {
        this.f976a = aVar;
        this.f977b = aVar2;
        this.f978c = aVar3;
        this.f979d = aVar4;
    }

    public static i a(lf0.a<Context> aVar, lf0.a<d2.d> aVar2, lf0.a<SchedulerConfig> aVar3, lf0.a<f2.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static u c(Context context, d2.d dVar, SchedulerConfig schedulerConfig, f2.a aVar) {
        return (u) x1.d.c(h.a(context, dVar, schedulerConfig, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c(this.f976a.get(), this.f977b.get(), this.f978c.get(), this.f979d.get());
    }
}
