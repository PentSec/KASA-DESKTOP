package com.tplink.hellotp.ui.mvp;

import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.mvp.c;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: AbstractPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<V extends c> implements b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<V> f22623a;

    @Override // p4.a
    /* JADX INFO: renamed from: A8, reason: merged with bridge method [inline-methods] */
    public void D1(V v11) {
        this.f22623a = new WeakReference<>(v11);
    }

    @Nullable
    public V B8() {
        WeakReference<V> weakReference = this.f22623a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean C8() {
        WeakReference<V> weakReference = this.f22623a;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    @Override // p4.a
    public void s4(boolean z11) {
        WeakReference<V> weakReference = this.f22623a;
        if (weakReference != null) {
            weakReference.clear();
            this.f22623a = null;
        }
    }
}
