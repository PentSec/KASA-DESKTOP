package p0;

import com.bumptech.glide.load.DataSource;
import p0.d;

/* JADX INFO: compiled from: NoTransition.java */
/* JADX INFO: loaded from: classes.dex */
public class c<R> implements d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c<?> f86123a = new c<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e<?> f86124b = new a();

    /* JADX INFO: compiled from: NoTransition.java */
    public static class a<R> implements e<R> {
        @Override // p0.e
        public d<R> a(DataSource dataSource, boolean z11) {
            return c.f86123a;
        }
    }

    public static <R> d<R> b() {
        return f86123a;
    }

    public static <R> e<R> c() {
        return (e<R>) f86124b;
    }

    @Override // p0.d
    public boolean a(Object obj, d.a aVar) {
        return false;
    }
}
