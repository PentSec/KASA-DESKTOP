package io.reactivex.internal.functions;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class Functions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final df0.l<Object, Object> f78859a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f78860b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final df0.a f78861c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final df0.g<Object> f78862d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final df0.g<Throwable> f78863e = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final df0.g<Throwable> f78864f = new u();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final df0.m f78865g = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final df0.n<Object> f78866h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final df0.n<Object> f78867i = new o();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Callable<Object> f78868j = new t();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Comparator<Object> f78869k = new s();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final df0.g<uk0.c> f78870l = new r();

    enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    static final class a<T> implements df0.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.a f78872a;

        a(df0.a aVar) {
            this.f78872a = aVar;
        }

        @Override // df0.g
        public void accept(T t11) throws Exception {
            this.f78872a.run();
        }
    }

    static final class b<T1, T2, R> implements df0.l<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.c<? super T1, ? super T2, ? extends R> f78873a;

        b(df0.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f78873a = cVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f78873a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    static final class c<T1, T2, T3, R> implements df0.l<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.h<T1, T2, T3, R> f78874a;

        c(df0.h<T1, T2, T3, R> hVar) {
            this.f78874a = hVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return this.f78874a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    static final class d<T1, T2, T3, T4, R> implements df0.l<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.i<T1, T2, T3, T4, R> f78875a;

        d(df0.i<T1, T2, T3, T4, R> iVar) {
            this.f78875a = iVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
            }
            return this.f78875a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3]);
        }
    }

    static final class e<T1, T2, T3, T4, T5, R> implements df0.l<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final df0.j<T1, T2, T3, T4, T5, R> f78876a;

        e(df0.j<T1, T2, T3, T4, T5, R> jVar) {
            this.f78876a = jVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
            }
            return this.f78876a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4]);
        }
    }

    static final class f<T1, T2, T3, T4, T5, T6, R> implements df0.l<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.k<T1, T2, T3, T4, T5, T6, R> f78877a;

        f(df0.k<T1, T2, T3, T4, T5, T6, R> kVar) {
            this.f78877a = kVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
            }
            return this.f78877a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5]);
        }
    }

    static final class g<T> implements Callable<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f78878a;

        g(int i11) {
            this.f78878a = i11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> call() throws Exception {
            return new ArrayList(this.f78878a);
        }
    }

    static final class h<T> implements df0.n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final df0.e f78879a;

        h(df0.e eVar) {
            this.f78879a = eVar;
        }

        @Override // df0.n
        public boolean test(T t11) throws Exception {
            return !this.f78879a.a();
        }
    }

    static final class i<T, U> implements df0.l<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<U> f78880a;

        i(Class<U> cls) {
            this.f78880a = cls;
        }

        @Override // df0.l
        public U apply(T t11) throws Exception {
            return this.f78880a.cast(t11);
        }
    }

    static final class n implements df0.g<Throwable> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            if0.a.r(th2);
        }
    }

    static final class o implements df0.n<Object> {
        o() {
        }

        @Override // df0.n
        public boolean test(Object obj) {
            return false;
        }
    }

    static final class q<T, U> implements Callable<U>, df0.l<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final U f78881a;

        q(U u11) {
            this.f78881a = u11;
        }

        @Override // df0.l
        public U apply(T t11) throws Exception {
            return this.f78881a;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f78881a;
        }
    }

    static final class r implements df0.g<uk0.c> {
        r() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(uk0.c cVar) throws Exception {
            cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
        }
    }

    static final class s implements Comparator<Object> {
        s() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class t implements Callable<Object> {
        t() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    static final class u implements df0.g<Throwable> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            if0.a.r(new OnErrorNotImplementedException(th2));
        }
    }

    static final class v implements df0.n<Object> {
        v() {
        }

        @Override // df0.n
        public boolean test(Object obj) {
            return true;
        }
    }

    public static <T> df0.g<T> a(df0.a aVar) {
        return new a(aVar);
    }

    public static <T> df0.n<T> b() {
        return (df0.n<T>) f78866h;
    }

    public static <T, U> df0.l<T, U> c(Class<U> cls) {
        return new i(cls);
    }

    public static <T> Callable<List<T>> d(int i11) {
        return new g(i11);
    }

    public static <T> Callable<Set<T>> e() {
        return HashSetCallable.INSTANCE;
    }

    public static <T> df0.g<T> f() {
        return (df0.g<T>) f78862d;
    }

    public static <T> df0.l<T, T> g() {
        return (df0.l<T, T>) f78859a;
    }

    public static <T> Callable<T> h(T t11) {
        return new q(t11);
    }

    public static <T, U> df0.l<T, U> i(U u11) {
        return new q(u11);
    }

    public static <T> df0.n<T> j(df0.e eVar) {
        return new h(eVar);
    }

    public static <T1, T2, R> df0.l<Object[], R> k(df0.c<? super T1, ? super T2, ? extends R> cVar) {
        ff0.a.e(cVar, "f is null");
        return new b(cVar);
    }

    public static <T1, T2, T3, R> df0.l<Object[], R> l(df0.h<T1, T2, T3, R> hVar) {
        ff0.a.e(hVar, "f is null");
        return new c(hVar);
    }

    public static <T1, T2, T3, T4, R> df0.l<Object[], R> m(df0.i<T1, T2, T3, T4, R> iVar) {
        ff0.a.e(iVar, "f is null");
        return new d(iVar);
    }

    public static <T1, T2, T3, T4, T5, R> df0.l<Object[], R> n(df0.j<T1, T2, T3, T4, T5, R> jVar) {
        ff0.a.e(jVar, "f is null");
        return new e(jVar);
    }

    public static <T1, T2, T3, T4, T5, T6, R> df0.l<Object[], R> o(df0.k<T1, T2, T3, T4, T5, T6, R> kVar) {
        ff0.a.e(kVar, "f is null");
        return new f(kVar);
    }

    static final class j implements df0.a {
        j() {
        }

        public String toString() {
            return "EmptyAction";
        }

        @Override // df0.a
        public void run() {
        }
    }

    static final class m implements Runnable {
        m() {
        }

        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static final class k implements df0.g<Object> {
        k() {
        }

        public String toString() {
            return "EmptyConsumer";
        }

        @Override // df0.g
        public void accept(Object obj) {
        }
    }

    static final class l implements df0.m {
        l() {
        }

        @Override // df0.m
        public void accept(long j11) {
        }
    }

    static final class p implements df0.l<Object, Object> {
        p() {
        }

        public String toString() {
            return "IdentityFunction";
        }

        @Override // df0.l
        public Object apply(Object obj) {
            return obj;
        }
    }
}
