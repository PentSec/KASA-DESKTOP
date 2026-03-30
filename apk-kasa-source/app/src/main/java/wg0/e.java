package wg0;

import java.lang.reflect.Type;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import net.minidev.json.JSONArray;
import net.minidev.json.JSONObject;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Type, f<?>> f92107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f<net.minidev.json.b> f92108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f<net.minidev.json.b> f92109c;

    public e() {
        ConcurrentHashMap<Type, f<?>> concurrentHashMap = new ConcurrentHashMap<>(100);
        this.f92107a = concurrentHashMap;
        concurrentHashMap.put(Date.class, b.f92106c);
        concurrentHashMap.put(int[].class, a.f92090c);
        concurrentHashMap.put(Integer[].class, a.f92091d);
        concurrentHashMap.put(short[].class, a.f92090c);
        concurrentHashMap.put(Short[].class, a.f92091d);
        concurrentHashMap.put(long[].class, a.f92098k);
        concurrentHashMap.put(Long[].class, a.f92099l);
        concurrentHashMap.put(byte[].class, a.f92094g);
        concurrentHashMap.put(Byte[].class, a.f92095h);
        concurrentHashMap.put(char[].class, a.f92096i);
        concurrentHashMap.put(Character[].class, a.f92097j);
        concurrentHashMap.put(float[].class, a.f92100m);
        concurrentHashMap.put(Float[].class, a.f92101n);
        concurrentHashMap.put(double[].class, a.f92102o);
        concurrentHashMap.put(Double[].class, a.f92103p);
        concurrentHashMap.put(boolean[].class, a.f92104q);
        concurrentHashMap.put(Boolean[].class, a.f92105r);
        this.f92108b = new c(this);
        this.f92109c = new d(this);
        concurrentHashMap.put(net.minidev.json.b.class, this.f92108b);
        concurrentHashMap.put(net.minidev.json.a.class, this.f92108b);
        concurrentHashMap.put(JSONArray.class, this.f92108b);
        concurrentHashMap.put(JSONObject.class, this.f92108b);
    }

    public <T> void a(Class<T> cls, f<T> fVar) {
        this.f92107a.put(cls, fVar);
    }
}
