package org.greenrobot.greendao.identityscope;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.greendao.internal.LongHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class IdentityScopeLong<T> implements IdentityScope<Long, T> {
    private final LongHashMap<Reference<T>> map = new LongHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        } finally {
            this.lock.unlock();
        }
    }

    public T get2(long j11) {
        this.lock.lock();
        try {
            Reference<T> reference = this.map.get(j11);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    public T get2NoLock(long j11) {
        Reference<T> reference = this.map.get(j11);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void lock() {
        this.lock.lock();
    }

    public void put2(long j11, T t11) {
        this.lock.lock();
        try {
            this.map.put(j11, new WeakReference(t11));
        } finally {
            this.lock.unlock();
        }
    }

    public void put2NoLock(long j11, T t11) {
        this.map.put(j11, new WeakReference(t11));
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void reserveRoom(int i11) {
        this.map.reserveRoom(i11);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void unlock() {
        this.lock.unlock();
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public boolean detach(Long l11, T t11) {
        this.lock.lock();
        try {
            if (get(l11) != t11 || t11 == null) {
                this.lock.unlock();
                return false;
            }
            remove(l11);
            this.lock.unlock();
            return true;
        } catch (Throwable th2) {
            this.lock.unlock();
            throw th2;
        }
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public T get(Long l11) {
        return get2(l11.longValue());
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public T getNoLock(Long l11) {
        return get2NoLock(l11.longValue());
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void put(Long l11, T t11) {
        put2(l11.longValue(), t11);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void putNoLock(Long l11, T t11) {
        put2NoLock(l11.longValue(), t11);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Long l11) {
        this.lock.lock();
        try {
            this.map.remove(l11.longValue());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Iterable<Long> iterable) {
        this.lock.lock();
        try {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                this.map.remove(it.next().longValue());
            }
        } finally {
            this.lock.unlock();
        }
    }
}
