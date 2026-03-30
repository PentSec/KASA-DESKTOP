package n90;

import com.google.gson.Gson;
import com.google.gson.h;
import com.google.gson.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GsonUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Gson f83243a = new Gson();

    /* JADX INFO: Add missing generic type declarations: [T, V] */
    /* JADX INFO: renamed from: n90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GsonUtil.java */
    static class C0616a<T, V> extends com.google.gson.reflect.a<Map<T, V>> {
        C0616a() {
        }
    }

    public static String a(Object object) {
        return f83243a.u(object);
    }

    public static <T> T b(String str, Class<T> cls) {
        return (T) f83243a.l(str, cls);
    }

    public static <T> List<T> c(String jsonString, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            Gson gson = new Gson();
            Iterator<h> it = new k().a(jsonString).e().iterator();
            while (it.hasNext()) {
                arrayList.add(gson.g(it.next(), cls));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return arrayList;
    }

    public static <T, V> Map<T, V> d(String gsonString) {
        return (Map) f83243a.m(gsonString, new C0616a().getType());
    }
}
