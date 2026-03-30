package ji;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MediaBlobCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ji.a> f80061a;

    /* JADX INFO: compiled from: MediaBlobCache.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static o f80062a = new o();
    }

    private String a(DeviceContext deviceContext, StreamType streamType) {
        return deviceContext.getDeviceId() + "." + streamType.getValue();
    }

    public static o b() {
        return b.f80062a;
    }

    public ji.a c(DeviceContext deviceContext, StreamType streamType) {
        if (deviceContext == null || streamType == null) {
            return null;
        }
        return this.f80061a.get(a(deviceContext, streamType));
    }

    public void d(DeviceContext deviceContext, StreamType streamType, ji.a aVar) {
        if (deviceContext == null || streamType == null) {
            return;
        }
        if (aVar == null) {
            this.f80061a.remove(a(deviceContext, streamType));
        } else {
            this.f80061a.put(a(deviceContext, streamType), aVar);
        }
    }

    private o() {
        this.f80061a = new ConcurrentHashMap();
    }
}
