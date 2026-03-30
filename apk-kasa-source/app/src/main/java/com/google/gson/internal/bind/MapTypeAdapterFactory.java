package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.h;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.d;
import com.google.gson.internal.e;
import com.google.gson.l;
import com.google.gson.o;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.b f8200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f8201b;

    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeAdapter<K> f8202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TypeAdapter<V> f8203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e<? extends Map<K, V>> f8204c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, e<? extends Map<K, V>> eVar) {
            this.f8202a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f8203b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f8204c = eVar;
        }

        private String a(h hVar) {
            if (!hVar.n()) {
                if (hVar.l()) {
                    return "null";
                }
                throw new AssertionError();
            }
            l lVarG = hVar.g();
            if (lVarG.r()) {
                return String.valueOf(lVarG.i());
            }
            if (lVarG.p()) {
                return Boolean.toString(lVarG.a());
            }
            if (lVarG.s()) {
                return lVarG.j();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map<K, V> mapA = this.f8204c.a();
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    K k11 = this.f8202a.read(jsonReader);
                    if (mapA.put(k11, this.f8203b.read(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k11);
                    }
                    jsonReader.endArray();
                }
                jsonReader.endArray();
            } else {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    d.INSTANCE.promoteNameToValue(jsonReader);
                    K k12 = this.f8202a.read(jsonReader);
                    if (mapA.put(k12, this.f8203b.read(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k12);
                    }
                }
                jsonReader.endObject();
            }
            return mapA;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!MapTypeAdapterFactory.this.f8201b) {
                jsonWriter.beginObject();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.f8203b.write(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i11 = 0;
            boolean z11 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                h jsonTree = this.f8202a.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z11 |= jsonTree.k() || jsonTree.m();
            }
            if (!z11) {
                jsonWriter.beginObject();
                int size = arrayList.size();
                while (i11 < size) {
                    jsonWriter.name(a((h) arrayList.get(i11)));
                    this.f8203b.write(jsonWriter, (V) arrayList2.get(i11));
                    i11++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.beginArray();
            int size2 = arrayList.size();
            while (i11 < size2) {
                jsonWriter.beginArray();
                com.google.gson.internal.h.b((h) arrayList.get(i11), jsonWriter);
                this.f8203b.write(jsonWriter, (V) arrayList2.get(i11));
                jsonWriter.endArray();
                i11++;
            }
            jsonWriter.endArray();
        }
    }

    public MapTypeAdapterFactory(com.google.gson.internal.b bVar, boolean z11) {
        this.f8200a = bVar;
        this.f8201b = z11;
    }

    private TypeAdapter<?> a(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f8251f : gson.n(com.google.gson.reflect.a.get(type));
    }

    @Override // com.google.gson.o
    public <T> TypeAdapter<T> d(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        Type[] typeArrJ = C$Gson$Types.j(type, C$Gson$Types.k(type));
        return new Adapter(gson, typeArrJ[0], a(gson, typeArrJ[0]), typeArrJ[1], gson.n(com.google.gson.reflect.a.get(typeArrJ[1])), this.f8200a.a(aVar));
    }
}
