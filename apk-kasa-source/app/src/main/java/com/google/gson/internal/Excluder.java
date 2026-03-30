package com.google.gson.internal;

import androidx.databinding.library.baseAdapters.BR;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.o;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Excluder implements o, Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Excluder f8115g = new Excluder();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8119d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f8116a = -1.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8117b = BR.mapNameVisible;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8118c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<com.google.gson.a> f8120e = Collections.emptyList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<com.google.gson.a> f8121f = Collections.emptyList();

    private boolean g(Class<?> cls) {
        if (this.f8116a == -1.0d || s((z3.d) cls.getAnnotation(z3.d.class), (z3.e) cls.getAnnotation(z3.e.class))) {
            return (!this.f8118c && m(cls)) || k(cls);
        }
        return true;
    }

    private boolean h(Class<?> cls, boolean z11) {
        Iterator<com.google.gson.a> it = (z11 ? this.f8120e : this.f8121f).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean k(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean m(Class<?> cls) {
        return cls.isMemberClass() && !n(cls);
    }

    private boolean n(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean o(z3.d dVar) {
        return dVar == null || dVar.value() <= this.f8116a;
    }

    private boolean r(z3.e eVar) {
        return eVar == null || eVar.value() > this.f8116a;
    }

    private boolean s(z3.d dVar, z3.e eVar) {
        return o(dVar) && r(eVar);
    }

    @Override // com.google.gson.o
    public <T> TypeAdapter<T> d(final Gson gson, final com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean zG = g(rawType);
        final boolean z11 = zG || h(rawType, true);
        final boolean z12 = zG || h(rawType, false);
        if (z11 || z12) {
            return new TypeAdapter<T>() { // from class: com.google.gson.internal.Excluder.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private TypeAdapter<T> f8122a;

                private TypeAdapter<T> a() {
                    TypeAdapter<T> typeAdapter = this.f8122a;
                    if (typeAdapter != null) {
                        return typeAdapter;
                    }
                    TypeAdapter<T> typeAdapterP = gson.p(Excluder.this, aVar);
                    this.f8122a = typeAdapterP;
                    return typeAdapterP;
                }

                @Override // com.google.gson.TypeAdapter
                public T read(JsonReader jsonReader) throws IOException {
                    if (!z12) {
                        return a().read(jsonReader);
                    }
                    jsonReader.skipValue();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                public void write(JsonWriter jsonWriter, T t11) throws IOException {
                    if (z11) {
                        jsonWriter.nullValue();
                    } else {
                        a().write(jsonWriter, t11);
                    }
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new AssertionError(e11);
        }
    }

    public boolean f(Class<?> cls, boolean z11) {
        return g(cls) || h(cls, z11);
    }

    public boolean j(Field field, boolean z11) {
        z3.a aVar;
        if ((this.f8117b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f8116a != -1.0d && !s((z3.d) field.getAnnotation(z3.d.class), (z3.e) field.getAnnotation(z3.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f8119d && ((aVar = (z3.a) field.getAnnotation(z3.a.class)) == null || (!z11 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f8118c && m(field.getType())) || k(field.getType())) {
            return true;
        }
        List<com.google.gson.a> list = z11 ? this.f8120e : this.f8121f;
        if (list.isEmpty()) {
            return false;
        }
        com.google.gson.b bVar = new com.google.gson.b(field);
        Iterator<com.google.gson.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().b(bVar)) {
                return true;
            }
        }
        return false;
    }

    public Excluder u(com.google.gson.a aVar, boolean z11, boolean z12) {
        Excluder excluderClone = clone();
        if (z11) {
            ArrayList arrayList = new ArrayList(this.f8120e);
            excluderClone.f8120e = arrayList;
            arrayList.add(aVar);
        }
        if (z12) {
            ArrayList arrayList2 = new ArrayList(this.f8121f);
            excluderClone.f8121f = arrayList2;
            arrayList2.add(aVar);
        }
        return excluderClone;
    }
}
