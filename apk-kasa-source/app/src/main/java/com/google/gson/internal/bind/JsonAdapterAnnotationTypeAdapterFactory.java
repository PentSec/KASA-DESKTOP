package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.g;
import com.google.gson.n;
import com.google.gson.o;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.b f8199a;

    public JsonAdapterAnnotationTypeAdapterFactory(com.google.gson.internal.b bVar) {
        this.f8199a = bVar;
    }

    TypeAdapter<?> a(com.google.gson.internal.b bVar, Gson gson, com.google.gson.reflect.a<?> aVar, z3.b bVar2) {
        TypeAdapter<?> treeTypeAdapter;
        Object objA = bVar.a(com.google.gson.reflect.a.get((Class) bVar2.value())).a();
        if (objA instanceof TypeAdapter) {
            treeTypeAdapter = (TypeAdapter) objA;
        } else if (objA instanceof o) {
            treeTypeAdapter = ((o) objA).d(gson, aVar);
        } else {
            boolean z11 = objA instanceof n;
            if (!z11 && !(objA instanceof g)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter<>(z11 ? (n) objA : null, objA instanceof g ? (g) objA : null, gson, aVar, null);
        }
        return (treeTypeAdapter == null || !bVar2.nullSafe()) ? treeTypeAdapter : treeTypeAdapter.nullSafe();
    }

    @Override // com.google.gson.o
    public <T> TypeAdapter<T> d(Gson gson, com.google.gson.reflect.a<T> aVar) {
        z3.b bVar = (z3.b) aVar.getRawType().getAnnotation(z3.b.class);
        if (bVar == null) {
            return null;
        }
        return (TypeAdapter<T>) a(this.f8199a, gson, aVar, bVar);
    }
}
