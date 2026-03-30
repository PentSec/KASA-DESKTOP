package eb;

import bb.r;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.UpnpDesc;
import hb.o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SpeakerCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Boolean> f75077a;

    /* JADX INFO: compiled from: SpeakerCache.java */
    class a implements r {
        a() {
        }

        @Override // bb.r
        public void a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
            e.this.f75077a.put(e.this.f(tPStreamingContext, iOTContext), Boolean.TRUE);
        }

        @Override // bb.r
        public void b(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
            e.this.f75077a.remove(e.this.f(tPStreamingContext, iOTContext));
        }
    }

    /* JADX INFO: compiled from: SpeakerCache.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static e f75079a = new e(null);
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e d() {
        return b.f75079a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return iOTContext.getDeviceContext().getDeviceId() + "." + tPStreamingContext.getStreamType().getValue();
    }

    private boolean g(DeviceContext deviceContext) {
        return TPStreamingUtils.d(deviceContext);
    }

    private boolean h(String str) {
        return !org.apache.commons.lang.b.d(this.f75077a.get(str));
    }

    public void c() {
        this.f75077a.clear();
    }

    public d e(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        if (iOTContext.getDeviceContext() != null) {
            tPStreamingContext.setEnableHttps(td0.b.l0(iOTContext.getDeviceContext()));
        }
        if (g(iOTContext.getDeviceContext())) {
            return new eb.a(tPStreamingContext, iOTContext);
        }
        if (!o.r().F(iOTContext.getDeviceContext()) || !o.r().I(iOTContext.getDeviceContext(), UpnpDesc.SPEAKER) || !h(f(tPStreamingContext, iOTContext))) {
            return new c(tPStreamingContext, iOTContext, o.r().X(iOTContext.getDeviceContext(), UpnpDesc.SPEAKER) && h(f(tPStreamingContext, iOTContext)));
        }
        f fVar = new f(tPStreamingContext, iOTContext);
        fVar.c(new a());
        return fVar;
    }

    private e() {
        this.f75077a = new ConcurrentHashMap();
    }
}
