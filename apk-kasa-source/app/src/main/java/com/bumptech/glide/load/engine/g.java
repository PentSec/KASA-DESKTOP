package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes.dex */
public class g<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends y.f<DataType, ResourceType>> f2860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k0.e<ResourceType, Transcode> f2861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f2862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2863e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        @NonNull
        s<ResourceType> a(@NonNull s<ResourceType> sVar);
    }

    public g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends y.f<DataType, ResourceType>> list, k0.e<ResourceType, Transcode> eVar, Pools.Pool<List<Throwable>> pool) {
        this.f2859a = cls;
        this.f2860b = list;
        this.f2861c = eVar;
        this.f2862d = pool;
        this.f2863e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    @NonNull
    private s<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull y.e eVar2) throws GlideException {
        List<Throwable> list = (List) r0.i.d(this.f2862d.acquire());
        try {
            return c(eVar, i11, i12, eVar2, list);
        } finally {
            this.f2862d.release(list);
        }
    }

    @NonNull
    private s<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull y.e eVar2, List<Throwable> list) throws GlideException {
        int size = this.f2860b.size();
        s<ResourceType> sVarB = null;
        for (int i13 = 0; i13 < size; i13++) {
            y.f<DataType, ResourceType> fVar = this.f2860b.get(i13);
            try {
                if (fVar.a(eVar.b(), eVar2)) {
                    sVarB = fVar.b(eVar.b(), i11, i12, eVar2);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e11) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + fVar, e11);
                }
                list.add(e11);
            }
            if (sVarB != null) {
                break;
            }
        }
        if (sVarB != null) {
            return sVarB;
        }
        throw new GlideException(this.f2863e, new ArrayList(list));
    }

    public s<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull y.e eVar2, a<ResourceType> aVar) throws GlideException {
        return this.f2861c.a(aVar.a(b(eVar, i11, i12, eVar2)), eVar2);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f2859a + ", decoders=" + this.f2860b + ", transcoder=" + this.f2861c + '}';
    }
}
