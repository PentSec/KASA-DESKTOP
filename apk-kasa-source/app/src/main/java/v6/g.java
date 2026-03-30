package v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private static j f91229a = new h();

    private g() {
    }

    public static void a(@NonNull d dVar) {
        f91229a.h((d) k.a(dVar));
    }

    public static void b(@Nullable Object obj) {
        f91229a.b(obj);
    }

    public static void c(@NonNull String str, @Nullable Object... objArr) {
        f91229a.c(null, str, objArr);
    }

    public static void d(@Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        f91229a.c(th2, str, objArr);
    }

    public static void e(@NonNull String str, @Nullable Object... objArr) {
        f91229a.e(str, objArr);
    }

    public static void f(@Nullable String str) {
        f91229a.a(str);
    }

    public static j g(@Nullable String str) {
        return f91229a.f(str);
    }

    public static void h(@NonNull String str, @Nullable Object... objArr) {
        f91229a.j(str, objArr);
    }
}
