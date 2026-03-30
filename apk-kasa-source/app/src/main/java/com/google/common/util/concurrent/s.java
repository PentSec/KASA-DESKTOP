package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s<V> extends AbstractFuture.i<V> {
    private s() {
    }

    public static <V> s<V> H() {
        return new s<>();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean D(V value) {
        return super.D(value);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean E(Throwable throwable) {
        return super.E(throwable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.l
    public /* bridge */ /* synthetic */ void addListener(Runnable listener, Executor executor) {
        super.addListener(listener, executor);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ boolean cancel(boolean mayInterruptIfRunning) {
        return super.cancel(mayInterruptIfRunning);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get() throws ExecutionException, InterruptedException {
        return super.get();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ boolean isCancelled() {
        return super.isCancelled();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ boolean isDone() {
        return super.isDone();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture.i, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return super.get(timeout, unit);
    }
}
