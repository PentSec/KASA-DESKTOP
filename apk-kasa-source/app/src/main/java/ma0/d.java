package ma0;

import ia0.g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: ReceiveBuffer.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a[] f82644a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f82646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f82647d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Condition f82649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReentrantLock f82650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f82651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashSet<Long> f82652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap<Integer, Long> f82653j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f82645b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f82648e = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f82654k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f82655l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f82656m = false;

    public d(int size, long initialSequenceNumber) {
        this.f82651h = size;
        this.f82644a = new g.a[size];
        this.f82646c = initialSequenceNumber;
        ReentrantLock reentrantLock = new ReentrantLock(false);
        this.f82650g = reentrantLock;
        this.f82649f = reentrantLock.newCondition();
        this.f82647d = e.b(initialSequenceNumber);
        this.f82652i = new HashSet<>(size);
        this.f82653j = new HashMap<>(size);
    }

    private void a(int position) {
        int i11 = this.f82651h;
        while (true) {
            i11--;
            if (i11 <= position - 1) {
                return;
            }
            this.f82652i.remove(this.f82653j.remove(Integer.valueOf(i11)));
        }
    }

    private void b(int position) {
        for (int i11 = 0; i11 < position; i11++) {
            this.f82652i.remove(this.f82653j.remove(Integer.valueOf(i11)));
        }
    }

    void c() {
        this.f82644a[this.f82645b] = null;
        this.f82645b++;
        if (this.f82645b == this.f82651h) {
            this.f82645b = 0;
            if (this.f82656m) {
                a(this.f82651h - 5);
            }
        }
        this.f82648e.decrementAndGet();
    }

    public boolean d() {
        return this.f82648e.get() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(ia0.g.a r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r8.f82648e
            int r0 = r0.get()
            int r1 = r8.f82651h
            r2 = 0
            if (r0 != r1) goto Lc
            return r2
        Lc:
            java.util.concurrent.locks.ReentrantLock r0 = r8.f82650g
            r0.lock()
            long r0 = r9.b()     // Catch: java.lang.Throwable -> L8a
            long r3 = r8.f82646c     // Catch: java.lang.Throwable -> L8a
            long r3 = ma0.e.a(r0, r3)     // Catch: java.lang.Throwable -> L8a
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            if (r3 >= 0) goto L28
        L22:
            java.util.concurrent.locks.ReentrantLock r9 = r8.f82650g
            r9.unlock()
            return r4
        L28:
            long r5 = r8.f82646c     // Catch: java.lang.Throwable -> L8a
            long r5 = ma0.e.e(r5, r0)     // Catch: java.lang.Throwable -> L8a
            int r3 = (int) r5     // Catch: java.lang.Throwable -> L8a
            int r5 = r8.f82651h     // Catch: java.lang.Throwable -> L8a
            int r3 = r3 % r5
            boolean r5 = r8.f82656m     // Catch: java.lang.Throwable -> L8a
            if (r5 == 0) goto L7b
            boolean r5 = r8.f82655l     // Catch: java.lang.Throwable -> L8a
            if (r5 == 0) goto L43
            ia0.g$a[] r6 = r8.f82644a     // Catch: java.lang.Throwable -> L8a
            r7 = r6[r3]     // Catch: java.lang.Throwable -> L8a
            if (r7 != 0) goto L43
            r6[r3] = r9     // Catch: java.lang.Throwable -> L8a
            goto L49
        L43:
            if (r5 != 0) goto L68
            ia0.g$a[] r2 = r8.f82644a     // Catch: java.lang.Throwable -> L8a
            r2[r3] = r9     // Catch: java.lang.Throwable -> L8a
        L49:
            java.util.HashSet<java.lang.Long> r9 = r8.f82652i     // Catch: java.lang.Throwable -> L8a
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L8a
            boolean r9 = r9.add(r2)     // Catch: java.lang.Throwable -> L8a
            if (r9 == 0) goto L84
            java.util.concurrent.atomic.AtomicInteger r9 = r8.f82648e     // Catch: java.lang.Throwable -> L8a
            r9.incrementAndGet()     // Catch: java.lang.Throwable -> L8a
            java.util.HashMap<java.lang.Integer, java.lang.Long> r9 = r8.f82653j     // Catch: java.lang.Throwable -> L8a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L8a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L8a
            r9.put(r2, r0)     // Catch: java.lang.Throwable -> L8a
            goto L84
        L68:
            ia0.g$a[] r9 = r8.f82644a     // Catch: java.lang.Throwable -> L8a
            r9 = r9[r3]     // Catch: java.lang.Throwable -> L8a
            long r5 = r9.b()     // Catch: java.lang.Throwable -> L8a
            int r9 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r9 <= 0) goto L75
            goto L22
        L75:
            java.util.concurrent.locks.ReentrantLock r9 = r8.f82650g
            r9.unlock()
            return r2
        L7b:
            ia0.g$a[] r0 = r8.f82644a     // Catch: java.lang.Throwable -> L8a
            r0[r3] = r9     // Catch: java.lang.Throwable -> L8a
            java.util.concurrent.atomic.AtomicInteger r9 = r8.f82648e     // Catch: java.lang.Throwable -> L8a
            r9.incrementAndGet()     // Catch: java.lang.Throwable -> L8a
        L84:
            java.util.concurrent.locks.Condition r9 = r8.f82649f     // Catch: java.lang.Throwable -> L8a
            r9.signal()     // Catch: java.lang.Throwable -> L8a
            goto L22
        L8a:
            r9 = move-exception
            java.util.concurrent.locks.ReentrantLock r0 = r8.f82650g
            r0.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ma0.d.e(ia0.g$a):boolean");
    }

    public g.a f() {
        if (this.f82648e.get() == 0) {
            return null;
        }
        g.a aVar = this.f82644a[this.f82645b];
        if (aVar != null) {
            long jB = aVar.b();
            if (1 != e.e(this.f82647d, jB)) {
                if (this.f82656m) {
                    long j11 = this.f82647d;
                    if (j11 + 1 < jB) {
                        if (!this.f82655l) {
                            c();
                        }
                    } else if (j11 > jB + 1 && this.f82655l) {
                        this.f82644a[this.f82645b] = null;
                    }
                }
                return null;
            }
            c();
            this.f82647d = jB;
        }
        if (this.f82656m && this.f82645b > this.f82651h - 5) {
            b(this.f82645b);
        }
        return aVar;
    }

    public g.a g(int timeout, TimeUnit units) throws InterruptedException {
        g.a aVarF;
        this.f82650g.lockInterruptibly();
        long nanos = units.toNanos(timeout);
        while (true) {
            try {
                if (this.f82648e.get() != 0 && (aVarF = f()) != null) {
                    return aVarF;
                }
                if (nanos <= 0) {
                    this.f82650g.unlock();
                    return null;
                }
                try {
                    nanos = this.f82649f.awaitNanos(nanos);
                } catch (InterruptedException e11) {
                    this.f82649f.signal();
                    throw e11;
                }
            } finally {
                this.f82650g.unlock();
            }
        }
    }
}
