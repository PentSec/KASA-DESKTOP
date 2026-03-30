package jf0;

import io.reactivex.internal.schedulers.ExecutorScheduler;
import io.reactivex.internal.schedulers.i;
import io.reactivex.internal.schedulers.j;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import ze0.w;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w f79994a = if0.a.h(new h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w f79995b = if0.a.e(new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final w f79996c = if0.a.f(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final w f79997d = j.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final w f79998e = if0.a.g(new f());

    /* JADX INFO: renamed from: jf0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Schedulers.java */
    static final class C0562a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f79999a = new io.reactivex.internal.schedulers.a();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class b implements Callable<w> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w call() throws Exception {
            return C0562a.f79999a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class c implements Callable<w> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w call() throws Exception {
            return d.f80000a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f80000a = new io.reactivex.internal.schedulers.d();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f80001a = new io.reactivex.internal.schedulers.e();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class f implements Callable<w> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w call() throws Exception {
            return e.f80001a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f80002a = new i();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class h implements Callable<w> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w call() throws Exception {
            return g.f80002a;
        }
    }

    public static w a() {
        return if0.a.q(f79995b);
    }

    public static w b(Executor executor) {
        return new ExecutorScheduler(executor, false);
    }

    public static w c() {
        return if0.a.s(f79996c);
    }

    public static w d() {
        return if0.a.t(f79998e);
    }

    public static w e() {
        return if0.a.v(f79994a);
    }

    public static w f() {
        return f79997d;
    }
}
