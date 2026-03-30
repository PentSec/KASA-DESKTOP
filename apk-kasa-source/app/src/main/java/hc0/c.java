package hc0;

import a50.b;
import androidx.annotation.NonNull;
import bc0.f;
import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import com.tplink.libtpappcommonmedia.bean.detect.DetectUnit;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpmediakitutility.DecoderProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import na0.a;
import x40.g;

/* JADX INFO: compiled from: TPVideoInputEngineLegacy.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements d, b.a, bc0.c, r40.b, r40.a {
    private na0.a A;
    private boolean B;
    private final Set<Integer> H;
    private ic0.c I;
    private ic0.a L;
    private r40.b M;
    private r40.a P;
    private ic0.b Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f77211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DecoderProperty f77212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f77213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f77216g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private bc0.g f77217i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y40.b f77218k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f77219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f77220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f77221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f77222r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a50.b f77223s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private r40.c f77224v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r40.d f77225w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<Long, byte[]> f77226x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final x40.d f77227y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List<DetectRect> f77228z;

    /* JADX INFO: compiled from: TPVideoInputEngineLegacy.java */
    class a implements a.d {
        a() {
        }

        @Override // na0.a.d
        public void a(int errorCode, String msg) {
            c.this.k();
            if (c.this.Q != null) {
                c.this.Q.onPanoFailed(errorCode, msg);
            }
        }

        @Override // na0.a.d
        public void b(int width, int height, int stride, float progress) {
            if (c.this.Q != null) {
                c.this.Q.onPanoProcess(width, height, stride, progress);
            }
        }

        @Override // na0.a.d
        public void c(String imagePath, int angle, int width, int height, boolean isCapture) {
            c.this.k();
            if (c.this.Q != null) {
                c.this.Q.onPanoSuccess(imagePath, angle, width, height, isCapture);
            }
        }
    }

    public c() {
        this(false);
    }

    private void F(int samplesRate) {
        if (this.f77223s == null) {
            a50.b bVar = new a50.b(samplesRate, this);
            this.f77223s = bVar;
            if (this.f77220p) {
                bVar.b(2);
            }
            if (this.f77221q) {
                this.f77223s.b(8);
                if (this.f77222r) {
                    this.f77223s.c(1);
                } else {
                    this.f77223s.c(0);
                }
            }
            this.f77223s.g(o40.a.j());
            this.f77223s.b(16);
            this.f77223s.h();
        }
    }

    private boolean G(int panoramaNum, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic, boolean legacyMode) {
        if (!this.f77211b || panoramaNum <= 0 || fov <= 0.0f || k11 == null || d11 == null) {
            return false;
        }
        if (this.A != null) {
            return true;
        }
        na0.a aVar = new na0.a();
        this.A = aVar;
        aVar.D(this.B);
        this.A.B(capturePanoramic);
        this.A.C(panoramaNum, angle, fov, k11, d11, legacyMode);
        this.A.A(new a());
        this.A.E();
        return true;
    }

    private void H(StreamMediaData esBuffer) {
        ic0.c cVar;
        ic0.c cVar2;
        if (esBuffer != null) {
            if (DataFormat.VOD_STREAM_FINISH == esBuffer.format) {
                d();
                return;
            }
            byte[] bArr = esBuffer.rawData;
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            if (!esBuffer.isVideo()) {
                if (this.H.contains(4) && (cVar = this.I) != null) {
                    cVar.p(esBuffer.m105clone());
                }
                if (this.f77218k == null) {
                    if (MediaMimeType.AUDIO_AAC.equals(esBuffer.mimeType)) {
                        this.f77218k = new y40.a(4096);
                    } else if (MediaMimeType.AUDIO_G711_MLAW.equals(esBuffer.mimeType)) {
                        this.f77218k = new y40.d(MediaMimeType.AUDIO_G711_MLAW);
                    } else {
                        this.f77218k = new y40.d();
                    }
                }
                AudioFrame audioFrame = new AudioFrame(esBuffer.playTimeMs, esBuffer.ptsUs, this.f77218k.a(esBuffer.rawData, esBuffer.ptsUs));
                audioFrame.setSampleFrequency(esBuffer.samplesRate);
                F(esBuffer.samplesRate);
                this.f77223s.f(audioFrame);
                return;
            }
            this.f77216g = esBuffer.playTimeMs;
            if (this.H.contains(3) && (cVar2 = this.I) != null) {
                cVar2.m(esBuffer.m105clone());
            }
            if (this.f77217i == null) {
                if (this.f77219o) {
                    this.f77217i = new f(this.f77211b);
                } else {
                    this.f77217i = new f(false, this.f77211b);
                }
                this.f77217i.g(this);
                v70.d.c("TPVideoInputEngineLegacy", "useHardwareDecoder " + this.f77219o);
            }
            if (this.f77217i.f(esBuffer) == -81) {
                this.f77219o = false;
                v70.d.c("TPVideoInputEngineLegacy", "switch decoder " + this.f77219o);
                bc0.g gVar = this.f77217i;
                if (gVar != null) {
                    gVar.destroy();
                    this.f77217i = null;
                }
                f fVar = new f(false, this.f77211b);
                this.f77217i = fVar;
                fVar.g(this);
                this.f77217i.f(esBuffer);
            }
            if (esBuffer.sei != null) {
                this.f77226x.put(Long.valueOf(esBuffer.ptsUs), esBuffer.sei);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] I(com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData r8) {
        /*
            r7 = this;
            boolean r0 = r8.isVideo()
            r1 = 0
            if (r0 == 0) goto L8c
            boolean r0 = r8.hasConfigInfo
            if (r0 == 0) goto L8c
            byte[] r0 = r8.rawData
            if (r0 == 0) goto L8c
            x40.g r2 = r7.f77213d
            java.util.List r0 = r2.b(r0)
            java.lang.String r2 = "video/avc"
            java.lang.String r3 = r8.mimeType
            boolean r2 = r2.equals(r3)
            r3 = 4
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L52
            boolean r8 = r0.isEmpty()
            if (r8 != 0) goto L36
            java.lang.Object r8 = r0.get(r4)
            byte[] r8 = (byte[]) r8
            r0 = r8[r3]
            r0 = r0 & 31
            r2 = 7
            if (r0 == r2) goto L37
        L36:
            r8 = r1
        L37:
            if (r8 == 0) goto L8c
            com.tplink.libtpmediakitutility.DecoderProperty$a r0 = new com.tplink.libtpmediakitutility.DecoderProperty$a
            r0.<init>()
            com.tplink.libtpmediakitutility.DecoderProperty r1 = r7.f77212c
            r1.a(r8, r0)
            int r8 = r0.b()
            int r0 = r0.a()
            int[] r1 = new int[r5]
            r1[r4] = r8
            r1[r6] = r0
            return r1
        L52:
            java.lang.String r2 = "video/hevc"
            java.lang.String r8 = r8.mimeType
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L8c
            int r8 = r0.size()
            if (r8 < r5) goto L71
            java.lang.Object r8 = r0.get(r6)
            byte[] r8 = (byte[]) r8
            r0 = r8[r3]
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 >> r6
            r2 = 33
            if (r0 == r2) goto L72
        L71:
            r8 = r1
        L72:
            if (r8 == 0) goto L8c
            com.tplink.libtpmediakitutility.DecoderProperty$a r0 = new com.tplink.libtpmediakitutility.DecoderProperty$a
            r0.<init>()
            com.tplink.libtpmediakitutility.DecoderProperty r1 = r7.f77212c
            r1.b(r8, r0)
            int r8 = r0.b()
            int r0 = r0.a()
            int[] r1 = new int[r5]
            r1[r4] = r8
            r1[r6] = r0
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hc0.c.I(com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData):int[]");
    }

    private void J(StreamMediaData streamMediaData) {
        if (this.f77211b) {
            if (this.f77224v == null) {
                r40.c cVar = new r40.c();
                this.f77224v = cVar;
                cVar.c(this);
            }
            byte[] bArr = streamMediaData.rawData;
            if (bArr != null) {
                this.f77224v.a(bArr.length);
            }
            if (this.f77225w == null) {
                r40.d dVar = new r40.d();
                this.f77225w = dVar;
                dVar.e(this);
            }
            if (streamMediaData.isVideo()) {
                this.f77225w.a(1);
            }
        }
        if (streamMediaData.isVideo() && streamMediaData.hasConfigInfo && !this.f77214e) {
            this.f77214e = true;
        }
        if (this.f77214e) {
            H(streamMediaData);
        }
    }

    private void K(int index, long ptsUs) {
        na0.a aVar = this.A;
        if (aVar != null) {
            aVar.K(index, ptsUs);
        }
    }

    private void L(StreamMediaData esBuffer) {
        int i11;
        if (esBuffer.isVideo() && esBuffer.hasConfigInfo) {
            int[] iArrI = I(esBuffer);
            if (iArrI == null || iArrI.length != 2) {
                esBuffer.hasConfigInfo = false;
            } else {
                esBuffer.width = iArrI[0];
                esBuffer.height = iArrI[1];
            }
        }
        if (esBuffer.isVideo() && (i11 = esBuffer.panoramaIndex) >= 0) {
            K(i11, esBuffer.ptsUs);
        }
        J(esBuffer);
    }

    @Override // r40.b
    public void A(float kBs) {
        r40.b bVar = this.M;
        if (bVar != null) {
            bVar.A(kBs);
        }
    }

    @Override // hc0.d
    public boolean B() {
        return this.f77215f;
    }

    @Override // hc0.d
    public void C(boolean enable) {
        this.B = enable;
    }

    @Override // hc0.d
    public void D() {
        r40.c cVar = this.f77224v;
        if (cVar != null) {
            cVar.b();
            this.f77224v = null;
        }
        r40.d dVar = this.f77225w;
        if (dVar != null) {
            dVar.b();
            this.f77225w = null;
        }
    }

    @Override // hc0.d
    public void a(@NonNull YUVBuffer buffer) {
        bc0.g gVar = this.f77217i;
        if (gVar != null) {
            gVar.a(buffer);
        }
    }

    @Override // hc0.d
    public void b() {
        bc0.g gVar = this.f77217i;
        if (gVar != null) {
            gVar.b();
        }
    }

    @Override // bc0.c
    public void c() {
        ic0.a aVar = this.L;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // hc0.d
    public void clear() {
        this.f77215f = false;
        this.f77216g = -1L;
        a50.b bVar = this.f77223s;
        if (bVar != null) {
            bVar.a();
            this.f77223s.i();
            this.f77223s = null;
        }
        this.f77226x.clear();
        this.f77228z.clear();
    }

    @Override // bc0.c
    public void d() {
        ic0.a aVar = this.L;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // hc0.d
    public void destroy() {
        ic0.b bVar;
        this.f77214e = false;
        this.f77226x.clear();
        this.f77228z.clear();
        bc0.g gVar = this.f77217i;
        if (gVar != null) {
            gVar.destroy();
            this.f77217i = null;
        }
        this.f77219o = true;
        y40.b bVar2 = this.f77218k;
        if (bVar2 != null) {
            bVar2.destroy();
            this.f77218k = null;
        }
        if (k() && (bVar = this.Q) != null) {
            bVar.onPanoFailed(-1, "video play destroy");
        }
        r40.c cVar = this.f77224v;
        if (cVar != null) {
            cVar.b();
            this.f77224v = null;
        }
        r40.d dVar = this.f77225w;
        if (dVar != null) {
            dVar.b();
            this.f77225w = null;
        }
    }

    @Override // a50.b.a
    public void e(AudioFrame frame) {
        ic0.c cVar;
        if (!this.H.contains(2) || (cVar = this.I) == null) {
            return;
        }
        cVar.o(frame);
    }

    @Override // hc0.d
    public void f(StreamMediaData esBuffer) {
        L(esBuffer);
    }

    @Override // hc0.d
    public void g() {
        this.f77215f = true;
    }

    @Override // hc0.d
    public void i(boolean useNs) {
        this.f77220p = useNs;
    }

    @Override // hc0.d
    public boolean j() {
        na0.a aVar = this.A;
        if (aVar != null) {
            return aVar.y();
        }
        return false;
    }

    @Override // hc0.d
    public boolean k() {
        na0.a aVar = this.A;
        if (aVar == null || !aVar.y()) {
            return false;
        }
        na0.a aVar2 = this.A;
        if (aVar2 == null) {
            return true;
        }
        aVar2.H();
        this.A = null;
        return true;
    }

    @Override // hc0.d
    public void l(boolean isLegacyModel) {
        this.f77222r = isLegacyModel;
    }

    @Override // hc0.d
    public void m(ic0.a callback) {
        this.L = callback;
    }

    @Override // hc0.d
    public void n(boolean isRunning) {
        a50.b bVar = this.f77223s;
        if (bVar != null) {
            bVar.e(isRunning);
        }
    }

    @Override // hc0.d
    public void o(ic0.c callback) {
        this.I = callback;
    }

    @Override // hc0.d
    public void p(r40.b speedCallback) {
        this.M = speedCallback;
    }

    @Override // hc0.d
    public void q(ic0.b panoramaCallback) {
        this.Q = panoramaCallback;
    }

    @Override // bc0.c
    public void r(YUVBuffer yuvBuffer, boolean isLive) {
        ic0.c cVar;
        byte[] bArrRemove;
        if (!this.f77226x.isEmpty() && (bArrRemove = this.f77226x.remove(Long.valueOf(yuvBuffer.presentationTimeUs))) != null) {
            this.f77228z.clear();
            Iterator<DetectUnit> it = this.f77227y.c(bArrRemove).iterator();
            while (it.hasNext()) {
                this.f77228z.add(this.f77227y.d(it.next(), yuvBuffer.width, yuvBuffer.height));
            }
        }
        yuvBuffer.detectRectList.clear();
        yuvBuffer.detectRectList.addAll(this.f77228z);
        na0.a aVar = this.A;
        if (aVar != null) {
            aVar.s(yuvBuffer);
        }
        if (!this.H.contains(1) || (cVar = this.I) == null) {
            return;
        }
        cVar.k(yuvBuffer, isLive);
    }

    @Override // bc0.c
    public void s(boolean hardware) {
        this.f77219o = hardware;
        ic0.a aVar = this.L;
        if (aVar != null) {
            aVar.j();
        }
    }

    @Override // hc0.d
    public void t(r40.a fpsCallback) {
        this.P = fpsCallback;
    }

    @Override // hc0.d
    public boolean u(int panoramaNum, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic) {
        na0.a aVar = this.A;
        if (aVar != null) {
            aVar.H();
            this.A = null;
        }
        return G(panoramaNum, angle, fov, k11, d11, capturePanoramic, !this.f77219o);
    }

    @Override // hc0.d
    public void v(int mime) {
        this.H.add(Integer.valueOf(mime));
    }

    @Override // r40.a
    public void w(int fps) {
        r40.a aVar = this.P;
        if (aVar != null) {
            aVar.w(fps);
        }
    }

    @Override // hc0.d
    public void x(boolean useHs) {
        this.f77221q = useHs;
    }

    @Override // hc0.d
    public long y() {
        return this.f77216g;
    }

    public c(boolean isLiveStream) {
        this.f77210a = "TPVideoInputEngineLegacy";
        this.f77220p = true;
        this.f77221q = true;
        this.f77222r = false;
        this.f77211b = isLiveStream;
        this.f77214e = false;
        this.f77215f = false;
        this.f77216g = -1L;
        this.f77219o = true;
        this.B = false;
        this.f77212c = new DecoderProperty();
        this.f77213d = new g();
        this.H = new HashSet();
        this.f77226x = new HashMap();
        this.f77228z = new ArrayList();
        this.f77227y = new x40.d();
    }

    @Override // hc0.d
    public void h(boolean hardware) {
    }

    @Override // hc0.d
    public void z(boolean useAec) {
    }
}
