package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.e;
import com.google.gson.internal.g;
import com.google.gson.o;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import z3.c;

/* JADX INFO: loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.b f8209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldNamingStrategy f8210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Excluder f8211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f8212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b4.b f8213e = b4.b.a();

    public static final class Adapter<T> extends TypeAdapter<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e<T> f8214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, b> f8215b;

        Adapter(e<T> eVar, Map<String, b> map) {
            this.f8214a = eVar;
            this.f8215b = map;
        }

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T tA = this.f8214a.a();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    b bVar = this.f8215b.get(jsonReader.nextName());
                    if (bVar == null || !bVar.f8225c) {
                        jsonReader.skipValue();
                    } else {
                        bVar.a(jsonReader, tA);
                    }
                }
                jsonReader.endObject();
                return tA;
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (IllegalStateException e12) {
                throw new JsonSyntaxException(e12);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t11) throws IOException {
            if (t11 == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (b bVar : this.f8215b.values()) {
                    if (bVar.c(t11)) {
                        jsonWriter.name(bVar.f8223a);
                        bVar.b(jsonWriter, t11);
                    }
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    class a extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Field f8216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f8217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ TypeAdapter f8218f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Gson f8219g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f8220h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f8221i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z11, boolean z12, Field field, boolean z13, TypeAdapter typeAdapter, Gson gson, com.google.gson.reflect.a aVar, boolean z14) {
            super(str, z11, z12);
            this.f8216d = field;
            this.f8217e = z13;
            this.f8218f = typeAdapter;
            this.f8219g = gson;
            this.f8220h = aVar;
            this.f8221i = z14;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        void a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException {
            Object obj2 = this.f8218f.read(jsonReader);
            if (obj2 == null && this.f8221i) {
                return;
            }
            this.f8216d.set(obj, obj2);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        void b(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException {
            (this.f8217e ? this.f8218f : new TypeAdapterRuntimeTypeWrapper(this.f8219g, this.f8218f, this.f8220h.getType())).write(jsonWriter, this.f8216d.get(obj));
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        public boolean c(Object obj) throws IllegalAccessException, IOException {
            return this.f8224b && this.f8216d.get(obj) != obj;
        }
    }

    static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f8223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f8224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f8225c;

        protected b(String str, boolean z11, boolean z12) {
            this.f8223a = str;
            this.f8224b = z11;
            this.f8225c = z12;
        }

        abstract void a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException;

        abstract void b(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException;

        abstract boolean c(Object obj) throws IllegalAccessException, IOException;
    }

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.b bVar, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f8209a = bVar;
        this.f8210b = fieldNamingStrategy;
        this.f8211c = excluder;
        this.f8212d = jsonAdapterAnnotationTypeAdapterFactory;
    }

    private b a(Gson gson, Field field, String str, com.google.gson.reflect.a<?> aVar, boolean z11, boolean z12) {
        boolean zA = g.a(aVar.getRawType());
        z3.b bVar = (z3.b) field.getAnnotation(z3.b.class);
        TypeAdapter<?> typeAdapterA = bVar != null ? this.f8212d.a(this.f8209a, gson, aVar, bVar) : null;
        boolean z13 = typeAdapterA != null;
        if (typeAdapterA == null) {
            typeAdapterA = gson.n(aVar);
        }
        return new a(str, z11, z12, field, z13, typeAdapterA, gson, aVar, zA);
    }

    static boolean c(Field field, boolean z11, Excluder excluder) {
        return (excluder.f(field.getType(), z11) || excluder.j(field, z11)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    private Map<String, b> e(Gson gson, com.google.gson.reflect.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = aVar.getType();
        com.google.gson.reflect.a<?> aVar2 = aVar;
        Class<?> rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            int length = declaredFields.length;
            boolean z11 = false;
            int i11 = 0;
            while (i11 < length) {
                Field field = declaredFields[i11];
                boolean zB = b(field, true);
                boolean zB2 = b(field, z11);
                if (zB || zB2) {
                    this.f8213e.b(field);
                    Type typeP = C$Gson$Types.p(aVar2.getType(), rawType, field.getGenericType());
                    List<String> listF = f(field);
                    int size = listF.size();
                    b bVar = null;
                    ?? r22 = z11;
                    while (r22 < size) {
                        String str = listF.get(r22);
                        boolean z12 = r22 != 0 ? z11 : zB;
                        ?? r202 = r22;
                        b bVar2 = bVar;
                        int i12 = size;
                        List<String> list = listF;
                        Field field2 = field;
                        bVar = bVar2 == null ? (b) linkedHashMap.put(str, a(gson, field, str, com.google.gson.reflect.a.get(typeP), z12, zB2)) : bVar2;
                        zB = z12;
                        listF = list;
                        size = i12;
                        field = field2;
                        z11 = false;
                        r22 = (r202 == true ? 1 : 0) + 1;
                    }
                    b bVar3 = bVar;
                    if (bVar3 != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar3.f8223a);
                    }
                }
                i11++;
                z11 = false;
            }
            aVar2 = com.google.gson.reflect.a.get(C$Gson$Types.p(aVar2.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = aVar2.getRawType();
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        c cVar = (c) field.getAnnotation(c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f8210b.translateName(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public boolean b(Field field, boolean z11) {
        return c(field, z11, this.f8211c);
    }

    @Override // com.google.gson.o
    public <T> TypeAdapter<T> d(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (Object.class.isAssignableFrom(rawType)) {
            return new Adapter(this.f8209a.a(aVar), e(gson, aVar, rawType));
        }
        return null;
    }
}
