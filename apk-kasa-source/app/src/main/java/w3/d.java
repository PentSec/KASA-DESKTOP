package w3;

import com.google.common.base.l;
import com.google.common.collect.q0;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: compiled from: Dispatcher.java */
    private static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ConcurrentLinkedQueue<a> f91920a;

        /* JADX INFO: compiled from: Dispatcher.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f91921a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final h f91922b;

            private a(Object event, h subscriber) {
                this.f91921a = event;
                this.f91922b = subscriber;
            }
        }

        private b() {
            this.f91920a = q0.b();
        }

        @Override // w3.d
        void a(Object event, Iterator<h> subscribers) {
            l.r(event);
            while (subscribers.hasNext()) {
                this.f91920a.add(new a(event, subscribers.next()));
            }
            while (true) {
                a aVarPoll = this.f91920a.poll();
                if (aVarPoll == null) {
                    return;
                } else {
                    aVarPoll.f91922b.d(aVarPoll.f91921a);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Dispatcher.java */
    private static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadLocal<Queue<C0778c>> f91923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ThreadLocal<Boolean> f91924b;

        /* JADX INFO: compiled from: Dispatcher.java */
        class a extends ThreadLocal<Queue<C0778c>> {
            a(final c this$0) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Queue<C0778c> initialValue() {
                return q0.a();
            }
        }

        /* JADX INFO: compiled from: Dispatcher.java */
        class b extends ThreadLocal<Boolean> {
            b(final c this$0) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean initialValue() {
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: renamed from: w3.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Dispatcher.java */
        private static final class C0778c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f91925a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Iterator<h> f91926b;

            private C0778c(Object event, Iterator<h> subscribers) {
                this.f91925a = event;
                this.f91926b = subscribers;
            }
        }

        private c() {
            this.f91923a = new a(this);
            this.f91924b = new b(this);
        }

        @Override // w3.d
        void a(Object event, Iterator<h> subscribers) {
            l.r(event);
            l.r(subscribers);
            Queue<C0778c> queue = this.f91923a.get();
            queue.offer(new C0778c(event, subscribers));
            if (this.f91924b.get().booleanValue()) {
                return;
            }
            this.f91924b.set(Boolean.TRUE);
            while (true) {
                try {
                    C0778c c0778cPoll = queue.poll();
                    if (c0778cPoll == null) {
                        return;
                    }
                    while (c0778cPoll.f91926b.hasNext()) {
                        ((h) c0778cPoll.f91926b.next()).d(c0778cPoll.f91925a);
                    }
                } finally {
                    this.f91924b.remove();
                    this.f91923a.remove();
                }
            }
        }
    }

    d() {
    }

    static d b() {
        return new b();
    }

    static d c() {
        return new c();
    }

    abstract void a(Object event, Iterator<h> subscribers);
}
