package com.google.firebase.components;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public class Lazy<T> implements Provider<T> {
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance;
    private volatile Provider<T> provider;

    Lazy(T t11) {
        this.instance = UNINITIALIZED;
        this.instance = t11;
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        T t11 = (T) this.instance;
        Object obj = UNINITIALIZED;
        if (t11 == obj) {
            synchronized (this) {
                t11 = (T) this.instance;
                if (t11 == obj) {
                    t11 = this.provider.get();
                    this.instance = t11;
                    this.provider = null;
                }
            }
        }
        return t11;
    }

    @VisibleForTesting
    boolean isInitialized() {
        return this.instance != UNINITIALIZED;
    }

    public Lazy(Provider<T> provider) {
        this.instance = UNINITIALIZED;
        this.provider = provider;
    }
}
