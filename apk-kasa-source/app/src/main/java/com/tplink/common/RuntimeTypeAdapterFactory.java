package com.tplink.common;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.o;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeTypeAdapterFactory<T> implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f10519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Class<?>> f10521c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, String> f10522d = new LinkedHashMap();

    private RuntimeTypeAdapterFactory(Class<?> cls, String str) {
        if (str == null || cls == null) {
            throw null;
        }
        this.f10519a = cls;
        this.f10520b = str;
    }

    public static <T> RuntimeTypeAdapterFactory<T> e(Class<T> cls) {
        return new RuntimeTypeAdapterFactory<>(cls, "type");
    }

    @Override // com.google.gson.o
    public <R> TypeAdapter<R> d(Gson gson, com.google.gson.reflect.a<R> aVar) {
        if (aVar.getRawType() != this.f10519a) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.f10521c.entrySet()) {
            TypeAdapter<T> typeAdapterP = gson.p(this, com.google.gson.reflect.a.get((Class) entry.getValue()));
            linkedHashMap.put(entry.getKey(), typeAdapterP);
            linkedHashMap2.put(entry.getValue(), typeAdapterP);
        }
        return new TypeAdapter<R>() { // from class: com.tplink.common.RuntimeTypeAdapterFactory.1
            @Override // com.google.gson.TypeAdapter
            public R read(JsonReader jsonReader) throws IOException {
                com.google.gson.h hVarA = com.google.gson.internal.h.a(jsonReader);
                com.google.gson.h hVarY = hVarA.f().y(RuntimeTypeAdapterFactory.this.f10520b);
                if (hVarY == null) {
                    throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f10519a + " because it does not define a field named " + RuntimeTypeAdapterFactory.this.f10520b);
                }
                String strJ = hVarY.j();
                TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap.get(strJ);
                if (typeAdapter != null) {
                    return (R) typeAdapter.fromJsonTree(hVarA);
                }
                throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f10519a + " subtype named " + strJ + "; did you forget to register a subtype?");
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, R r11) throws IOException {
                Class<?> cls = r11.getClass();
                String str = (String) RuntimeTypeAdapterFactory.this.f10522d.get(cls);
                TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap2.get(cls);
                if (typeAdapter == null) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
                }
                com.google.gson.j jVarF = typeAdapter.toJsonTree(r11).f();
                if (jVarF.v(RuntimeTypeAdapterFactory.this.f10520b)) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.this.f10520b);
                }
                com.google.gson.j jVar = new com.google.gson.j();
                jVar.o(RuntimeTypeAdapterFactory.this.f10520b, new com.google.gson.l(str));
                for (Map.Entry<String, com.google.gson.h> entry2 : jVarF.entrySet()) {
                    jVar.o(entry2.getKey(), entry2.getValue());
                }
                com.google.gson.internal.h.b(jVar, jsonWriter);
            }
        }.nullSafe();
    }

    public RuntimeTypeAdapterFactory<T> f(Class<? extends T> cls) {
        return g(cls, cls.getSimpleName());
    }

    public RuntimeTypeAdapterFactory<T> g(Class<? extends T> cls, String str) {
        if (cls == null || str == null) {
            throw null;
        }
        if (this.f10522d.containsKey(cls) || this.f10521c.containsKey(str)) {
            throw new IllegalArgumentException("types and labels must be unique");
        }
        this.f10521c.put(str, cls);
        this.f10522d.put(cls, str);
        return this;
    }
}
