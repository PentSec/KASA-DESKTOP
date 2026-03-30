package com.tplink.hellotp.util.livedata;

import androidx.annotation.MainThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AppLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u0010\u0005\u001a\u00020\u0003H\u0003J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\bH\u0017J\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\bH\u0017J\u0019\u0010\u000f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\rR.\u0010\u0013\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\b0\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/util/livedata/AppLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MutableLiveData;", "Lpf0/j;", "b", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "observer", "observe", "value", "c", "(Ljava/lang/Object;)V", "removeObserver", "setValue", "", "Lkotlin/Pair;", "Ljava/util/List;", "observers", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AppLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Pair<LifecycleOwner, Observer<? super T>>> observers = new ArrayList();

    @MainThread
    private final void a() {
        Iterator<Pair<LifecycleOwner, Observer<? super T>>> it = this.observers.iterator();
        while (it.hasNext()) {
            removeObservers(it.next().getFirst());
        }
    }

    @MainThread
    private final void b() {
        for (Pair<LifecycleOwner, Observer<? super T>> pair : this.observers) {
            super.observe(pair.getFirst(), pair.getSecond());
        }
    }

    @MainThread
    public final void c(T value) {
        a();
        super.setValue(value);
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void observe(LifecycleOwner owner, Observer<? super T> observer) {
        j.h(owner, "owner");
        j.h(observer, "observer");
        this.observers.add(new Pair<>(owner, observer));
        super.observe(owner, observer);
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void removeObserver(Observer<? super T> observer) {
        j.h(observer, "observer");
        for (Pair<LifecycleOwner, Observer<? super T>> pair : this.observers) {
            if (j.c(pair.getSecond(), observer) && pair.getFirst().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                this.observers.remove(pair);
            }
        }
        super.removeObserver(observer);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T value) {
        super.setValue(value);
        if (hasObservers()) {
            return;
        }
        b();
    }
}
