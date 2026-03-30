package aa0;

import java.util.concurrent.ConcurrentHashMap;
import m90.c;

/* JADX INFO: compiled from: P2PNatStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f196d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f198b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f197a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, Integer> f199c = new ConcurrentHashMap<>();

    private a() {
    }

    public static a d() {
        if (f196d == null) {
            f196d = new a();
        }
        return f196d;
    }

    public String a() {
        return this.f198b;
    }

    public int b() {
        return this.f197a;
    }

    public int c(String deviceId) {
        Integer num = this.f199c.get(deviceId);
        return num == null ? c.f82625h : num.intValue();
    }

    public void e(String appLanIp) {
        this.f198b = appLanIp;
    }

    public void f(int appNatType) {
        this.f197a = appNatType;
    }

    public void g(String deviceId, int deviceNatType) {
        this.f199c.put(deviceId, Integer.valueOf(deviceNatType));
    }
}
