package w3;

import com.google.common.base.l;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes2.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f91936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f91937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f91938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f91939d;

    /* JADX INFO: compiled from: Subscriber.java */
    static final class b extends h {
        @Override // w3.h
        void e(Object event) throws InvocationTargetException {
            synchronized (this) {
                super.e(event);
            }
        }

        private b(e bus, Object target, Method method) {
            super(bus, target, method);
        }
    }

    private i b(Object event) {
        return new i(this.f91936a, event, this.f91937b, this.f91938c);
    }

    static h c(e bus, Object listener, Method method) {
        return f(method) ? new h(bus, listener, method) : new b(bus, listener, method);
    }

    private static boolean f(Method method) {
        return method.getAnnotation(w3.a.class) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Object obj) {
        try {
            e(obj);
        } catch (InvocationTargetException e11) {
            this.f91936a.b(e11.getCause(), b(obj));
        }
    }

    final void d(final Object event) {
        this.f91939d.execute(new Runnable() { // from class: w3.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f91934a.g(event);
            }
        });
    }

    void e(Object event) throws InvocationTargetException {
        try {
            this.f91938c.invoke(this.f91937b, l.r(event));
        } catch (IllegalAccessException e11) {
            throw new Error("Method became inaccessible: " + event, e11);
        } catch (IllegalArgumentException e12) {
            throw new Error("Method rejected target/argument: " + event, e12);
        } catch (InvocationTargetException e13) {
            if (!(e13.getCause() instanceof Error)) {
                throw e13;
            }
            throw ((Error) e13.getCause());
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f91937b == hVar.f91937b && this.f91938c.equals(hVar.f91938c);
    }

    public final int hashCode() {
        return ((this.f91938c.hashCode() + 31) * 31) + System.identityHashCode(this.f91937b);
    }

    private h(e bus, Object target, Method method) {
        this.f91936a = bus;
        this.f91937b = l.r(target);
        this.f91938c = method;
        method.setAccessible(true);
        this.f91939d = bus.a();
    }
}
