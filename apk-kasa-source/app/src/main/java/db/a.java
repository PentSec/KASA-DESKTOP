package db;

import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LocalProxyStatus.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Integer> f74561a;

    /* JADX INFO: compiled from: LocalProxyStatus.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f74562a = new a();
    }

    public static a c() {
        return b.f74562a;
    }

    public void a(String str) {
        this.f74561a.remove(str + "." + StreamType.MIXED.getValue());
    }

    public void b(String str) {
        this.f74561a.remove(str + "." + StreamType.VIDEO_ON_DEMAND.getValue());
    }

    public boolean d(String str) {
        Integer num = this.f74561a.get(str);
        return num == null || num.intValue() < 3;
    }

    public void e(String str, boolean z11) {
        if (z11) {
            this.f74561a.remove(str);
            return;
        }
        Integer num = this.f74561a.get(str);
        if (num != null) {
            this.f74561a.put(str, Integer.valueOf(Math.min(num.intValue() + 1, 3)));
        } else {
            this.f74561a.put(str, 0);
        }
    }

    private a() {
        this.f74561a = new ConcurrentHashMap();
    }
}
