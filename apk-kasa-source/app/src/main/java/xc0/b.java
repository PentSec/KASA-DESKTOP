package xc0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.k;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GsonUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Gson f92707a = new com.google.gson.c().c().b();

    public static <T> T a(com.google.gson.h hVar, Type type) {
        return (T) f92707a.h(hVar, type);
    }

    public static <T> T b(String str, Type type) {
        return (T) f92707a.m(str, type);
    }

    @Nullable
    public static <T> T c(com.google.gson.h hVar, Type type) {
        try {
            return (T) f92707a.h(hVar, type);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    public static <T> T d(String str, Type type) {
        try {
            return (T) f92707a.m(str, type);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static <T> List<T> e(String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            Iterator<com.google.gson.h> it = new k().a(str).e().iterator();
            while (it.hasNext()) {
                arrayList.add(f92707a.g(it.next(), cls));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return arrayList;
    }

    public static <T> T f(String str, Class<T> cls) {
        try {
            return (T) f92707a.l(str, cls);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String g(Object obj) {
        return f92707a.u(obj);
    }

    public static String h(Object obj, Type type) {
        return f92707a.v(obj, type);
    }

    public static String i(Object obj) {
        try {
            return f92707a.u(obj);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static com.google.gson.h j(Object obj) {
        return f92707a.A(obj);
    }

    public static String k(Object obj) {
        return new com.google.gson.c().c().h().b().u(obj);
    }
}
