package zk0;

import retrofit2.v;

/* JADX INFO: compiled from: Result.java */
/* JADX INFO: loaded from: classes8.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v<T> f93916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f93917b;

    private d(v<T> vVar, Throwable th2) {
        this.f93916a = vVar;
        this.f93917b = th2;
    }

    public static <T> d<T> a(Throwable th2) {
        if (th2 != null) {
            return new d<>(null, th2);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> d<T> b(v<T> vVar) {
        if (vVar != null) {
            return new d<>(vVar, null);
        }
        throw new NullPointerException("response == null");
    }
}
