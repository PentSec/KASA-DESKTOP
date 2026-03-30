package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.s;
import d0.n;
import d0.o;
import d0.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f2655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0.a f2656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n0.e f2657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n0.f f2658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f2659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k0.f f2660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n0.b f2661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n0.d f2662h = new n0.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n0.c f2663i = new n0.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f2664j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m11, @NonNull List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m11);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        Pools.Pool<List<Throwable>> poolE = s0.a.e();
        this.f2664j = poolE;
        this.f2655a = new p(poolE);
        this.f2656b = new n0.a();
        this.f2657c = new n0.e();
        this.f2658d = new n0.f();
        this.f2659e = new com.bumptech.glide.load.data.f();
        this.f2660f = new k0.f();
        this.f2661g = new n0.b();
        r(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f2657c.d(cls, cls2)) {
            for (Class cls5 : this.f2660f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.g(cls, cls4, cls5, this.f2657c.b(cls, cls4), this.f2660f.a(cls4, cls5), this.f2664j));
            }
        }
        return arrayList;
    }

    @NonNull
    public <Model, Data> Registry a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<Model, Data> oVar) {
        this.f2655a.a(cls, cls2, oVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry b(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull y.f<Data, TResource> fVar) {
        e("legacy_append", cls, cls2, fVar);
        return this;
    }

    @NonNull
    public <Data> Registry c(@NonNull Class<Data> cls, @NonNull y.a<Data> aVar) {
        this.f2656b.a(cls, aVar);
        return this;
    }

    @NonNull
    public <TResource> Registry d(@NonNull Class<TResource> cls, @NonNull y.g<TResource> gVar) {
        this.f2658d.a(cls, gVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull y.f<Data, TResource> fVar) {
        this.f2657c.a(str, fVar, cls, cls2);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f2661g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    @Nullable
    public <Data, TResource, Transcode> q<Data, TResource, Transcode> h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        q<Data, TResource, Transcode> qVarA = this.f2663i.a(cls, cls2, cls3);
        if (this.f2663i.c(qVarA)) {
            return null;
        }
        if (qVarA == null) {
            List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            qVarA = listF.isEmpty() ? null : new q<>(cls, cls2, cls3, listF, this.f2664j);
            this.f2663i.d(cls, cls2, cls3, qVarA);
        }
        return qVarA;
    }

    @NonNull
    public <Model> List<n<Model, ?>> i(@NonNull Model model) {
        return this.f2655a.d(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listA = this.f2662h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f2655a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f2657c.d(it.next(), cls2)) {
                    if (!this.f2660f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f2662h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    @NonNull
    public <X> y.g<X> k(@NonNull s<X> sVar) throws NoResultEncoderAvailableException {
        y.g<X> gVarB = this.f2658d.b(sVar.b());
        if (gVarB != null) {
            return gVarB;
        }
        throw new NoResultEncoderAvailableException(sVar.b());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.e<X> l(@NonNull X x11) {
        return this.f2659e.a(x11);
    }

    @NonNull
    public <X> y.a<X> m(@NonNull X x11) throws NoSourceEncoderAvailableException {
        y.a<X> aVarB = this.f2656b.b(x11.getClass());
        if (aVarB != null) {
            return aVarB;
        }
        throw new NoSourceEncoderAvailableException(x11.getClass());
    }

    public boolean n(@NonNull s<?> sVar) {
        return this.f2658d.b(sVar.b()) != null;
    }

    @NonNull
    public Registry o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f2661g.a(imageHeaderParser);
        return this;
    }

    @NonNull
    public Registry p(@NonNull e.a<?> aVar) {
        this.f2659e.b(aVar);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry q(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull k0.e<TResource, Transcode> eVar) {
        this.f2660f.c(cls, cls2, eVar);
        return this;
    }

    @NonNull
    public final Registry r(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f2657c.e(arrayList);
        return this;
    }
}
