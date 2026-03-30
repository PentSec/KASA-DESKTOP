package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
import retrofit2.c;

/* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f88089a;

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    class a implements c<Object, retrofit2.b<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f88090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f88091b;

        a(Type type, Executor executor) {
            this.f88090a = type;
            this.f88091b = executor;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f88090a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public retrofit2.b<Object> b(retrofit2.b<Object> bVar) {
            Executor executor = this.f88091b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    static final class b<T> implements retrofit2.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f88093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final retrofit2.b<T> f88094b;

        /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
        class a implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f88095a;

            a(d dVar) {
                this.f88095a = dVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void e(d dVar, Throwable th2) {
                dVar.a(b.this, th2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void f(d dVar, v vVar) {
                if (b.this.f88094b.isCanceled()) {
                    dVar.a(b.this, new IOException("Canceled"));
                } else {
                    dVar.b(b.this, vVar);
                }
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<T> bVar, final Throwable th2) {
                Executor executor = b.this.f88093a;
                final d dVar = this.f88095a;
                executor.execute(new Runnable() { // from class: retrofit2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f88100a.e(dVar, th2);
                    }
                });
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<T> bVar, final v<T> vVar) {
                Executor executor = b.this.f88093a;
                final d dVar = this.f88095a;
                executor.execute(new Runnable() { // from class: retrofit2.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f88097a.f(dVar, vVar);
                    }
                });
            }
        }

        b(Executor executor, retrofit2.b<T> bVar) {
            this.f88093a = executor;
            this.f88094b = bVar;
        }

        @Override // retrofit2.b
        public void cancel() {
            this.f88094b.cancel();
        }

        @Override // retrofit2.b
        public v<T> execute() throws IOException {
            return this.f88094b.execute();
        }

        @Override // retrofit2.b
        public void i(d<T> dVar) {
            Objects.requireNonNull(dVar, "callback == null");
            this.f88094b.i(new a(dVar));
        }

        @Override // retrofit2.b
        public boolean isCanceled() {
            return this.f88094b.isCanceled();
        }

        @Override // retrofit2.b
        public Request request() {
            return this.f88094b.request();
        }

        @Override // retrofit2.b
        public retrofit2.b<T> clone() {
            return new b(this.f88093a, this.f88094b.clone());
        }
    }

    g(Executor executor) {
        this.f88089a = executor;
    }

    @Override // retrofit2.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        if (c.a.c(type) != retrofit2.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(a0.g(0, (ParameterizedType) type), a0.l(annotationArr, y.class) ? null : this.f88089a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
