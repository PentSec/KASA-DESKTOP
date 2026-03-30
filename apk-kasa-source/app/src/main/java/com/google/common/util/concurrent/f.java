package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ForwardingListenableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f<V> extends e<V> implements l<V> {

    /* JADX INFO: compiled from: ForwardingListenableFuture.java */
    public static abstract class a<V> extends f<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l<V> f7992a;

        protected a(l<V> delegate) {
            this.f7992a = (l) com.google.common.base.l.r(delegate);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.x
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final l<V> delegate() {
            return this.f7992a;
        }
    }

    protected f() {
    }

    @Override // com.google.common.util.concurrent.l
    public void addListener(Runnable listener, Executor exec) {
        a().addListener(listener, exec);
    }

    /* JADX INFO: renamed from: b */
    protected abstract l<? extends V> a();
}
