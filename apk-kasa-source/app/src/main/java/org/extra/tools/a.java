package org.extra.tools;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.extra.tools.ScreenBroadcastReceiver;

/* JADX INFO: compiled from: BroadcastUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements ScreenBroadcastReceiver.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<WeakReference<ScreenBroadcastReceiver.a>> f85499c = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f85500a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScreenBroadcastReceiver f85501b = null;

    /* JADX INFO: renamed from: org.extra.tools.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BroadcastUtil.java */
    private static class C0661a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f85502a = new a();
    }

    public static a a() {
        return C0661a.f85502a;
    }

    private void d() {
        synchronized (this.f85500a) {
            ArrayList arrayList = new ArrayList();
            for (WeakReference<ScreenBroadcastReceiver.a> weakReference : f85499c) {
                if (weakReference.get() == null) {
                    arrayList.add(weakReference);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f85499c.remove((WeakReference) it.next());
            }
        }
    }

    public void b() {
        if (this.f85501b != null) {
            return;
        }
        ScreenBroadcastReceiver screenBroadcastReceiver = new ScreenBroadcastReceiver(this);
        this.f85501b = screenBroadcastReceiver;
        screenBroadcastReceiver.b();
    }

    public void c(ScreenBroadcastReceiver.a aVar) {
        if (this.f85501b == null) {
            return;
        }
        d();
        if (aVar == null) {
            return;
        }
        synchronized (this.f85500a) {
            Iterator<WeakReference<ScreenBroadcastReceiver.a>> it = f85499c.iterator();
            while (it.hasNext()) {
                if (aVar == it.next().get()) {
                    return;
                }
            }
            f85499c.add(new WeakReference<>(aVar));
        }
    }

    public void e(ScreenBroadcastReceiver.a aVar) {
        if (this.f85501b == null) {
            return;
        }
        d();
        if (aVar == null) {
            return;
        }
        synchronized (this.f85500a) {
            WeakReference<ScreenBroadcastReceiver.a> weakReference = null;
            for (WeakReference<ScreenBroadcastReceiver.a> weakReference2 : f85499c) {
                if (aVar == weakReference2.get()) {
                    weakReference = weakReference2;
                }
            }
            if (weakReference != null) {
                f85499c.remove(weakReference);
            }
        }
    }

    @Override // org.extra.tools.ScreenBroadcastReceiver.a
    public void onScreenOff() {
        d();
        synchronized (this.f85500a) {
            for (int size = f85499c.size() - 1; size >= 0; size--) {
                ScreenBroadcastReceiver.a aVar = f85499c.get(size).get();
                if (aVar != null) {
                    aVar.onScreenOff();
                }
            }
        }
    }

    @Override // org.extra.tools.ScreenBroadcastReceiver.a
    public void onScreenOn() {
        d();
        synchronized (this.f85500a) {
            for (int size = f85499c.size() - 1; size >= 0; size--) {
                ScreenBroadcastReceiver.a aVar = f85499c.get(size).get();
                if (aVar != null) {
                    aVar.onScreenOn();
                }
            }
        }
    }
}
