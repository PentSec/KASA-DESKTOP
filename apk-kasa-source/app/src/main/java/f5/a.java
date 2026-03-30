package f5;

import com.jayway.jsonpath.JsonPathException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbstractJsonProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements c {
    @Override // f5.c
    public void a(Object obj, Object obj2, Object obj3) {
        if (g(obj)) {
            ((Map) obj).put(obj2.toString(), obj3);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setProperty operation cannot be used with ");
        sb2.append(obj);
        throw new JsonPathException(sb2.toString() != null ? obj.getClass().getName() : "null");
    }

    @Override // f5.c
    public Collection<String> c(Object obj) {
        if (j(obj)) {
            throw new UnsupportedOperationException();
        }
        return ((Map) obj).keySet();
    }

    @Override // f5.c
    public void d(Object obj, int i11, Object obj2) {
        if (!j(obj)) {
            throw new UnsupportedOperationException();
        }
        List list = (List) obj;
        if (i11 == list.size()) {
            list.add(obj2);
        } else {
            list.set(i11, obj2);
        }
    }

    @Override // f5.c
    public Object e(Object obj, int i11) {
        return ((List) obj).get(i11);
    }

    @Override // f5.c
    public Iterable<? extends Object> f(Object obj) {
        if (j(obj)) {
            return (Iterable) obj;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot iterate over ");
        sb2.append(obj);
        throw new JsonPathException(sb2.toString() != null ? obj.getClass().getName() : "null");
    }

    @Override // f5.c
    public boolean g(Object obj) {
        return obj instanceof Map;
    }

    @Override // f5.c
    public Object h(Object obj, String str) {
        Map map = (Map) obj;
        return !map.containsKey(str) ? c.f75672a : map.get(str);
    }

    @Override // f5.c
    public boolean j(Object obj) {
        return obj instanceof List;
    }

    @Override // f5.c
    public int k(Object obj) {
        if (j(obj)) {
            return ((List) obj).size();
        }
        if (g(obj)) {
            return c(obj).size();
        }
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("length operation cannot be applied to ");
        sb2.append(obj);
        throw new JsonPathException(sb2.toString() != null ? obj.getClass().getName() : "null");
    }

    @Override // f5.c
    public Object i(Object obj) {
        return obj;
    }
}
