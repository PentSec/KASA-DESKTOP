package com.tplink.iot.view.ipcamera.onboardingv2;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class RxAutoRefreshTimer implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f52018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f52019b = new ArrayList();

    public interface a {
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f52020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f52021b;

        static /* synthetic */ a c(b bVar) {
            bVar.getClass();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(b bVar, Long l11) throws Exception {
        qb0.a.d("wcwj", "schedule" + bVar.toString());
        b.c(bVar);
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void cancel() {
        io.reactivex.disposables.a aVar = this.f52018a;
        if (aVar != null) {
            aVar.dispose();
            this.f52018a = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void schedule() {
        this.f52018a = new io.reactivex.disposables.a();
        for (final b bVar : this.f52019b) {
            this.f52018a.c(ze0.q.c0(bVar.f52020a, bVar.f52021b, TimeUnit.MILLISECONDS).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.g2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    RxAutoRefreshTimer.b(bVar, (Long) obj);
                }
            }));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void tearDown() {
        cancel();
        List<b> list = this.f52019b;
        if (list != null) {
            list.clear();
            this.f52019b = null;
        }
        this.f52018a = null;
    }
}
