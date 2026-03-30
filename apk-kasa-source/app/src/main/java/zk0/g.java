package zk0;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.c;
import retrofit2.v;
import ze0.h;
import ze0.m;
import ze0.q;
import ze0.w;
import ze0.x;

/* JADX INFO: compiled from: RxJava2CallAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f93929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f93930b;

    private g(w wVar, boolean z11) {
        this.f93929a = wVar;
        this.f93930b = z11;
    }

    public static g d() {
        return new g(null, false);
    }

    public static g e() {
        return new g(null, true);
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, retrofit2.w wVar) {
        Type typeB;
        boolean z11;
        boolean z12;
        Class<?> clsC = c.a.c(type);
        if (clsC == ze0.a.class) {
            return new f(Void.class, this.f93929a, this.f93930b, false, true, false, false, false, true);
        }
        boolean z13 = clsC == h.class;
        boolean z14 = clsC == x.class;
        boolean z15 = clsC == m.class;
        if (clsC != q.class && !z13 && !z14 && !z15) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z13 ? !z14 ? z15 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeB2 = c.a.b(0, (ParameterizedType) type);
        Class<?> clsC2 = c.a.c(typeB2);
        if (clsC2 == v.class) {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeB = c.a.b(0, (ParameterizedType) typeB2);
            z12 = false;
            z11 = false;
        } else if (clsC2 != d.class) {
            typeB = typeB2;
            z11 = true;
            z12 = false;
        } else {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeB = c.a.b(0, (ParameterizedType) typeB2);
            z12 = true;
            z11 = false;
        }
        return new f(typeB, this.f93929a, this.f93930b, z12, z11, z13, z14, z15, false);
    }
}
