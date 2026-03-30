package a0;

import a0.l;
import java.util.Queue;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f1a = r0.j.f(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f1a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t11) {
        if (this.f1a.size() < 20) {
            this.f1a.offer(t11);
        }
    }
}
