package w3;

import com.google.common.base.l;
import com.google.common.util.concurrent.o;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f91927f = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f91928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f91929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f91930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f91931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f91932e;

    /* JADX INFO: compiled from: EventBus.java */
    static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f91933a = new a();

        a() {
        }

        private static Logger b(i context) {
            return Logger.getLogger(e.class.getName() + "." + context.b().c());
        }

        private static String c(i context) {
            Method methodD = context.d();
            return "Exception thrown by subscriber method " + methodD.getName() + '(' + methodD.getParameterTypes()[0].getName() + ") on subscriber " + context.c() + " when dispatching event: " + context.a();
        }

        @Override // w3.j
        public void a(Throwable exception, i context) {
            Logger loggerB = b(context);
            Level level = Level.SEVERE;
            if (loggerB.isLoggable(level)) {
                loggerB.log(level, c(context), exception);
            }
        }
    }

    public e() {
        this("default");
    }

    final Executor a() {
        return this.f91929b;
    }

    void b(Throwable e11, i context) {
        l.r(e11);
        l.r(context);
        try {
            this.f91930c.a(e11, context);
        } catch (Throwable th2) {
            f91927f.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", th2, e11), th2);
        }
    }

    public final String c() {
        return this.f91928a;
    }

    public void d(Object event) {
        Iterator<h> itF = this.f91931d.f(event);
        if (itF.hasNext()) {
            this.f91932e.a(event, itF);
        } else {
            if (event instanceof c) {
                return;
            }
            d(new c(this, event));
        }
    }

    public void e(Object object) {
        this.f91931d.g(object);
    }

    public void f(Object object) {
        this.f91931d.h(object);
    }

    public String toString() {
        return com.google.common.base.g.b(this).j(this.f91928a).toString();
    }

    public e(String identifier) {
        this(identifier, o.a(), d.c(), a.f91933a);
    }

    e(String identifier, Executor executor, d dispatcher, j exceptionHandler) {
        this.f91931d = new k(this);
        this.f91928a = (String) l.r(identifier);
        this.f91929b = (Executor) l.r(executor);
        this.f91932e = (d) l.r(dispatcher);
        this.f91930c = (j) l.r(exceptionHandler);
    }
}
