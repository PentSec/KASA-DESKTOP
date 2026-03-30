package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f9137b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f9138c = c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final s f9139d = new s(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Object, Object> f9140a;

    s() {
        this.f9140a = new HashMap();
    }

    public static s a() {
        return r.a();
    }

    public static boolean b() {
        return f9137b;
    }

    static Class<?> c() {
        return Extension.class;
    }

    s(s sVar) {
        if (sVar == f9139d) {
            this.f9140a = Collections.emptyMap();
        } else {
            this.f9140a = Collections.unmodifiableMap(sVar.f9140a);
        }
    }

    s(boolean z11) {
        this.f9140a = Collections.emptyMap();
    }
}
