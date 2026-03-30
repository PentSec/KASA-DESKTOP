package n0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0612a<?>> f83050a = new ArrayList();

    /* JADX INFO: renamed from: n0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0612a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f83051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final y.a<T> f83052b;

        C0612a(@NonNull Class<T> cls, @NonNull y.a<T> aVar) {
            this.f83051a = cls;
            this.f83052b = aVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f83051a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull y.a<T> aVar) {
        this.f83050a.add(new C0612a<>(cls, aVar));
    }

    @Nullable
    public synchronized <T> y.a<T> b(@NonNull Class<T> cls) {
        for (C0612a<?> c0612a : this.f83050a) {
            if (c0612a.a(cls)) {
                return (y.a<T>) c0612a.f83052b;
            }
        }
        return null;
    }
}
