package com.tplinkra.common.json;

import com.google.gson.Gson;
import com.google.gson.c;
import com.google.gson.d;
import com.google.gson.e;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.n;
import com.google.gson.o;
import com.jayway.jsonpath.Option;
import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.iot.config.json.GsonAdapter;
import f5.b;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import w4.a;

/* JADX INFO: loaded from: classes7.dex */
public class JsonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72381a = SDKLogger.v(JsonUtils.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConsoleLogger f72382b = ConsoleLogger.c("JsonUtils");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f72383c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f72384d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f72385e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static c f72386f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Gson f72387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Gson f72388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Gson f72389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Gson f72390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static k f72391k;

    class a implements a.c {
        a() {
        }

        @Override // w4.a.c
        public Set<Option> a() {
            HashSet hashSet = new HashSet();
            hashSet.add(Option.DEFAULT_PATH_LEAF_TO_NULL);
            return hashSet;
        }

        @Override // w4.a.c
        public g5.c b() {
            return new g5.a(JsonUtils.f72387g);
        }

        @Override // w4.a.c
        public f5.c c() {
            return new b(JsonUtils.f72387g);
        }
    }

    static {
        f72383c.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f72384d.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        f72385e.g(new PIIAwareExclusionStrategy());
        f72386f.g(new ComplianceAwareExclusionStrategy());
        f72387g = f72383c.b();
        f72388h = f72384d.h().b();
        f72389i = f72385e.b();
        f72390j = f72386f.b();
        w4.a.i(new a());
        f72391k = new k();
    }

    public static <T> T b(j jVar, Class<T> cls) {
        if (cls == null || jVar == null) {
            return null;
        }
        return (T) f72387g.g(jVar, cls);
    }

    public static <T> T c(String str, Class<T> cls) {
        if (Utils.h0(str) || cls == null) {
            return null;
        }
        return (T) f72387g.l(str, cls);
    }

    public static <T> T d(String str, Type type) {
        if (type == null || str == null) {
            return null;
        }
        return (T) f72387g.m(str, type);
    }

    public static <T> List<T> e(e eVar) {
        if (eVar == null) {
            return null;
        }
        return (List) f72387g.g(eVar, List.class);
    }

    public static <T> List<T> f(e eVar, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (cls == null || eVar == null) {
            return arrayList;
        }
        if (cls.isPrimitive()) {
            return e(eVar);
        }
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            arrayList.add(b(eVar.s(i11).f(), cls));
        }
        return arrayList;
    }

    public static void g() {
        SDKConfig config = Configuration.getConfig();
        if (config == null || config.getJson() == null || config.getJson().getGsonAdapters() == null || config.getJson().getGsonAdapters().getGsonAdapters() == null) {
            f72382b.f("no Json adapter is registered to gson. Default adapter would be used");
            return;
        }
        for (GsonAdapter gsonAdapter : config.getJson().getGsonAdapters().getGsonAdapters()) {
            try {
                Class<?> cls = Class.forName(gsonAdapter.getClassName().trim());
                Iterator<String> it = gsonAdapter.getAdapterClassNames().iterator();
                while (it.hasNext()) {
                    m(cls, Class.forName(it.next().trim()));
                }
            } catch (ClassNotFoundException unused) {
                f72382b.a(String.format("JsonAdapter Registration: cannot find class %s", gsonAdapter.getClassName()));
            }
        }
    }

    public static e h(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return f72391k.a(str).e();
    }

    public static j i(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return f72391k.a(str).f();
    }

    public static synchronized void j(Class cls, d dVar) {
        f72383c.d(cls, dVar);
        f72387g = f72383c.b();
        f72384d.d(cls, dVar);
        f72388h = f72384d.h().b();
        f72385e.d(cls, dVar);
        f72389i = f72385e.b();
    }

    public static synchronized void k(Class cls, g gVar) {
        f72383c.d(cls, gVar);
        f72387g = f72383c.b();
        f72384d.d(cls, gVar);
        f72388h = f72384d.h().b();
        f72385e.d(cls, gVar);
        f72389i = f72385e.b();
    }

    public static synchronized void l(Class cls, n nVar) {
        f72383c.d(cls, nVar);
        f72387g = f72383c.b();
        f72384d.d(cls, nVar);
        f72388h = f72384d.h().b();
        f72385e.d(cls, nVar);
        f72389i = f72385e.b();
    }

    public static synchronized boolean m(Class cls, Class cls2) {
        boolean z11;
        z11 = true;
        try {
            try {
                if (g.class.isAssignableFrom(cls2)) {
                    k(cls, (g) cls2.newInstance());
                } else if (n.class.isAssignableFrom(cls2)) {
                    l(cls, (n) cls2.newInstance());
                } else {
                    if (!d.class.isAssignableFrom(cls2)) {
                        throw new IllegalArgumentException(String.format("JsonAdapter Registration: %s is ignored because it is not a JsonAdapter", cls2.getName()));
                    }
                    j(cls, (d) cls2.newInstance());
                }
                f72382b.f(String.format("JsonAdapter Registration: %s registered to %s", cls2.getName(), cls.getName()));
            } catch (IllegalAccessException e11) {
                f72382b.b(String.format("JsonAdapter Registration: %s is ignored because unable to access it", cls2.getName()), e11);
                z11 = false;
                return z11;
            } catch (Exception e12) {
                f72382b.b("failed to registerTypeAdapter", e12);
                z11 = false;
                return z11;
            }
        } catch (InstantiationException e13) {
            f72382b.b(String.format("JsonAdapter Registration: %s is ignored because unable to instantiate it", cls2.getName()), e13);
            z11 = false;
            return z11;
        }
        return z11;
    }

    public static synchronized void n(o oVar) {
        f72383c.e(oVar);
        f72387g = f72383c.b();
        f72384d.e(oVar);
        f72388h = f72384d.h().b();
        f72385e.e(oVar);
        f72389i = f72385e.b();
    }

    public static String o(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj instanceof h ? f72390j.u(obj) : f72390j.u(obj);
        } catch (Error | Exception e11) {
            f72381a.log(Level.SEVERE, e11.getMessage(), e11);
            return null;
        }
    }

    public static String p(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj instanceof h ? obj.toString() : f72387g.u(obj);
        } catch (Error e11) {
            f72381a.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        } catch (Exception e12) {
            f72381a.log(Level.SEVERE, e12.getMessage(), (Throwable) e12);
            return null;
        }
    }

    public static j q(Object obj) {
        return obj instanceof j ? (j) obj : i(p(obj));
    }

    public static String r(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj instanceof h ? f72389i.u(obj) : f72389i.u(obj);
        } catch (Error e11) {
            f72381a.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        } catch (Exception e12) {
            f72381a.log(Level.SEVERE, e12.getMessage(), (Throwable) e12);
            return null;
        }
    }

    public static String s(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return f72388h.u(obj);
        } catch (Error e11) {
            f72381a.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        } catch (Exception e12) {
            f72381a.log(Level.SEVERE, e12.getMessage(), (Throwable) e12);
            return null;
        }
    }
}
