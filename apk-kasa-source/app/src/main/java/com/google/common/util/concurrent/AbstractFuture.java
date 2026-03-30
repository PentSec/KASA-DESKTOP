package com.google.common.util.concurrent;

import com.tplink.libtpmediastatistics.SSLClient;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFuture<V> extends x3.a implements l<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f7949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f7950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f7951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f7952g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f7953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile d f7954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile k f7955c;

    private static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f7956b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f7957a;

        Failure(Throwable exception) {
            this.f7957a = (Throwable) com.google.common.base.l.r(exception);
        }
    }

    private static abstract class b {
        private b() {
        }

        abstract boolean a(AbstractFuture<?> future, d expect, d update);

        abstract boolean b(AbstractFuture<?> future, Object expect, Object update);

        abstract boolean c(AbstractFuture<?> future, k expect, k update);

        abstract d d(AbstractFuture<?> future, d update);

        abstract k e(AbstractFuture<?> future, k update);

        abstract void f(k waiter, k newValue);

        abstract void g(k waiter, Thread newValue);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f7958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f7959d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f7960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f7961b;

        static {
            if (AbstractFuture.f7949d) {
                f7959d = null;
                f7958c = null;
            } else {
                f7959d = new c(false, null);
                f7958c = new c(true, null);
            }
        }

        c(boolean wasInterrupted, Throwable cause) {
            this.f7960a = wasInterrupted;
            this.f7961b = cause;
        }
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, Thread> f7966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, k> f7967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, k> f7968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, d> f7969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> f7970e;

        e(AtomicReferenceFieldUpdater<k, Thread> waiterThreadUpdater, AtomicReferenceFieldUpdater<k, k> waiterNextUpdater, AtomicReferenceFieldUpdater<AbstractFuture, k> waitersUpdater, AtomicReferenceFieldUpdater<AbstractFuture, d> listenersUpdater, AtomicReferenceFieldUpdater<AbstractFuture, Object> valueUpdater) {
            super();
            this.f7966a = waiterThreadUpdater;
            this.f7967b = waiterNextUpdater;
            this.f7968c = waitersUpdater;
            this.f7969d = listenersUpdater;
            this.f7970e = valueUpdater;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> future, d expect, d update) {
            return androidx.concurrent.futures.a.a(this.f7969d, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> future, Object expect, Object update) {
            return androidx.concurrent.futures.a.a(this.f7970e, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> future, k expect, k update) {
            return androidx.concurrent.futures.a.a(this.f7968c, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> future, d update) {
            return this.f7969d.getAndSet(future, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> future, k update) {
            return this.f7968c.getAndSet(future, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k waiter, k newValue) {
            this.f7967b.lazySet(waiter, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k waiter, Thread newValue) {
            this.f7966a.lazySet(waiter, newValue);
        }
    }

    private static final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractFuture<V> f7971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l<? extends V> f7972b;

        f(AbstractFuture<V> owner, l<? extends V> future) {
            this.f7971a = owner;
            this.f7972b = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractFuture) this.f7971a).f7953a != this) {
                return;
            }
            if (AbstractFuture.f7951f.b(this.f7971a, this, AbstractFuture.w(this.f7972b))) {
                AbstractFuture.t(this.f7971a, false);
            }
        }
    }

    private static final class g extends b {
        private g() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> future, d expect, d update) {
            synchronized (future) {
                if (((AbstractFuture) future).f7954b != expect) {
                    return false;
                }
                ((AbstractFuture) future).f7954b = update;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> future, Object expect, Object update) {
            synchronized (future) {
                if (((AbstractFuture) future).f7953a != expect) {
                    return false;
                }
                ((AbstractFuture) future).f7953a = update;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> future, k expect, k update) {
            synchronized (future) {
                if (((AbstractFuture) future).f7955c != expect) {
                    return false;
                }
                ((AbstractFuture) future).f7955c = update;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> future, d update) {
            d dVar;
            synchronized (future) {
                dVar = ((AbstractFuture) future).f7954b;
                if (dVar != update) {
                    ((AbstractFuture) future).f7954b = update;
                }
            }
            return dVar;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> future, k update) {
            k kVar;
            synchronized (future) {
                kVar = ((AbstractFuture) future).f7955c;
                if (kVar != update) {
                    ((AbstractFuture) future).f7955c = update;
                }
            }
            return kVar;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k waiter, k newValue) {
            waiter.f7981b = newValue;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k waiter, Thread newValue) {
            waiter.f7980a = newValue;
        }
    }

    interface h<V> extends l<V> {
    }

    static abstract class i<V> extends AbstractFuture<V> implements h<V> {
        i() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.l
        public void addListener(Runnable listener, Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public V get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j11, timeUnit);
        }
    }

    private static final class j extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f7973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f7974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f7975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f7976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f7977e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f7978f;

        class a implements PrivilegedExceptionAction<Unsafe> {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new a());
                }
                try {
                    f7975c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));
                    f7974b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("b"));
                    f7976d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));
                    f7977e = unsafe.objectFieldOffset(k.class.getDeclaredField("a"));
                    f7978f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                    f7973a = unsafe;
                } catch (NoSuchFieldException e11) {
                    throw new RuntimeException(e11);
                } catch (RuntimeException e12) {
                    throw e12;
                }
            } catch (PrivilegedActionException e13) {
                throw new RuntimeException("Could not initialize intrinsics", e13.getCause());
            }
        }

        private j() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> future, d expect, d update) {
            return com.google.common.util.concurrent.a.a(f7973a, future, f7974b, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> future, Object expect, Object update) {
            return com.google.common.util.concurrent.a.a(f7973a, future, f7976d, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> future, k expect, k update) {
            return com.google.common.util.concurrent.a.a(f7973a, future, f7975c, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> future, d update) {
            d dVar;
            do {
                dVar = ((AbstractFuture) future).f7954b;
                if (update == dVar) {
                    return dVar;
                }
            } while (!a(future, dVar, update));
            return dVar;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> future, k update) {
            k kVar;
            do {
                kVar = ((AbstractFuture) future).f7955c;
                if (update == kVar) {
                    return kVar;
                }
            } while (!c(future, kVar, update));
            return kVar;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k waiter, k newValue) {
            f7973a.putObject(waiter, f7978f, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k waiter, Thread newValue) {
            f7973a.putObject(waiter, f7977e, newValue);
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final k f7979c = new k(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f7980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile k f7981b;

        k(boolean unused) {
        }

        void a(k next) {
            AbstractFuture.f7951f.f(this, next);
        }

        void b() {
            Thread thread = this.f7980a;
            if (thread != null) {
                this.f7980a = null;
                LockSupport.unpark(thread);
            }
        }

        k() {
            AbstractFuture.f7951f.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.common.util.concurrent.AbstractFuture$a] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    static {
        boolean z11;
        b gVar;
        try {
            z11 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z11 = false;
        }
        f7949d = z11;
        f7950e = Logger.getLogger(AbstractFuture.class.getName());
        ?? r22 = 0;
        r22 = 0;
        try {
            gVar = new j();
            e = null;
        } catch (Error | RuntimeException e11) {
            e = e11;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            } catch (Error | RuntimeException e12) {
                gVar = new g();
                r22 = e12;
            }
        }
        f7951f = gVar;
        if (r22 != 0) {
            ?? r02 = f7950e;
            Level level = Level.SEVERE;
            r02.log(level, "UnsafeAtomicHelper is broken!", e);
            r02.log(level, "SafeAtomicHelper is broken!", r22);
        }
        f7952g = new Object();
    }

    protected AbstractFuture() {
    }

    private void B() {
        for (k kVarE = f7951f.e(this, k.f7979c); kVarE != null; kVarE = kVarE.f7981b) {
            kVarE.b();
        }
    }

    private void C(k node) {
        node.f7980a = null;
        while (true) {
            k kVar = this.f7955c;
            if (kVar == k.f7979c) {
                return;
            }
            k kVar2 = null;
            while (kVar != null) {
                k kVar3 = kVar.f7981b;
                if (kVar.f7980a != null) {
                    kVar2 = kVar;
                } else if (kVar2 != null) {
                    kVar2.f7981b = kVar3;
                    if (kVar2.f7980a == null) {
                        break;
                    }
                } else if (!f7951f.c(this, kVar, kVar3)) {
                    break;
                }
                kVar = kVar3;
            }
            return;
        }
    }

    private void m(StringBuilder builder) {
        try {
            Object objX = x(this);
            builder.append("SUCCESS, result=[");
            p(builder, objX);
            builder.append("]");
        } catch (CancellationException unused) {
            builder.append("CANCELLED");
        } catch (RuntimeException e11) {
            builder.append("UNKNOWN, cause=[");
            builder.append(e11.getClass());
            builder.append(" thrown from get()]");
        } catch (ExecutionException e12) {
            builder.append("FAILURE, cause=[");
            builder.append(e12.getCause());
            builder.append("]");
        }
    }

    private void n(StringBuilder builder) {
        String strA;
        int length = builder.length();
        builder.append("PENDING");
        Object obj = this.f7953a;
        if (obj instanceof f) {
            builder.append(", setFuture=[");
            q(builder, ((f) obj).f7972b);
            builder.append("]");
        } else {
            try {
                strA = com.google.common.base.p.a(A());
            } catch (RuntimeException | StackOverflowError e11) {
                strA = "Exception thrown from implementation: " + e11.getClass();
            }
            if (strA != null) {
                builder.append(", info=[");
                builder.append(strA);
                builder.append("]");
            }
        }
        if (isDone()) {
            builder.delete(length, builder.length());
            m(builder);
        }
    }

    private void p(StringBuilder builder, Object o11) {
        if (o11 == null) {
            builder.append("null");
        } else {
            if (o11 == this) {
                builder.append("this future");
                return;
            }
            builder.append(o11.getClass().getName());
            builder.append("@");
            builder.append(Integer.toHexString(System.identityHashCode(o11)));
        }
    }

    private void q(StringBuilder builder, Object o11) {
        try {
            if (o11 == this) {
                builder.append("this future");
            } else {
                builder.append(o11);
            }
        } catch (RuntimeException | StackOverflowError e11) {
            builder.append("Exception thrown from implementation: ");
            builder.append(e11.getClass());
        }
    }

    private static CancellationException r(String message, Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    private d s(d onto) {
        d dVar = onto;
        d dVarD = f7951f.d(this, d.f7962d);
        while (dVarD != null) {
            d dVar2 = dVarD.f7965c;
            dVarD.f7965c = dVar;
            dVar = dVarD;
            dVarD = dVar2;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void t(AbstractFuture<?> abstractFuture, boolean z11) {
        d dVar = null;
        while (true) {
            abstractFuture.B();
            if (z11) {
                abstractFuture.y();
                z11 = false;
            }
            abstractFuture.o();
            d dVarS = abstractFuture.s(dVar);
            while (dVarS != null) {
                dVar = dVarS.f7965c;
                Runnable runnable = dVarS.f7963a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof f) {
                    f fVar = (f) runnable2;
                    abstractFuture = fVar.f7971a;
                    if (((AbstractFuture) abstractFuture).f7953a == fVar) {
                        if (f7951f.b(abstractFuture, fVar, w(fVar.f7972b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVarS.f7964b;
                    Objects.requireNonNull(executor);
                    u(runnable2, executor);
                }
                dVarS = dVar;
            }
            return;
        }
    }

    private static void u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            f7950e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V v(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw r("Task was cancelled.", ((c) obj).f7961b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f7957a);
        }
        return obj == f7952g ? (V) p.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object w(l<?> future) {
        Throwable thA;
        if (future instanceof h) {
            Object cVar = ((AbstractFuture) future).f7953a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f7960a) {
                    cVar = cVar2.f7961b != null ? new c(false, cVar2.f7961b) : c.f7959d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((future instanceof x3.a) && (thA = x3.b.a((x3.a) future)) != null) {
            return new Failure(thA);
        }
        boolean zIsCancelled = future.isCancelled();
        if ((!f7949d) && zIsCancelled) {
            c cVar3 = c.f7959d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objX = x(future);
            if (!zIsCancelled) {
                return objX == null ? f7952g : objX;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future));
        } catch (Error e11) {
            e = e11;
            return new Failure(e);
        } catch (CancellationException e12) {
            if (zIsCancelled) {
                return new c(false, e12);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + future, e12));
        } catch (RuntimeException e13) {
            e = e13;
            return new Failure(e);
        } catch (ExecutionException e14) {
            if (!zIsCancelled) {
                return new Failure(e14.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future, e14));
        }
    }

    private static <V> V x(Future<V> future) throws ExecutionException {
        V v11;
        boolean z11 = false;
        while (true) {
            try {
                v11 = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return v11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String A() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected boolean D(V v11) {
        if (v11 == null) {
            v11 = (V) f7952g;
        }
        if (!f7951f.b(this, null, v11)) {
            return false;
        }
        t(this, false);
        return true;
    }

    protected boolean E(Throwable throwable) {
        if (!f7951f.b(this, null, new Failure((Throwable) com.google.common.base.l.r(throwable)))) {
            return false;
        }
        t(this, false);
        return true;
    }

    protected boolean F(l<? extends V> future) {
        Failure failure;
        com.google.common.base.l.r(future);
        Object obj = this.f7953a;
        if (obj == null) {
            if (future.isDone()) {
                if (!f7951f.b(this, null, w(future))) {
                    return false;
                }
                t(this, false);
                return true;
            }
            f fVar = new f(this, future);
            if (f7951f.b(this, null, fVar)) {
                try {
                    future.addListener(fVar, DirectExecutor.INSTANCE);
                } catch (Error | RuntimeException e11) {
                    try {
                        failure = new Failure(e11);
                    } catch (Error | RuntimeException unused) {
                        failure = Failure.f7956b;
                    }
                    f7951f.b(this, fVar, failure);
                }
                return true;
            }
            obj = this.f7953a;
        }
        if (obj instanceof c) {
            future.cancel(((c) obj).f7960a);
        }
        return false;
    }

    protected final boolean G() {
        Object obj = this.f7953a;
        return (obj instanceof c) && ((c) obj).f7960a;
    }

    @Override // x3.a
    protected final Throwable a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f7953a;
        if (obj instanceof Failure) {
            return ((Failure) obj).f7957a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.l
    public void addListener(Runnable listener, Executor executor) {
        d dVar;
        com.google.common.base.l.s(listener, "Runnable was null.");
        com.google.common.base.l.s(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f7954b) != d.f7962d) {
            d dVar2 = new d(listener, executor);
            do {
                dVar2.f7965c = dVar;
                if (f7951f.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f7954b;
                }
            } while (dVar != d.f7962d);
        }
        u(listener, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        c cVar;
        Object obj = this.f7953a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (f7949d) {
            cVar = new c(mayInterruptIfRunning, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = mayInterruptIfRunning ? c.f7958c : c.f7959d;
            Objects.requireNonNull(cVar);
        }
        AbstractFuture<V> abstractFuture = this;
        boolean z11 = false;
        while (true) {
            if (f7951f.b(abstractFuture, obj, cVar)) {
                t(abstractFuture, mayInterruptIfRunning);
                if (!(obj instanceof f)) {
                    return true;
                }
                l<? extends V> lVar = ((f) obj).f7972b;
                if (!(lVar instanceof h)) {
                    lVar.cancel(mayInterruptIfRunning);
                    return true;
                }
                abstractFuture = (AbstractFuture) lVar;
                obj = abstractFuture.f7953a;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = abstractFuture.f7953a;
                if (!(obj instanceof f)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f7953a;
        if ((obj != null) && (!(obj instanceof f))) {
            return v(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f7955c;
            if (kVar != k.f7979c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f7951f.c(this, kVar, kVar2)) {
                        do {
                            q.a(this, nanos);
                            if (Thread.interrupted()) {
                                C(kVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f7953a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return v(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        C(kVar2);
                    } else {
                        kVar = this.f7955c;
                    }
                } while (kVar != k.f7979c);
            }
            Object obj3 = this.f7953a;
            Objects.requireNonNull(obj3);
            return v(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f7953a;
            if ((obj4 != null) && (!(obj4 instanceof f))) {
                return v(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = unit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + timeout + SSLClient.WHITE_SPACE + unit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = unit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - unit.toNanos(jConvert);
            boolean z11 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + SSLClient.WHITE_SPACE + lowerCase;
                if (z11) {
                    str3 = str3 + SSLClient.COMMA;
                }
                str2 = str3 + SSLClient.WHITE_SPACE;
            }
            if (z11) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f7953a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof f)) & (this.f7953a != null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m(sb2);
        } else {
            n(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    final void z(Future<?> related) {
        if ((related != null) && isCancelled()) {
            related.cancel(G());
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f7962d = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f7963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f7964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d f7965c;

        d(Runnable task, Executor executor) {
            this.f7963a = task;
            this.f7964b = executor;
        }

        d() {
            this.f7963a = null;
            this.f7964b = null;
        }
    }

    protected void o() {
    }

    protected void y() {
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7953a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return v(obj2);
            }
            k kVar = this.f7955c;
            if (kVar != k.f7979c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f7951f.c(this, kVar, kVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7953a;
                            } else {
                                C(kVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return v(obj);
                    }
                    kVar = this.f7955c;
                } while (kVar != k.f7979c);
            }
            Object obj3 = this.f7953a;
            Objects.requireNonNull(obj3);
            return v(obj3);
        }
        throw new InterruptedException();
    }
}
