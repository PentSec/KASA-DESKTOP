package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes2.dex */
class k<V> implements l<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l<?> f7995b = new k(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f7996c = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f7997a;

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class a<V> extends AbstractFuture.i<V> {
        a(Throwable thrown) {
            E(thrown);
        }
    }

    k(V value) {
        this.f7997a = value;
    }

    @Override // com.google.common.util.concurrent.l
    public void addListener(Runnable listener, Executor executor) {
        com.google.common.base.l.s(listener, "Runnable was null.");
        com.google.common.base.l.s(executor, "Executor was null.");
        try {
            executor.execute(listener);
        } catch (RuntimeException e11) {
            f7996c.log(Level.SEVERE, "RuntimeException while executing runnable " + listener + " with executor " + executor, (Throwable) e11);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f7997a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f7997a + "]]";
    }

    @Override // java.util.concurrent.Future
    public V get(long timeout, TimeUnit unit) throws ExecutionException {
        com.google.common.base.l.r(unit);
        return get();
    }
}
