package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.l;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ListenerSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f6655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f6656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<T> f6657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f6658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<Runnable> f6659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f6660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6661g;

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface a<T> {
        void invoke(T listener);
    }

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface b<T> {
        void a(T listener, l eventFlags);
    }

    /* JADX INFO: compiled from: ListenerSet.java */
    private static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f6662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l.b f6663b = new l.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6665d;

        public c(T listener) {
            this.f6662a = listener;
        }

        public void a(int eventFlag, a<T> event) {
            if (this.f6665d) {
                return;
            }
            if (eventFlag != -1) {
                this.f6663b.a(eventFlag);
            }
            this.f6664c = true;
            event.invoke(this.f6662a);
        }

        public void b(b<T> event) {
            if (this.f6665d || !this.f6664c) {
                return;
            }
            l lVarE = this.f6663b.e();
            this.f6663b = new l.b();
            this.f6664c = false;
            event.a(this.f6662a, lVarE);
        }

        public void c(b<T> event) {
            this.f6665d = true;
            if (this.f6664c) {
                event.a(this.f6662a, this.f6663b.e());
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || c.class != other.getClass()) {
                return false;
            }
            return this.f6662a.equals(((c) other).f6662a);
        }

        public int hashCode() {
            return this.f6662a.hashCode();
        }
    }

    public r(Looper looper, com.google.android.exoplayer2.util.c clock, b<T> iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(Message message) {
        Iterator<c<T>> it = this.f6658d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f6657c);
            if (this.f6656b.b(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(CopyOnWriteArraySet copyOnWriteArraySet, int i11, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i11, aVar);
        }
    }

    public void c(T listener) {
        if (this.f6661g) {
            return;
        }
        com.google.android.exoplayer2.util.a.e(listener);
        this.f6658d.add(new c<>(listener));
    }

    @CheckResult
    public r<T> d(Looper looper, b<T> iterationFinishedEvent) {
        return new r<>(this.f6658d, looper, this.f6655a, iterationFinishedEvent);
    }

    public void e() {
        if (this.f6660f.isEmpty()) {
            return;
        }
        if (!this.f6656b.b(0)) {
            n nVar = this.f6656b;
            nVar.f(nVar.a(0));
        }
        boolean z11 = !this.f6659e.isEmpty();
        this.f6659e.addAll(this.f6660f);
        this.f6660f.clear();
        if (z11) {
            return;
        }
        while (!this.f6659e.isEmpty()) {
            this.f6659e.peekFirst().run();
            this.f6659e.removeFirst();
        }
    }

    public void h(final int eventFlag, final a<T> event) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f6658d);
        this.f6660f.add(new Runnable() { // from class: com.google.android.exoplayer2.util.q
            @Override // java.lang.Runnable
            public final void run() {
                r.g(copyOnWriteArraySet, eventFlag, event);
            }
        });
    }

    public void i() {
        Iterator<c<T>> it = this.f6658d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f6657c);
        }
        this.f6658d.clear();
        this.f6661g = true;
    }

    public void j(T listener) {
        for (c<T> cVar : this.f6658d) {
            if (cVar.f6662a.equals(listener)) {
                cVar.c(this.f6657c);
                this.f6658d.remove(cVar);
            }
        }
    }

    public void k(int eventFlag, a<T> event) {
        h(eventFlag, event);
        e();
    }

    private r(CopyOnWriteArraySet<c<T>> listeners, Looper looper, com.google.android.exoplayer2.util.c clock, b<T> iterationFinishedEvent) {
        this.f6655a = clock;
        this.f6658d = listeners;
        this.f6657c = iterationFinishedEvent;
        this.f6659e = new ArrayDeque<>();
        this.f6660f = new ArrayDeque<>();
        this.f6656b = clock.c(looper, new Handler.Callback() { // from class: com.google.android.exoplayer2.util.p
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f6651a.f(message);
            }
        });
    }
}
