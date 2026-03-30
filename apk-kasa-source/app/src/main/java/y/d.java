package y;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import r0.i;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f92956e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f92957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f92958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f92959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f92960d;

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t11, @NonNull MessageDigest messageDigest);
    }

    private d(@NonNull String str, @Nullable T t11, @NonNull b<T> bVar) {
        this.f92959c = i.b(str);
        this.f92957a = t11;
        this.f92958b = (b) i.d(bVar);
    }

    @NonNull
    public static <T> d<T> a(@NonNull String str, @Nullable T t11, @NonNull b<T> bVar) {
        return new d<>(str, t11, bVar);
    }

    @NonNull
    private static <T> b<T> b() {
        return (b<T>) f92956e;
    }

    @NonNull
    private byte[] d() {
        if (this.f92960d == null) {
            this.f92960d = this.f92959c.getBytes(y.b.f92954a);
        }
        return this.f92960d;
    }

    @NonNull
    public static <T> d<T> e(@NonNull String str) {
        return new d<>(str, null, b());
    }

    @NonNull
    public static <T> d<T> f(@NonNull String str, @NonNull T t11) {
        return new d<>(str, t11, b());
    }

    @Nullable
    public T c() {
        return this.f92957a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f92959c.equals(((d) obj).f92959c);
        }
        return false;
    }

    public void g(@NonNull T t11, @NonNull MessageDigest messageDigest) {
        this.f92958b.a(d(), t11, messageDigest);
    }

    public int hashCode() {
        return this.f92959c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f92959c + "'}";
    }

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // y.d.b
        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
