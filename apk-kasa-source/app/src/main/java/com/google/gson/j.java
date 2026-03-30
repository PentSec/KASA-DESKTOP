package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedTreeMap<String, h> f8311a = new LinkedTreeMap<>();

    public Set<Map.Entry<String, h>> entrySet() {
        return this.f8311a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof j) && ((j) obj).f8311a.equals(this.f8311a));
    }

    public int hashCode() {
        return this.f8311a.hashCode();
    }

    public void o(String str, h hVar) {
        LinkedTreeMap<String, h> linkedTreeMap = this.f8311a;
        if (hVar == null) {
            hVar = i.f8113a;
        }
        linkedTreeMap.put(str, hVar);
    }

    public void p(String str, Boolean bool) {
        o(str, bool == null ? i.f8113a : new l(bool));
    }

    public void q(String str, Number number) {
        o(str, number == null ? i.f8113a : new l(number));
    }

    public void r(String str, String str2) {
        o(str, str2 == null ? i.f8113a : new l(str2));
    }

    public h s(String str) {
        return this.f8311a.get(str);
    }

    public int size() {
        return this.f8311a.size();
    }

    public e t(String str) {
        return (e) this.f8311a.get(str);
    }

    public j u(String str) {
        return (j) this.f8311a.get(str);
    }

    public boolean v(String str) {
        return this.f8311a.containsKey(str);
    }

    public Set<String> x() {
        return this.f8311a.keySet();
    }

    public h y(String str) {
        return this.f8311a.remove(str);
    }
}
