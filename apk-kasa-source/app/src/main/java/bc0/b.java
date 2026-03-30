package bc0;

import android.media.MediaCodecInfo;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpmediakitutility.DecoderProperty;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: BaseCodec.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f1193f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f1202o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f1188a = "VideoDecoder";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final DecoderProperty f1194g = new DecoderProperty();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Map<Long, Long> f1195h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final List<Long> f1196i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected long f1197j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedBlockingQueue<YUVBuffer> f1198k = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final YUVBuffer[] f1199l = new YUVBuffer[15];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f1200m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f1201n = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AtomicBoolean f1189b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicBoolean f1190c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final AtomicBoolean f1191d = new AtomicBoolean(false);

    public b(boolean realTime) {
        this.f1192e = realTime;
        v70.d.c(this.f1188a, "use codec:" + r());
        for (int i11 = 0; i11 < 15; i11++) {
            this.f1199l[i11] = new YUVBuffer(i11);
            this.f1198k.offer(this.f1199l[i11]);
        }
    }

    private void A() {
        this.f1198k.clear();
        this.f1198k.offer(new YUVBuffer(-1));
        for (YUVBuffer yUVBuffer : this.f1199l) {
            yUVBuffer.release();
        }
    }

    private int o(StreamMediaData streamMediaData) {
        if (this.f1189b.get() && this.f1191d.get()) {
            this.f1200m.set(true);
            e(streamMediaData);
            m(streamMediaData);
            n();
            this.f1200m.set(false);
            synchronized (this.f1201n) {
                this.f1201n.notifyAll();
            }
        }
        if (this.f1190c.get()) {
            return -1;
        }
        return this.f1189b.get() ? 0 : -81;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f1190c.set(true);
        this.f1189b.set(false);
        h();
        if (this.f1200m.get()) {
            try {
                synchronized (this.f1201n) {
                    this.f1201n.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        A();
        y();
        z();
        this.f1202o = null;
        v70.d.c(this.f1188a, "destroy " + r());
    }

    protected YUVBuffer B() throws InterruptedException {
        return this.f1198k.take();
    }

    @Override // bc0.g
    public void a(@NonNull YUVBuffer buffer) {
        this.f1198k.offer(buffer);
    }

    protected int d() {
        return this.f1198k.size();
    }

    @Override // bc0.g
    public void destroy() {
        new Thread(new Runnable() { // from class: bc0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f1187a.w();
            }
        }, "destroy Decoder").start();
    }

    protected abstract void e(StreamMediaData data);

    @Override // bc0.g
    public int f(StreamMediaData streamMediaData) {
        byte[] bArr;
        if (streamMediaData == null || (bArr = streamMediaData.rawData) == null || bArr.length == 0) {
            return -1;
        }
        if (!this.f1191d.get()) {
            int iK = k(streamMediaData);
            this.f1191d.set(iK >= 0);
            if (iK == -81) {
                return -81;
            }
        }
        return o(streamMediaData);
    }

    @Override // bc0.g
    public void g(c listener) {
        this.f1202o = listener;
    }

    protected void h() {
        this.f1197j = 0L;
        this.f1195h.clear();
        this.f1196i.clear();
    }

    protected void i(boolean hardware) {
        c cVar = this.f1202o;
        if (cVar != null) {
            cVar.s(hardware);
        }
    }

    protected abstract int j(StreamMediaData data);

    protected int k(StreamMediaData data) {
        byte[] bArr;
        if (!data.hasConfigInfo || (bArr = data.rawData) == null || bArr.length == 0) {
            return -1;
        }
        return MediaMimeType.VIDEO_AVC.equals(data.mimeType) ? j(data) : l(data);
    }

    protected abstract int l(StreamMediaData data);

    protected abstract void m(StreamMediaData streamMediaData);

    protected abstract void n();

    protected void p() {
        c cVar = this.f1202o;
        if (cVar != null) {
            cVar.d();
        }
    }

    protected boolean q(byte[] external1, int length1, byte[] external2, int length2) {
        if (external1 == null && external2 == null) {
            return false;
        }
        if (external1 == null || external2 == null || length1 != length2) {
            return true;
        }
        for (int i11 = 0; i11 < length1; i11++) {
            if (external1[i11] != external2[i11]) {
                return true;
            }
        }
        return false;
    }

    protected abstract String r();

    protected int s(MediaCodecInfo.CodecCapabilities caps) {
        return v(19, caps) ? 19 : 21;
    }

    protected int[] t(byte[] raw) {
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            if (i11 >= raw.length - 5) {
                i11 = 0;
                break;
            }
            if (z11 && raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1) {
                break;
            }
            if (raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1 && (raw[i11 + 4] & 31) == 8) {
                i12 = i11;
                z11 = true;
            }
            i11++;
        }
        return new int[]{i12, i11};
    }

    protected int[] u(byte[] raw) {
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i11 >= raw.length - 5) {
                i11 = 0;
                break;
            }
            if (z11 && raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1) {
                break;
            }
            byte b11 = raw[i11];
            if (b11 == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1 && ((raw[i11 + 4] & 126) >> 1) == 33) {
                i12 = i11;
            }
            if (b11 == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1 && ((raw[i11 + 4] & 126) >> 1) == 34) {
                i13 = i11;
                z11 = true;
            }
            i11++;
        }
        return new int[]{i12, i13, i11};
    }

    protected boolean v(int colorFormat, MediaCodecInfo.CodecCapabilities caps) {
        for (int i11 : caps.colorFormats) {
            if (i11 == colorFormat) {
                return true;
            }
        }
        return false;
    }

    protected void x(YUVBuffer yuvBuffer) {
        c cVar;
        if (this.f1190c.get() || (cVar = this.f1202o) == null) {
            return;
        }
        cVar.r(yuvBuffer, this.f1192e);
    }

    protected void y() {
        c cVar = this.f1202o;
        if (cVar != null) {
            cVar.c();
        }
    }

    protected abstract void z();
}
