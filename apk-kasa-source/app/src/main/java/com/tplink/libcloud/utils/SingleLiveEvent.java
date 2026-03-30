package com.tplink.libcloud.utils;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class SingleLiveEvent<T> extends MediatorLiveData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f65569a = new AtomicBoolean(false);

    class a implements Observer<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Observer f65570a;

        a(Observer observer) {
            this.f65570a = observer;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable T t11) {
            if (SingleLiveEvent.this.f65569a.compareAndSet(true, false)) {
                this.f65570a.onChanged(t11);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        if (hasActiveObservers()) {
            qb0.a.q("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(lifecycleOwner, new a(observer));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    @MainThread
    public void setValue(@Nullable T t11) {
        this.f65569a.set(true);
        super.setValue(t11);
    }
}
