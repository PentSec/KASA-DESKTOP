package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes.dex */
public class q<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f2939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f2940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends g<Data, ResourceType, Transcode>> f2941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2942d;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<g<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f2939a = cls;
        this.f2940b = pool;
        this.f2941c = (List) r0.i.c(list);
        this.f2942d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, @NonNull y.e eVar2, int i11, int i12, g.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f2941c.size();
        s<Transcode> sVarA = null;
        for (int i13 = 0; i13 < size; i13++) {
            try {
                sVarA = this.f2941c.get(i13).a(eVar, i11, i12, eVar2, aVar);
            } catch (GlideException e11) {
                list.add(e11);
            }
            if (sVarA != null) {
                break;
            }
        }
        if (sVarA != null) {
            return sVarA;
        }
        throw new GlideException(this.f2942d, new ArrayList(list));
    }

    public s<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, @NonNull y.e eVar2, int i11, int i12, g.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) r0.i.d(this.f2940b.acquire());
        try {
            return b(eVar, eVar2, i11, i12, aVar, list);
        } finally {
            this.f2940b.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f2941c.toArray()) + '}';
    }
}
