package x40;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AudioDataBridge.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f92470b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q40.a> f92471a = new ArrayList();

    private b() {
    }

    public static b a() {
        if (f92470b == null) {
            synchronized (b.class) {
                if (f92470b == null) {
                    f92470b = new b();
                }
            }
        }
        return f92470b;
    }

    public void b(String deviceIdMD5, ByteBuffer trackData) {
        Iterator<q40.a> it = this.f92471a.iterator();
        while (it.hasNext()) {
            it.next().a(deviceIdMD5, trackData);
        }
    }

    public void c(q40.a audioDataListener) {
        if (this.f92471a.contains(audioDataListener)) {
            return;
        }
        this.f92471a.add(audioDataListener);
    }
}
