package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;

/* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class e extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c.a f88081a = new e();

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class a<R> implements retrofit2.c<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f88082a;

        /* JADX INFO: renamed from: retrofit2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        private class C0706a implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture<R> f88083a;

            public C0706a(CompletableFuture<R> completableFuture) {
                this.f88083a = completableFuture;
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<R> bVar, Throwable th2) {
                this.f88083a.completeExceptionally(th2);
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<R> bVar, v<R> vVar) {
                if (vVar.f()) {
                    this.f88083a.complete(vVar.a());
                } else {
                    this.f88083a.completeExceptionally(new HttpException(vVar));
                }
            }
        }

        a(Type type) {
            this.f88082a = type;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f88082a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(retrofit2.b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.i(new C0706a(bVar2));
            return bVar2;
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.b<?> f88085a;

        b(retrofit2.b<?> bVar) {
            this.f88085a = bVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            if (z11) {
                this.f88085a.cancel();
            }
            return super.cancel(z11);
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class c<R> implements retrofit2.c<R, CompletableFuture<v<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f88086a;

        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        private class a implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture<v<R>> f88087a;

            public a(CompletableFuture<v<R>> completableFuture) {
                this.f88087a = completableFuture;
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<R> bVar, Throwable th2) {
                this.f88087a.completeExceptionally(th2);
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<R> bVar, v<R> vVar) {
                this.f88087a.complete(vVar);
            }
        }

        c(Type type) {
            this.f88086a = type;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f88086a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<v<R>> b(retrofit2.b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.i(new a(bVar2));
            return bVar2;
        }
    }

    e() {
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        if (c.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeB = c.a.b(0, (ParameterizedType) type);
        if (c.a.c(typeB) != v.class) {
            return new a(typeB);
        }
        if (typeB instanceof ParameterizedType) {
            return new c(c.a.b(0, (ParameterizedType) typeB));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
