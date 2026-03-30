package com.tplink.libtapocameranetwork.model;

import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeAdapters.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\n\u0010\u0001\u001a\u00020\u0000*\u00020\u0000\u001a\n\u0010\u0002\u001a\u00020\u0000*\u00020\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004\"#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/google/gson/l;", "encode", "decode", "Lcom/google/gson/h;", "Lkotlin/Function1;", "transform", "map", "Lcom/google/gson/n;", "Lcom/tplink/libtapocameranetwork/model/Wrapper;", "", "wrapperSerializer", "Lcom/google/gson/n;", "getWrapperSerializer", "()Lcom/google/gson/n;", "Lcom/google/gson/g;", "wrapperDeserializer", "Lcom/google/gson/g;", "getWrapperDeserializer", "()Lcom/google/gson/g;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "wrapperListSerializer", "getWrapperListSerializer", "wrapperListDeserializer", "getWrapperListDeserializer", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xs = "com/tplink/libtapocameranetwork/model/TypeAdapter")
final /* synthetic */ class TypeAdapter__TypeAdaptersKt {
    private static final n<Wrapper<Object>> wrapperSerializer = new n() { // from class: com.tplink.libtapocameranetwork.model.a
        @Override // com.google.gson.n
        public final h serialize(Object obj, Type type, m mVar) {
            return TypeAdapter__TypeAdaptersKt.wrapperSerializer$lambda$0$TypeAdapter__TypeAdaptersKt((Wrapper) obj, type, mVar);
        }
    };
    private static final g<Wrapper<Object>> wrapperDeserializer = new g() { // from class: com.tplink.libtapocameranetwork.model.b
        @Override // com.google.gson.g
        public final Object deserialize(h hVar, Type type, f fVar) {
            return TypeAdapter__TypeAdaptersKt.wrapperDeserializer$lambda$1$TypeAdapter__TypeAdaptersKt(hVar, type, fVar);
        }
    };
    private static final n<Wrappers> wrapperListSerializer = new n() { // from class: com.tplink.libtapocameranetwork.model.c
        @Override // com.google.gson.n
        public final h serialize(Object obj, Type type, m mVar) {
            return TypeAdapter__TypeAdaptersKt.wrapperListSerializer$lambda$2$TypeAdapter__TypeAdaptersKt((Wrappers) obj, type, mVar);
        }
    };
    private static final g<Wrappers> wrapperListDeserializer = new g() { // from class: com.tplink.libtapocameranetwork.model.d
        @Override // com.google.gson.g
        public final Object deserialize(h hVar, Type type, f fVar) {
            return TypeAdapter__TypeAdaptersKt.wrapperListDeserializer$lambda$4$TypeAdapter__TypeAdaptersKt(hVar, type, fVar);
        }
    };

    public static final l decode(l lVar) {
        j.h(lVar, "<this>");
        if (!lVar.s()) {
            return lVar;
        }
        try {
            String asString = lVar.j();
            j.g(asString, "asString");
            return new l(a30.g.b(asString));
        } catch (Exception unused) {
            return lVar;
        }
    }

    public static final l encode(l lVar) {
        j.h(lVar, "<this>");
        if (!lVar.s()) {
            return lVar;
        }
        try {
            String asString = lVar.j();
            j.g(asString, "asString");
            return new l(a30.g.c(asString));
        } catch (Exception unused) {
            return lVar;
        }
    }

    public static final g<Wrapper<Object>> getWrapperDeserializer() {
        return wrapperDeserializer;
    }

    public static final g<Wrappers> getWrapperListDeserializer() {
        return wrapperListDeserializer;
    }

    public static final n<Wrappers> getWrapperListSerializer() {
        return wrapperListSerializer;
    }

    public static final n<Wrapper<Object>> getWrapperSerializer() {
        return wrapperSerializer;
    }

    public static final h map(h hVar, yf0.l<? super l, l> transform) {
        j.h(hVar, "<this>");
        j.h(transform, "transform");
        if (hVar instanceof l) {
            return transform.invoke(hVar);
        }
        if (hVar instanceof e) {
            e eVar = new e();
            for (h item : (e) hVar) {
                j.g(item, "item");
                eVar.o(TypeAdapter.map(item, transform));
            }
            return eVar;
        }
        if (!(hVar instanceof com.google.gson.j)) {
            return hVar;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        for (Map.Entry<String, h> entry : ((com.google.gson.j) hVar).entrySet()) {
            j.g(entry, "entrySet()");
            String key = entry.getKey();
            h v11 = entry.getValue();
            j.g(v11, "v");
            jVar.o(key, TypeAdapter.map(v11, transform));
        }
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wrapper wrapperDeserializer$lambda$1$TypeAdapter__TypeAdaptersKt(h hVar, Type type, f fVar) {
        com.google.gson.j jVarF = hVar.f();
        j.f(type, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        Set<String> setX = jVarF.x();
        j.g(setX, "jsonObj.keySet()");
        String module = (String) CollectionsKt___CollectionsKt.K(setX);
        com.google.gson.j jVarF2 = jVarF.s(module).f();
        Set<String> setX2 = jVarF2.x();
        j.g(setX2, "subJson.keySet()");
        String section = (String) CollectionsKt___CollectionsKt.K(setX2);
        h hVarS = jVarF2.s(section);
        j.g(module, "module");
        j.g(section, "section");
        Object objB = fVar.b(hVarS, type2);
        j.g(objB, "context.deserialize(element, itemType)");
        return new Wrapper(module, section, objB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wrappers wrapperListDeserializer$lambda$4$TypeAdapter__TypeAdaptersKt(h hVar, Type type, f fVar) {
        Object next;
        com.google.gson.j jsonObj = hVar.f();
        ArrayList arrayList = new ArrayList(0);
        Wrappers wrappers = new Wrappers(arrayList);
        if (jsonObj.x().contains(Module.DATA.getValue())) {
            return wrappers;
        }
        Set<Map.Entry<String, h>> setEntrySet = jsonObj.entrySet();
        j.g(setEntrySet, "jsonObj.entrySet()");
        Iterator<T> it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (((h) entry.getValue()).n() || ((h) entry.getValue()).k()) {
                break;
            }
        }
        if (next != null) {
            Module module = Module.EMPTY;
            Section section = Section.EMPTY;
            j.g(jsonObj, "jsonObj");
            arrayList.add(new Wrapper(module, section, jsonObj));
            return new Wrappers(arrayList);
        }
        if (jsonObj.x().contains(Module.RESPONSE_DATA.getValue())) {
            Module module2 = Module.EMPTY;
            Section section2 = Section.EMPTY;
            j.g(jsonObj, "jsonObj");
            arrayList.add(new Wrapper(module2, section2, jsonObj));
            return wrappers;
        }
        if (jsonObj.size() == 1) {
            String[] singles = Module.INSTANCE.getSingles();
            Set<String> setX = jsonObj.x();
            j.g(setX, "jsonObj.keySet()");
            if (kotlin.collections.m.o(singles, CollectionsKt___CollectionsKt.K(setX))) {
                Set<String> setX2 = jsonObj.x();
                j.g(setX2, "jsonObj.keySet()");
                String moduleName = (String) CollectionsKt___CollectionsKt.K(setX2);
                j.g(moduleName, "moduleName");
                Set<Map.Entry<String, h>> setEntrySet2 = jsonObj.entrySet();
                j.g(setEntrySet2, "jsonObj.entrySet()");
                Object value = ((Map.Entry) CollectionsKt___CollectionsKt.K(setEntrySet2)).getValue();
                j.g(value, "jsonObj.entrySet().first().value");
                arrayList.add(new Wrapper(moduleName, moduleName, value));
                return wrappers;
            }
        }
        for (Map.Entry<String, h> entry2 : jsonObj.entrySet()) {
            j.g(entry2, "jsonObj.entrySet()");
            String k11 = entry2.getKey();
            h value2 = entry2.getValue();
            for (Map.Entry<String, h> entry3 : value2.f().entrySet()) {
                j.g(entry3, "v.asJsonObject.entrySet()");
                String ki2 = entry3.getKey();
                h value3 = entry3.getValue();
                try {
                    j.g(k11, "k");
                    j.g(ki2, "ki");
                    Object objB = fVar.b(value3, TypeDispatcher.INSTANCE.getRawType(k11, ki2));
                    j.g(objB, "context.deserialize(vi, …atcher.getRawType(k, ki))");
                    arrayList.add(new Wrapper(k11, ki2, objB));
                } catch (Exception unused) {
                    j.g(k11, "k");
                    j.g(ki2, "ki");
                    Object objB2 = fVar.b(value2, TypeDispatcher.INSTANCE.getRawType(k11, ki2));
                    j.g(objB2, "context.deserialize(v, T…atcher.getRawType(k, ki))");
                    arrayList.add(new Wrapper(k11, ki2, objB2));
                }
            }
        }
        return wrappers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h wrapperListSerializer$lambda$2$TypeAdapter__TypeAdaptersKt(Wrappers wrappers, Type type, m mVar) {
        com.google.gson.j jVar;
        com.google.gson.j jVar2 = new com.google.gson.j();
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            h hVarS = jVar2.s(wrapper.getModule());
            if (j.c(wrapper.getSection(), Section.EMPTY.getValue())) {
                jVar2.o(wrapper.getModule(), mVar.c(wrapper.getData()));
            } else {
                if (hVarS != null) {
                    jVar = hVarS.f();
                    j.g(jVar, "module.asJsonObject");
                } else {
                    jVar = new com.google.gson.j();
                    jVar2.o(wrapper.getModule(), jVar);
                }
                jVar.o(wrapper.getSection(), mVar.c(wrapper.getData()));
            }
        }
        return jVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h wrapperSerializer$lambda$0$TypeAdapter__TypeAdaptersKt(Wrapper wrapper, Type type, m mVar) {
        com.google.gson.j jVar = new com.google.gson.j();
        if (j.c(wrapper.getSection(), Section.EMPTY.getValue())) {
            jVar.o(wrapper.getModule(), mVar.c(wrapper.getData()));
        } else {
            com.google.gson.j jVar2 = new com.google.gson.j();
            jVar2.o(wrapper.getSection(), mVar.c(wrapper.getData()));
            jVar.o(wrapper.getModule(), jVar2);
        }
        return jVar;
    }
}
