package b0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: DiskCacheWriteLocker.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f910a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f911b = new b();

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f912a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f913b;

        a() {
        }
    }

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f914a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f914a) {
                aVarPoll = this.f914a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f914a) {
                if (this.f914a.size() < 10) {
                    this.f914a.offer(aVar);
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            aVarA = this.f910a.get(str);
            if (aVarA == null) {
                aVarA = this.f911b.a();
                this.f910a.put(str, aVarA);
            }
            aVarA.f913b++;
        }
        aVarA.f912a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) r0.i.d(this.f910a.get(str));
            int i11 = aVar.f913b;
            if (i11 < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f913b);
            }
            int i12 = i11 - 1;
            aVar.f913b = i12;
            if (i12 == 0) {
                a aVarRemove = this.f910a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                this.f911b.b(aVarRemove);
            }
        }
        aVar.f912a.unlock();
    }
}
