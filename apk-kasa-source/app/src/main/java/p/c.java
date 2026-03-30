package p;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import s.e;

/* JADX INFO: compiled from: LogisticsCenter.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f86106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ThreadPoolExecutor f86107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f86108c;

    /* JADX INFO: compiled from: LogisticsCenter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86109a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f86109a = iArr;
            try {
                iArr[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86109a[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static synchronized void a(String str, IRouteGroup iRouteGroup) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        if (d.f86110a.containsKey(str)) {
            d.f86110a.get(str).getConstructor(new Class[0]).newInstance(new Object[0]).loadInto(d.f86111b);
            d.f86110a.remove(str);
        }
        if (iRouteGroup != null) {
            iRouteGroup.loadInto(d.f86111b);
        }
    }

    public static Postcard b(String str) {
        RouteMeta routeMeta = d.f86113d.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    public static synchronized void c(Postcard postcard) {
        if (postcard == null) {
            throw new NoRouteFoundException("ARouter::No postcard!");
        }
        RouteMeta routeMeta = d.f86111b.get(postcard.getPath());
        if (routeMeta != null) {
            postcard.setDestination(routeMeta.getDestination());
            postcard.setType(routeMeta.getType());
            postcard.setPriority(routeMeta.getPriority());
            postcard.setExtra(routeMeta.getExtra());
            Uri uri = postcard.getUri();
            if (uri != null) {
                Map<String, String> mapC = e.c(uri);
                Map<String, Integer> paramsType = routeMeta.getParamsType();
                if (s.c.b(paramsType)) {
                    for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                        k(postcard, entry.getValue(), entry.getKey(), mapC.get(entry.getKey()));
                    }
                    postcard.getExtras().putStringArray("wmHzgD4lOj5o4241", (String[]) paramsType.keySet().toArray(new String[0]));
                }
                postcard.withString("NTeRQWvye18AkPd6G", uri.toString());
            }
            int i11 = a.f86109a[routeMeta.getType().ordinal()];
            if (i11 == 1) {
                Class<?> destination = routeMeta.getDestination();
                IProvider iProvider = d.f86112c.get(destination);
                if (iProvider == null) {
                    try {
                        iProvider = (IProvider) destination.getConstructor(new Class[0]).newInstance(new Object[0]);
                        iProvider.init(f86106a);
                        d.f86112c.put(destination, iProvider);
                    } catch (Exception e11) {
                        q.a.f86821c.error(ILogger.defaultTag, "Init provider failed!", e11);
                        throw new HandlerException("Init provider failed!");
                    }
                }
                postcard.setProvider(iProvider);
                postcard.greenChannel();
            } else if (i11 == 2) {
                postcard.greenChannel();
            }
        } else {
            if (!d.f86110a.containsKey(postcard.getGroup())) {
                throw new NoRouteFoundException("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
            }
            try {
                if (q.a.b()) {
                    q.a.f86821c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                }
                a(postcard.getGroup(), null);
                if (q.a.b()) {
                    q.a.f86821c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                }
                c(postcard);
            } catch (Exception e12) {
                throw new HandlerException("ARouter::Fatal exception when loading group meta. [" + e12.getMessage() + "]");
            }
        }
    }

    public static synchronized void d(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        Set<String> setA;
        f86106a = context;
        f86107b = threadPoolExecutor;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            e();
            if (f86108c) {
                q.a.f86821c.info(ILogger.defaultTag, "Load router map by arouter-auto-register plugin.");
            } else {
                if (q.a.b() || s.d.b(context)) {
                    q.a.f86821c.info(ILogger.defaultTag, "Run with debug mode or new install, rebuild router map.");
                    setA = s.a.a(f86106a, "com.alibaba.android.arouter.routes");
                    if (!setA.isEmpty()) {
                        context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putStringSet("ROUTER_MAP", setA).apply();
                    }
                    s.d.c(context);
                } else {
                    q.a.f86821c.info(ILogger.defaultTag, "Load router map from cache.");
                    setA = new HashSet<>(context.getSharedPreferences("SP_AROUTER_CACHE", 0).getStringSet("ROUTER_MAP", new HashSet()));
                }
                q.a.f86821c.info(ILogger.defaultTag, "Find router map finished, map size = " + setA.size() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                jCurrentTimeMillis = System.currentTimeMillis();
                for (String str : setA) {
                    if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                        ((IRouteRoot) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(d.f86110a);
                    } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                        ((IInterceptorGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(d.f86114e);
                    } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                        ((IProviderGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(d.f86113d);
                    }
                }
            }
            q.a.f86821c.info(ILogger.defaultTag, "Load root element finished, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
            if (d.f86110a.size() == 0) {
                q.a.f86821c.error(ILogger.defaultTag, "No mapping files were found, check your configuration please!");
            }
            if (q.a.b()) {
                q.a.f86821c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(d.f86110a.size()), Integer.valueOf(d.f86114e.size()), Integer.valueOf(d.f86113d.size())));
            }
        } catch (Exception e11) {
            throw new HandlerException("ARouter::ARouter init logistics center exception! [" + e11.getMessage() + "]");
        }
    }

    private static void e() {
        f86108c = false;
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libkasaprotocol_kasaui");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libwidgetui");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libbaseui");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libtapoiotapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libtapocameraapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libkasaapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$libtpnetwork");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$app");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libkasaprotocol_kasaui");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libwidgetui");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libbaseui");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libtapoiotapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libtapocameraapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libkasaapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$libtpnetwork");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$app");
    }

    private static void f() {
        if (f86108c) {
            return;
        }
        f86108c = true;
    }

    private static void g(String str) {
        if (e.b(str)) {
            return;
        }
        try {
            Object objNewInstance = Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof IRouteRoot) {
                j((IRouteRoot) objNewInstance);
            } else if (objNewInstance instanceof IProviderGroup) {
                i((IProviderGroup) objNewInstance);
            } else if (objNewInstance instanceof IInterceptorGroup) {
                h((IInterceptorGroup) objNewInstance);
            } else {
                q.a.f86821c.info(ILogger.defaultTag, "register failed, class name: " + str + " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
            }
        } catch (Exception e11) {
            q.a.f86821c.error(ILogger.defaultTag, "register class error:" + str, e11);
        }
    }

    private static void h(IInterceptorGroup iInterceptorGroup) {
        f();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(d.f86114e);
        }
    }

    private static void i(IProviderGroup iProviderGroup) {
        f();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(d.f86113d);
        }
    }

    private static void j(IRouteRoot iRouteRoot) {
        f();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(d.f86110a);
        }
    }

    private static void k(Postcard postcard, Integer num, String str, String str2) {
        if (e.b(str) || e.b(str2)) {
            return;
        }
        try {
            if (num == null) {
                postcard.withString(str, str2);
            } else if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                postcard.withBoolean(str, Boolean.parseBoolean(str2));
            } else if (num.intValue() == TypeKind.BYTE.ordinal()) {
                postcard.withByte(str, Byte.parseByte(str2));
            } else if (num.intValue() == TypeKind.SHORT.ordinal()) {
                postcard.withShort(str, Short.parseShort(str2));
            } else if (num.intValue() == TypeKind.INT.ordinal()) {
                postcard.withInt(str, Integer.parseInt(str2));
            } else if (num.intValue() == TypeKind.LONG.ordinal()) {
                postcard.withLong(str, Long.parseLong(str2));
            } else if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                postcard.withFloat(str, Float.parseFloat(str2));
            } else if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                postcard.withDouble(str, Double.parseDouble(str2));
            } else if (num.intValue() == TypeKind.STRING.ordinal()) {
                postcard.withString(str, str2);
            } else if (num.intValue() != TypeKind.PARCELABLE.ordinal()) {
                if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                    postcard.withString(str, str2);
                } else {
                    postcard.withString(str, str2);
                }
            }
        } catch (Throwable th2) {
            q.a.f86821c.warning(ILogger.defaultTag, "LogisticsCenter setValue failed! " + th2.getMessage());
        }
    }

    public static void l() {
        d.a();
    }
}
