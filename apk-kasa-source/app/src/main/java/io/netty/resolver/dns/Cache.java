package io.netty.resolver.dns;

import androidx.concurrent.futures.a;
import io.netty.channel.EventLoop;
import io.netty.util.concurrent.c;
import io.netty.util.internal.PlatformDependent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
abstract class Cache<E> {
    private final ConcurrentMap<String, Cache<E>.Entries> resolveCache = PlatformDependent.newConcurrentHashMap();
    private static final AtomicReferenceFieldUpdater<Entries, ScheduledFuture> FUTURE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Entries.class, ScheduledFuture.class, "expirationFuture");
    private static final ScheduledFuture<?> CANCELLED = new ScheduledFuture<Object>() { // from class: io.netty.resolver.dns.Cache.1
        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return Long.MIN_VALUE;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.lang.Comparable
        public int compareTo(Delayed delayed) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j11, TimeUnit timeUnit) {
            throw new UnsupportedOperationException();
        }
    };
    static final int MAX_SUPPORTED_TTL_SECS = (int) TimeUnit.DAYS.toSeconds(730);

    private final class Entries extends AtomicReference<List<E>> implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        volatile ScheduledFuture<?> expirationFuture;
        private final String hostname;

        Entries(String str) {
            super(Collections.emptyList());
            this.hostname = str;
        }

        private void scheduleCacheExpirationIfNeeded(int i11, EventLoop eventLoop) {
            while (true) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.FUTURE_UPDATER.get(this);
                if (scheduledFuture != null && scheduledFuture.getDelay(TimeUnit.SECONDS) <= i11) {
                    return;
                }
                c<?> cVarSchedule = eventLoop.schedule((Runnable) this, i11, TimeUnit.SECONDS);
                if (a.a(Cache.FUTURE_UPDATER, this, scheduledFuture, cVarSchedule)) {
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        return;
                    }
                    return;
                }
                cVarSchedule.cancel(true);
            }
        }

        void add(E e11, int i11, EventLoop eventLoop) {
            E e12;
            if (Cache.this.shouldReplaceAll(e11)) {
                set(Collections.singletonList(e11));
                scheduleCacheExpirationIfNeeded(i11, eventLoop);
                return;
            }
            while (true) {
                List<E> list = get();
                if (!list.isEmpty()) {
                    int i12 = 0;
                    if (!Cache.this.shouldReplaceAll(list.get(0))) {
                        ArrayList arrayList = new ArrayList(list.size() + 1);
                        while (true) {
                            e12 = list.get(i12);
                            if (Cache.this.equals(e11, e12)) {
                                arrayList.add(e11);
                                while (true) {
                                    i12++;
                                    if (i12 >= list.size()) {
                                        break;
                                    } else {
                                        arrayList.add(list.get(i12));
                                    }
                                }
                            } else {
                                arrayList.add(e12);
                                i12++;
                                if (i12 >= list.size()) {
                                    e12 = null;
                                    break;
                                }
                            }
                        }
                        if (e12 == null) {
                            arrayList.add(e11);
                        }
                        Cache.this.sortEntries(this.hostname, arrayList);
                        if (compareAndSet(list, Collections.unmodifiableList(arrayList))) {
                            scheduleCacheExpirationIfNeeded(i11, eventLoop);
                            return;
                        }
                    } else if (compareAndSet(list, Collections.singletonList(e11))) {
                        scheduleCacheExpirationIfNeeded(i11, eventLoop);
                        return;
                    }
                } else if (compareAndSet(list, Collections.singletonList(e11))) {
                    scheduleCacheExpirationIfNeeded(i11, eventLoop);
                    return;
                }
            }
        }

        boolean clearAndCancel() {
            if (getAndSet(Collections.emptyList()).isEmpty()) {
                return false;
            }
            ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.FUTURE_UPDATER.getAndSet(this, Cache.CANCELLED);
            if (scheduledFuture == null) {
                return true;
            }
            scheduledFuture.cancel(false);
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cache.this.resolveCache.remove(this.hostname, this);
            clearAndCancel();
        }
    }

    Cache() {
    }

    final void cache(String str, E e11, int i11, EventLoop eventLoop) {
        Cache<E>.Entries entriesPutIfAbsent;
        Cache<E>.Entries entries = this.resolveCache.get(str);
        if (entries == null && (entriesPutIfAbsent = this.resolveCache.putIfAbsent(str, (entries = new Entries(str)))) != null) {
            entries = entriesPutIfAbsent;
        }
        entries.add(e11, i11, eventLoop);
    }

    final void clear() {
        while (!this.resolveCache.isEmpty()) {
            Iterator<Map.Entry<String, Cache<E>.Entries>> it = this.resolveCache.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Cache<E>.Entries> next = it.next();
                it.remove();
                next.getValue().clearAndCancel();
            }
        }
    }

    protected abstract boolean equals(E e11, E e12);

    final List<? extends E> get(String str) {
        Cache<E>.Entries entries = this.resolveCache.get(str);
        if (entries == null) {
            return null;
        }
        return entries.get();
    }

    protected abstract boolean shouldReplaceAll(E e11);

    final int size() {
        return this.resolveCache.size();
    }

    final boolean clear(String str) {
        Cache<E>.Entries entriesRemove = this.resolveCache.remove(str);
        return entriesRemove != null && entriesRemove.clearAndCancel();
    }

    protected void sortEntries(String str, List<E> list) {
    }
}
