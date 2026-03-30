package y90;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PreConnectionCache.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, com.tplink.libtpp2prelay.bean.a> f93181a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<String, com.tplink.libtpp2prelay.bean.a> f93182b = new HashMap();

    public static synchronized com.tplink.libtpp2prelay.bean.a a(String deviceId) {
        return f93182b.get(deviceId);
    }

    public static synchronized com.tplink.libtpp2prelay.bean.a b(String deviceId) {
        return f93181a.get(deviceId);
    }

    public static synchronized void c(String deviceId) {
        f93182b.remove(deviceId);
    }

    public static synchronized void d(String deviceId) {
        f93181a.remove(deviceId);
    }

    public static synchronized void e(String deviceId, com.tplink.libtpp2prelay.bean.a info) {
        info.A(System.currentTimeMillis());
        f93182b.put(deviceId, info);
    }

    public static synchronized void f(String deviceId, com.tplink.libtpp2prelay.bean.a info) {
        info.A(System.currentTimeMillis());
        f93181a.put(deviceId, info);
    }
}
