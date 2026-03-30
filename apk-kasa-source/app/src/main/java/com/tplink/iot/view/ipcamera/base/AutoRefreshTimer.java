package com.tplink.iot.view.ipcamera.base;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public class AutoRefreshTimer implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Timer f51702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f51703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f51704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f51705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f51706e;

    public interface a {
        void X();
    }

    private static class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final WeakReference<a> f51707a;

        b(@NonNull a aVar) {
            this.f51707a = new WeakReference<>(aVar);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a aVar = this.f51707a.get();
            if (aVar != null) {
                aVar.X();
            } else {
                cancel();
            }
        }
    }

    public AutoRefreshTimer(long j11, long j12, a aVar) {
        this.f51705d = j11;
        this.f51706e = j12;
        this.f51704c = aVar;
    }

    public void a(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void cancel() {
        b bVar = this.f51703b;
        if (bVar != null) {
            bVar.cancel();
            this.f51703b = null;
        }
        Timer timer = this.f51702a;
        if (timer != null) {
            timer.cancel();
            this.f51702a = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void schedule() {
        cancel();
        this.f51702a = new Timer();
        b bVar = new b(this.f51704c);
        this.f51703b = bVar;
        this.f51702a.schedule(bVar, this.f51705d, this.f51706e);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void teardown() {
        this.f51704c = null;
        cancel();
    }
}
