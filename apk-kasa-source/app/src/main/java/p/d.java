package p;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Warehouse.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Map<String, Class<? extends IRouteGroup>> f86110a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Map<String, RouteMeta> f86111b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Map<Class, IProvider> f86112c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Map<String, RouteMeta> f86113d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Map<Integer, Class<? extends IInterceptor>> f86114e = new UniqueKeyTreeMap("More than one interceptors use same priority [%s]");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static List<IInterceptor> f86115f = new ArrayList();

    static void a() {
        f86111b.clear();
        f86110a.clear();
        f86112c.clear();
        f86113d.clear();
        f86115f.clear();
        f86114e.clear();
    }
}
