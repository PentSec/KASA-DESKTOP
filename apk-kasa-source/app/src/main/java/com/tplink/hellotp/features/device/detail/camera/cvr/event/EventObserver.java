package com.tplink.hellotp.features.device.detail.camera.cvr.event;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import p20.a;

/* JADX INFO: loaded from: classes3.dex */
public class EventObserver<T> implements Observer<a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Observer<T> f12967a;

    @Override // androidx.lifecycle.Observer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onChanged(@Nullable a<T> aVar) {
        T tA;
        if (aVar == null || (tA = aVar.a()) == null) {
            return;
        }
        this.f12967a.onChanged(tA);
    }
}
