package l70;

import io.reactivex.subjects.PublishSubject;

/* JADX INFO: compiled from: MessagePublisher.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81755a = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81756b = PublishSubject.x1().v1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81757c = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81758d = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81759e = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final io.reactivex.subjects.c<k70.d> f81760f = io.reactivex.subjects.a.x1().v1();

    public static io.reactivex.subjects.c<k70.d> a() {
        return f81757c;
    }

    public static io.reactivex.subjects.c<k70.d> b() {
        return f81756b;
    }

    public static io.reactivex.subjects.c<k70.d> c() {
        return f81755a;
    }

    public static void d(Throwable th2) {
        f81757c.onError(th2);
    }

    public static void e(k70.d dVar) {
        f81757c.onNext(dVar);
    }

    public static void f(k70.d dVar) {
        f81756b.onNext(dVar);
    }

    public static void g(Throwable th2) {
        f81755a.onError(th2);
    }

    public static void h(k70.d dVar) {
        f81755a.onNext(dVar);
    }
}
