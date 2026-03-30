package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import ze0.w;

/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final RxThreadFactory f79440d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f79441c;

    public e() {
        this(f79440d);
    }

    @Override // ze0.w
    public w.c b() {
        return new f(this.f79441c);
    }

    public e(ThreadFactory threadFactory) {
        this.f79441c = threadFactory;
    }
}
