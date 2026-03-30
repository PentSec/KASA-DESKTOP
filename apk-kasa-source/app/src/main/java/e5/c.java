package e5;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import w4.d;

/* JADX INFO: compiled from: LRUCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f74942a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, d> f74943b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque<String> f74944c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74945d;

    public c(int i11) {
        this.f74945d = i11;
    }

    private void b(String str) {
        this.f74942a.lock();
        try {
            this.f74944c.addFirst(str);
        } finally {
            this.f74942a.unlock();
        }
    }

    private String c() {
        this.f74942a.lock();
        try {
            return this.f74944c.removeLast();
        } finally {
            this.f74942a.unlock();
        }
    }

    private void d(String str) {
        this.f74942a.lock();
        try {
            this.f74944c.removeFirstOccurrence(str);
            this.f74944c.addFirst(str);
        } finally {
            this.f74942a.unlock();
        }
    }

    @Override // e5.a
    public void a(String str, d dVar) {
        if (this.f74943b.put(str, dVar) != null) {
            d(str);
        } else {
            b(str);
        }
        if (this.f74943b.size() > this.f74945d) {
            this.f74943b.remove(c());
        }
    }

    @Override // e5.a
    public d get(String str) {
        d dVar = this.f74943b.get(str);
        if (dVar != null) {
            d(str);
        }
        return dVar;
    }

    public String toString() {
        return this.f74943b.toString();
    }
}
