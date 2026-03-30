package n0;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import r0.h;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q<?, ?, ?> f83054c = new q<>(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new k0.g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayMap<h, q<?, ?, ?>> f83055a = new ArrayMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<h> f83056b = new AtomicReference<>();

    private h b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        h andSet = this.f83056b.getAndSet(null);
        if (andSet == null) {
            andSet = new h();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    @Nullable
    public <Data, TResource, Transcode> q<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        q<Data, TResource, Transcode> qVar;
        h hVarB = b(cls, cls2, cls3);
        synchronized (this.f83055a) {
            qVar = (q) this.f83055a.get(hVarB);
        }
        this.f83056b.set(hVarB);
        return qVar;
    }

    public boolean c(@Nullable q<?, ?, ?> qVar) {
        return f83054c.equals(qVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable q<?, ?, ?> qVar) {
        synchronized (this.f83055a) {
            ArrayMap<h, q<?, ?, ?>> arrayMap = this.f83055a;
            h hVar = new h(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f83054c;
            }
            arrayMap.put(hVar, qVar);
        }
    }
}
