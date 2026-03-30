package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: DataRewinderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a<?> f2759b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f2760a = new HashMap();

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    class a implements e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public e<Object> a(@NonNull Object obj) {
            return new b(obj);
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<Object> getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    @NonNull
    public synchronized <T> e<T> a(@NonNull T t11) {
        e.a<?> aVar;
        r0.i.d(t11);
        aVar = this.f2760a.get(t11.getClass());
        if (aVar == null) {
            Iterator<e.a<?>> it = this.f2760a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e.a<?> next = it.next();
                if (next.getDataClass().isAssignableFrom(t11.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f2759b;
        }
        return (e<T>) aVar.a(t11);
    }

    public synchronized void b(@NonNull e.a<?> aVar) {
        this.f2760a.put(aVar.getDataClass(), aVar);
    }

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    private static final class b implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f2761a;

        b(@NonNull Object obj) {
            this.f2761a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        @NonNull
        public Object b() {
            return this.f2761a;
        }

        @Override // com.bumptech.glide.load.data.e
        public void a() {
        }
    }
}
