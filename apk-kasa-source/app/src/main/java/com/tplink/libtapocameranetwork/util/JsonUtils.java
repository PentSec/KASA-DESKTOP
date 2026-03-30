package com.tplink.libtapocameranetwork.util;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.c;
import com.google.gson.d;
import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.tplink.libtapocameranetwork.bean.DeviceCategory;
import com.tplink.libtapocameranetwork.bean.listing.ColumnFilter;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import qb0.a;

/* JADX INFO: loaded from: classes6.dex */
public class JsonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f66804a = new c().c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f66805b = new c().c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static DateFormat f66806c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Gson f66807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Gson f66808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static k f66809f;

    public static class Deserializer implements g<DeviceCategory> {
        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceCategory deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            return DeviceCategory.fromValue(hVar.j());
        }
    }

    public static class Serializer implements n<DeviceCategory> {
        @Override // com.google.gson.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h serialize(DeviceCategory deviceCategory, Type type, m mVar) {
            return new l(deviceCategory.value());
        }
    }

    static {
        f66804a.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f66805b.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f66807d = f66804a.b();
        f66808e = f66805b.b();
        f66809f = new k();
        g(DeviceCategory.class, DeviceCategory.Serializer.class);
        g(DeviceCategory.class, DeviceCategory.Deserializer.class);
        g(ColumnFilter.class, ColumnFilter.ColumnFilterDeserializer.class);
    }

    public static <T> T a(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return null;
        }
        return (T) f66807d.l(str, cls);
    }

    public static <T> T b(String str, Type type) {
        if (type == null) {
            return null;
        }
        return (T) f66807d.m(str, type);
    }

    public static <T> List<T> c(e eVar) {
        if (eVar == null) {
            return null;
        }
        return (List) f66807d.g(eVar, List.class);
    }

    public static synchronized void d(Class cls, d dVar) {
        f66804a.d(cls, dVar);
        f66807d = f66804a.b();
        f66805b.d(cls, dVar);
        f66808e = f66805b.b();
    }

    public static synchronized void e(Class cls, g gVar) {
        f66804a.d(cls, gVar);
        f66807d = f66804a.b();
        f66805b.d(cls, gVar);
        f66808e = f66805b.h().b();
    }

    public static synchronized void f(Class cls, n nVar) {
        f66804a.d(cls, nVar);
        f66807d = f66804a.b();
        f66805b.d(cls, nVar);
        f66808e = f66805b.b();
    }

    public static synchronized boolean g(Class cls, Class cls2) {
        boolean z11;
        z11 = true;
        try {
            try {
                if (g.class.isAssignableFrom(cls2)) {
                    e(cls, (g) cls2.newInstance());
                } else if (n.class.isAssignableFrom(cls2)) {
                    f(cls, (n) cls2.newInstance());
                } else {
                    if (!d.class.isAssignableFrom(cls2)) {
                        throw new IllegalArgumentException(String.format("JsonAdapter Registration: %s is ignored because it is not a JsonAdapter", cls2.getName()));
                    }
                    d(cls, (d) cls2.newInstance());
                }
                a.f("JsonUtils", String.format("JsonAdapter Registration: %s registered to %s", cls2.getName(), cls.getName()));
            } catch (IllegalAccessException e11) {
                a.f("JsonUtils", String.format("JsonAdapter Registration: %s is ignored because unable to access it", cls2.getName()) + e11);
                z11 = false;
                return z11;
            } catch (Exception e12) {
                a.f("JsonUtils", "failed to registerTypeAdapter " + e12);
                z11 = false;
                return z11;
            }
        } catch (InstantiationException e13) {
            a.f("JsonUtils", String.format("JsonAdapter Registration: %s is ignored because unable to instantiate it", cls2.getName()) + e13);
            z11 = false;
            return z11;
        }
        return z11;
    }

    public static String h(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj instanceof h ? obj.toString() : f66807d.u(obj);
        } catch (Error e11) {
            a.f("JsonUtil", e11.getMessage());
            return null;
        } catch (Exception e12) {
            a.f("JsonUtil", e12.getMessage());
            return null;
        }
    }
}
