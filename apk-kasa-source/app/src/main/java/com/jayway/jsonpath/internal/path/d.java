package com.jayway.jsonpath.internal.path;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PathTokenFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static c a() {
        return new h();
    }

    public static c b(String str, List<z4.a> list) {
        return new b(str, list);
    }

    public static c c(d5.a aVar) {
        return new a(aVar);
    }

    public static c d(Collection<w4.e> collection) {
        return new e(collection);
    }

    public static c e(w4.e eVar) {
        return new e(eVar);
    }

    public static c f(List<String> list, char c11) {
        return new f(list, c11);
    }

    public static g g(char c11) {
        return new g(c11);
    }

    public static c h(String str, char c11) {
        return new f(Collections.singletonList(str), c11);
    }

    public static c i(ArraySliceOperation arraySliceOperation) {
        return new a(arraySliceOperation);
    }

    public static c j() {
        return new i();
    }
}
