package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends TypeAdapter<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<T> f8230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<T> f8231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Gson f8232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.reflect.a<T> f8233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f8234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TreeTypeAdapter<T>.b f8235f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TypeAdapter<T> f8236g;

    private static final class SingleTypeFactory implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.reflect.a<?> f8237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f8239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n<?> f8240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final g<?> f8241e;

        SingleTypeFactory(Object obj, com.google.gson.reflect.a<?> aVar, boolean z11, Class<?> cls) {
            n<?> nVar = obj instanceof n ? (n) obj : null;
            this.f8240d = nVar;
            g<?> gVar = obj instanceof g ? (g) obj : null;
            this.f8241e = gVar;
            com.google.gson.internal.a.a((nVar == null && gVar == null) ? false : true);
            this.f8237a = aVar;
            this.f8238b = z11;
            this.f8239c = cls;
        }

        @Override // com.google.gson.o
        public <T> TypeAdapter<T> d(Gson gson, com.google.gson.reflect.a<T> aVar) {
            com.google.gson.reflect.a<?> aVar2 = this.f8237a;
            if (aVar2 != null ? aVar2.equals(aVar) || (this.f8238b && this.f8237a.getType() == aVar.getRawType()) : this.f8239c.isAssignableFrom(aVar.getRawType())) {
                return new TreeTypeAdapter(this.f8240d, this.f8241e, gson, aVar, this);
            }
            return null;
        }
    }

    private final class b implements m, f {
        private b() {
        }

        @Override // com.google.gson.m
        public h a(Object obj, Type type) {
            return TreeTypeAdapter.this.f8232c.B(obj, type);
        }

        @Override // com.google.gson.f
        public <R> R b(h hVar, Type type) throws JsonParseException {
            return (R) TreeTypeAdapter.this.f8232c.h(hVar, type);
        }

        @Override // com.google.gson.m
        public h c(Object obj) {
            return TreeTypeAdapter.this.f8232c.A(obj);
        }
    }

    public TreeTypeAdapter(n<T> nVar, g<T> gVar, Gson gson, com.google.gson.reflect.a<T> aVar, o oVar) {
        this.f8230a = nVar;
        this.f8231b = gVar;
        this.f8232c = gson;
        this.f8233d = aVar;
        this.f8234e = oVar;
    }

    private TypeAdapter<T> a() {
        TypeAdapter<T> typeAdapter = this.f8236g;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter<T> typeAdapterP = this.f8232c.p(this.f8234e, this.f8233d);
        this.f8236g = typeAdapterP;
        return typeAdapterP;
    }

    public static o b(com.google.gson.reflect.a<?> aVar, Object obj) {
        return new SingleTypeFactory(obj, aVar, aVar.getType() == aVar.getRawType(), null);
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        if (this.f8231b == null) {
            return a().read(jsonReader);
        }
        h hVarA = com.google.gson.internal.h.a(jsonReader);
        if (hVarA.l()) {
            return null;
        }
        return this.f8231b.deserialize(hVarA, this.f8233d.getType(), this.f8235f);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t11) throws IOException {
        n<T> nVar = this.f8230a;
        if (nVar == null) {
            a().write(jsonWriter, t11);
        } else if (t11 == null) {
            jsonWriter.nullValue();
        } else {
            com.google.gson.internal.h.b(nVar.serialize(t11, this.f8233d.getType(), this.f8235f), jsonWriter);
        }
    }
}
