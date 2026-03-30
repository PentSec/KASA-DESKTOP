package s7;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CloudRepositoryProviders.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static <T extends a> T a(@NonNull n7.b bVar, @NonNull Class<T> cls) {
        return (T) c(bVar).a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(@NonNull n7.b bVar) {
        if (bVar instanceof p7.d) {
            ((p7.d) bVar).a().a();
        }
        d.c(bVar);
    }

    public static p7.b c(@NonNull n7.b bVar) {
        return new p7.b(bVar, c.a(bVar));
    }
}
