package wg0;

import net.minidev.json.JSONArray;
import net.minidev.json.JSONObject;

/* JADX INFO: compiled from: DefaultMapper.java */
/* JADX INFO: loaded from: classes8.dex */
public class c<T> extends f<T> {
    protected c(e eVar) {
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
        return new JSONObject();
    }

    @Override // wg0.f
    public void e(Object obj, String str, Object obj2) {
        ((JSONObject) obj).put(str, obj2);
    }

    @Override // wg0.f
    public f<net.minidev.json.b> f(String str) {
        return this.f92111a.f92108b;
    }

    @Override // wg0.f
    public f<net.minidev.json.b> g(String str) {
        return this.f92111a.f92108b;
    }
}
