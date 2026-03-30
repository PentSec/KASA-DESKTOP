package wg0;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minidev.json.JSONArray;

/* JADX INFO: compiled from: DefaultMapperOrdered.java */
/* JADX INFO: loaded from: classes8.dex */
public class d extends f<net.minidev.json.b> {
    protected d(e eVar) {
        super(eVar);
    }

    @Override // wg0.f
    public void a(Object obj, Object obj2) {
        ((JSONArray) obj).add(obj2);
    }

    @Override // wg0.f
    public Object c() {
        return new JSONArray();
    }

    @Override // wg0.f
    public Object d() {
        return new LinkedHashMap();
    }

    @Override // wg0.f
    public void e(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }

    @Override // wg0.f
    public f<net.minidev.json.b> f(String str) {
        return this.f92111a.f92109c;
    }

    @Override // wg0.f
    public f<net.minidev.json.b> g(String str) {
        return this.f92111a.f92109c;
    }
}
