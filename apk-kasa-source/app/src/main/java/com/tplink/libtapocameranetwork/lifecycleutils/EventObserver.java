package com.tplink.libtapocameranetwork.lifecycleutils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import p20.a;

/* JADX INFO: loaded from: classes6.dex */
public class EventObserver<T> implements Observer<a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Observer<T> f66764a;

    public EventObserver(@NonNull Observer<T> observer) {
        this.f66764a = observer;
    }

    @Override // androidx.lifecycle.Observer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onChanged(@Nullable a<T> aVar) {
        T tA;
        if (aVar == null || (tA = aVar.a()) == null) {
            return;
        }
        this.f66764a.onChanged(tA);
    }
}
