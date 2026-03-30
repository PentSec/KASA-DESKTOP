package org.apache.commons.lang3.concurrent;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: EventCountCircuitBreaker.java */
/* JADX INFO: loaded from: classes8.dex */
public class b extends AbstractCircuitBreaker<Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<AbstractCircuitBreaker.State, c> f84745h = e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<C0655b> f84746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f84747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f84748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f84749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f84750g;

    /* JADX INFO: renamed from: org.apache.commons.lang3.concurrent.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventCountCircuitBreaker.java */
    private static class C0655b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f84752b;

        C0655b(int i11, long j11) {
            this.f84751a = i11;
            this.f84752b = j11;
        }

        public long a() {
            return this.f84752b;
        }

        public int b() {
            return this.f84751a;
        }

        public C0655b c(int i11) {
            return i11 == 0 ? this : new C0655b(b() + i11, a());
        }
    }

    /* JADX INFO: compiled from: EventCountCircuitBreaker.java */
    private static abstract class c {
        private c() {
        }

        protected abstract long a(b bVar);

        public boolean b(b bVar, C0655b c0655b, long j11) {
            return j11 - c0655b.a() > a(bVar);
        }

        public abstract boolean c(b bVar, C0655b c0655b, C0655b c0655b2);
    }

    /* JADX INFO: compiled from: EventCountCircuitBreaker.java */
    private static class d extends c {
        private d() {
            super();
        }

        @Override // org.apache.commons.lang3.concurrent.b.c
        protected long a(b bVar) {
            return bVar.h();
        }

        @Override // org.apache.commons.lang3.concurrent.b.c
        public boolean c(b bVar, C0655b c0655b, C0655b c0655b2) {
            return c0655b2.b() > bVar.i();
        }
    }

    /* JADX INFO: compiled from: EventCountCircuitBreaker.java */
    private static class e extends c {
        private e() {
            super();
        }

        @Override // org.apache.commons.lang3.concurrent.b.c
        protected long a(b bVar) {
            return bVar.f();
        }

        @Override // org.apache.commons.lang3.concurrent.b.c
        public boolean c(b bVar, C0655b c0655b, C0655b c0655b2) {
            return c0655b2.a() != c0655b.a() && c0655b.b() < bVar.g();
        }
    }

    public b(int i11, long j11, TimeUnit timeUnit, int i12, long j12, TimeUnit timeUnit2) {
        this.f84746c = new AtomicReference<>(new C0655b(0, 0L));
        this.f84747d = i11;
        this.f84748e = timeUnit.toNanos(j11);
        this.f84749f = i12;
        this.f84750g = timeUnit2.toNanos(j12);
    }

    private void c(AbstractCircuitBreaker.State state) {
        a(state);
        this.f84746c.set(new C0655b(0, m()));
    }

    private static Map<AbstractCircuitBreaker.State, c> e() {
        EnumMap enumMap = new EnumMap(AbstractCircuitBreaker.State.class);
        enumMap.put(AbstractCircuitBreaker.State.CLOSED, new d());
        enumMap.put(AbstractCircuitBreaker.State.OPEN, new e());
        return enumMap;
    }

    private C0655b l(int i11, C0655b c0655b, AbstractCircuitBreaker.State state, long j11) {
        return o(state).b(this, c0655b, j11) ? new C0655b(i11, j11) : c0655b.c(i11);
    }

    private boolean n(int i11) {
        AbstractCircuitBreaker.State stateOppositeState;
        C0655b c0655b;
        C0655b c0655bL;
        do {
            long jM = m();
            stateOppositeState = this.f84743a.get();
            c0655b = this.f84746c.get();
            c0655bL = l(i11, c0655b, stateOppositeState, jM);
        } while (!p(c0655b, c0655bL));
        if (o(stateOppositeState).c(this, c0655b, c0655bL)) {
            stateOppositeState = stateOppositeState.oppositeState();
            c(stateOppositeState);
        }
        return !AbstractCircuitBreaker.b(stateOppositeState);
    }

    private static c o(AbstractCircuitBreaker.State state) {
        return f84745h.get(state);
    }

    private boolean p(C0655b c0655b, C0655b c0655b2) {
        return c0655b == c0655b2 || androidx.lifecycle.c.a(this.f84746c, c0655b, c0655b2);
    }

    public boolean d() {
        return n(0);
    }

    public long f() {
        return this.f84750g;
    }

    public int g() {
        return this.f84749f;
    }

    public long h() {
        return this.f84748e;
    }

    public int i() {
        return this.f84747d;
    }

    public boolean j() {
        return k(1);
    }

    public boolean k(Integer num) {
        return n(num.intValue());
    }

    long m() {
        return System.nanoTime();
    }

    public b(int i11, long j11, TimeUnit timeUnit, int i12) {
        this(i11, j11, timeUnit, i12, j11, timeUnit);
    }

    public b(int i11, long j11, TimeUnit timeUnit) {
        this(i11, j11, timeUnit, i11);
    }
}
