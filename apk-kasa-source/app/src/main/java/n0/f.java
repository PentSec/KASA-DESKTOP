package n0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import y.g;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f83064a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f83065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g<T> f83066b;

        a(@NonNull Class<T> cls, @NonNull g<T> gVar) {
            this.f83065a = cls;
            this.f83066b = gVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f83065a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull g<Z> gVar) {
        this.f83064a.add(new a<>(cls, gVar));
    }

    @Nullable
    public synchronized <Z> g<Z> b(@NonNull Class<Z> cls) {
        int size = this.f83064a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a<?> aVar = this.f83064a.get(i11);
            if (aVar.a(cls)) {
                return (g<Z>) aVar.f83066b;
            }
        }
        return null;
    }
}
