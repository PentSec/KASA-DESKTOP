package gb;

import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: P2PStatus.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Integer> f76512a;

    /* JADX INFO: compiled from: P2PStatus.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f76513a = new a();
    }

    public static a b() {
        return b.f76513a;
    }

    public void a(String str) {
        this.f76512a.remove(str + "." + StreamType.MIXED.getValue());
        this.f76512a.remove(str + "." + StreamType.VIDEO_ON_DEMAND.getValue());
        this.f76512a.remove(str + "." + StreamType.SPEAKER.getValue());
    }

    public boolean c(String str) {
        Integer num = this.f76512a.get(str);
        return num == null || num.intValue() < 3;
    }

    public void d(String str, boolean z11) {
        if (z11) {
            this.f76512a.remove(str);
            return;
        }
        Integer num = this.f76512a.get(str);
        if (num != null) {
            this.f76512a.put(str, Integer.valueOf(Math.min(num.intValue() + 1, 3)));
        } else {
            this.f76512a.put(str, 0);
        }
    }

    private a() {
        this.f76512a = new ConcurrentHashMap();
    }
}
