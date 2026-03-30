package hc0;

import a50.b;
import androidx.annotation.NonNull;
import bc0.e;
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

/* JADX INFO: compiled from: TPVideoInputEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements d, b.a, bc0.c, r40.b, r40.a {
    private na0.a A;
    private boolean B;
    private final Set<Integer> H;
    private ic0.c I;
    private ic0.a L;
    private r40.b M;
    private r40.a P;
    private ic0.b Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f77191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DecoderProperty f77192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f77193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f77196g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private bc0.g f77197i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y40.b f77198k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f77199o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f77200p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f77201q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f77202r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a50.b f77203s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private r40.c f77204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r40.d f77205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map<Long, byte[]> f77206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final x40.d f77207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List<DetectRect> f77208z;

    /* JADX INFO: compiled from: TPVideoInputEngine.java */
    class a implements a.d {
        a() {
        }

        @Override // na0.a.d
        public void a(int errorCode, String msg) {
            b.this.k();
            if (b.this.Q != null) {
                b.this.Q.onPanoFailed(errorCode, msg);
            }
        }

        @Override // na0.a.d
        public void b(int width, int height, int stride, float progress) {
            if (b.this.Q != null) {
                b.this.Q.onPanoProcess(width, height, stride, progress);
            }
        }

        @Override // na0.a.d
        public void c(String imagePath, int angle, int width, int height, boolean isCapture) {
            b.this.k();
            if (b.this.Q != null) {
                b.this.Q.onPanoSuccess(imagePath, angle, width, height, isCapture);
            }
        }
    }

    public b() {
        this(false);
    }

    private void F(int samplesRate) {
        if (this.f77203s == null) {
            a50.b bVar = new a50.b(samplesRate, this);
            this.f77203s = bVar;
            if (this.f77200p) {
                bVar.b(2);
            }
            if (this.f77201q) {
                this.f77203s.b(8);
                if (this.f77202r) {
                    this.f77203s.c(1);
                } else {
                    this.f77203s.c(0);
                }
            }
            this.f77203s.g(o40.a.j());
            this.f77203s.b(16);
            this.f77203s.h();
        }
    }

    private boolean G(int panoramaNum, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic, boolean legacyMode) {
        if (!this.f77191b || panoramaNum <= 0 || fov <= 0.0f || k11 == null || d11 == null) {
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
                AudioFrame audioFrame = new AudioFrame(esBuffer.playTimeMs, esBuffer.ptsUs, I(esBuffer));
                audioFrame.setSampleFrequency(esBuffer.samplesRate);
                F(esBuffer.samplesRate);
                this.f77203s.f(audioFrame);
                return;
            }
            this.f77196g = esBuffer.playTimeMs;
            if (this.H.contains(3) && (cVar2 = this.I) != null) {
                cVar2.m(esBuffer.m105clone());
            }
            J(esBuffer);
            if (esBuffer.sei != null) {
                this.f77206x.put(Long.valueOf(esBuffer.ptsUs), esBuffer.sei);
            }
        }
    }

    private byte[] I(StreamMediaData esBuffer) {
        if (this.f77198k == null) {
            if (MediaMimeType.AUDIO_AAC.equals(esBuffer.mimeType)) {
                this.f77198k = new y40.a(4096);
            } else if (MediaMimeType.AUDIO_G711_MLAW.equals(esBuffer.mimeType)) {
                this.f77198k = new y40.d(MediaMimeType.AUDIO_G711_MLAW);
            } else {
                this.f77198k = new y40.d();
            }
        }
        return this.f77198k.a(esBuffer.rawData, esBuffer.ptsUs);
    }

    private void J(StreamMediaData esBuffer) {
        if (this.f77197i == null) {
            v70.d.c("TPVideoInputEngine", "useHardwareDecoder " + this.f77199o);
            if (this.f77199o) {
                this.f77197i = new e(this.f77191b);
            } else {
                this.f77197i = new bc0.d(this.f77191b);
            }
            this.f77197i.g(this);
        }
        if (this.f77197i.f(esBuffer) == -81) {
            bc0.g gVar = this.f77197i;
            if (gVar != null) {
                gVar.destroy();
                this.f77197i = null;
            }
            if (this.f77199o) {
                this.f77199o = false;
                v70.d.c("TPVideoInputEngine", "switch decoder " + this.f77199o);
                bc0.d dVar = new bc0.d(this.f77191b);
                this.f77197i = dVar;
                dVar.g(this);
                this.f77197i.f(esBuffer);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] K(com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData r8) {
        /*
            r7 = this;
            boolean r0 = r8.isVideo()
            r1 = 0
            if (r0 == 0) goto L8c
            boolean r0 = r8.hasConfigInfo
            if (r0 == 0) goto L8c
            byte[] r0 = r8.rawData
            if (r0 == 0) goto L8c
            x40.g r2 = r7.f77193d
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
            com.tplink.libtpmediakitutility.DecoderProperty r1 = r7.f77192c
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
            com.tplink.libtpmediakitutility.DecoderProperty r1 = r7.f77192c
            r1.b(r8, r0)
            int r8 = r0.b()
            int r0 = r0.a()
            int[] r1 = new int[r5]
            r1[r4] = r8
            r1[r6] = r0
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hc0.b.K(com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData):int[]");
    }

    private void L(StreamMediaData streamMediaData) {
        if (this.f77191b) {
            if (this.f77204v == null) {
                r40.c cVar = new r40.c();
                this.f77204v = cVar;
                cVar.c(this);
            }
            byte[] bArr = streamMediaData.rawData;
            if (bArr != null) {
                this.f77204v.a(bArr.length);
            }
            if (this.f77205w == null) {
                r40.d dVar = new r40.d();
                this.f77205w = dVar;
                dVar.e(this);
            }
            if (streamMediaData.isVideo()) {
                this.f77205w.a(1);
            }
        }
        if (streamMediaData.isVideo() && streamMediaData.hasConfigInfo && !this.f77194e) {
            this.f77194e = true;
        }
        if (this.f77194e) {
            H(streamMediaData);
        }
    }

    private void M(int index, long ptsUs) {
        na0.a aVar = this.A;
        if (aVar != null) {
            aVar.K(index, ptsUs);
        }
    }

    private void N(StreamMediaData esBuffer) {
        int i11;
        if (esBuffer.isVideo() && esBuffer.hasConfigInfo) {
            int[] iArrK = K(esBuffer);
            if (iArrK == null || iArrK.length != 2) {
                esBuffer.hasConfigInfo = false;
            } else {
                esBuffer.width = iArrK[0];
                esBuffer.height = iArrK[1];
            }
        }
        if (esBuffer.isVideo() && (i11 = esBuffer.panoramaIndex) >= 0) {
            M(i11, esBuffer.ptsUs);
        }
        L(esBuffer);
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
        return this.f77195f;
    }

    @Override // hc0.d
    public void C(boolean enable) {
        this.B = enable;
    }

    @Override // hc0.d
    public void D() {
        r40.c cVar = this.f77204v;
        if (cVar != null) {
            cVar.b();
            this.f77204v = null;
        }
        r40.d dVar = this.f77205w;
        if (dVar != null) {
            dVar.b();
            this.f77205w = null;
        }
    }

    @Override // hc0.d
    public void a(@NonNull YUVBuffer buffer) {
        bc0.g gVar = this.f77197i;
        if (gVar != null) {
            gVar.a(buffer);
        }
    }

    @Override // hc0.d
    public void b() {
        bc0.g gVar = this.f77197i;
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
        this.f77195f = false;
        this.f77196g = -1L;
        a50.b bVar = this.f77203s;
        if (bVar != null) {
            bVar.a();
            this.f77203s.i();
            this.f77203s = null;
        }
        this.f77206x.clear();
        this.f77208z.clear();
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
        this.f77194e = false;
        this.f77206x.clear();
        this.f77208z.clear();
        bc0.g gVar = this.f77197i;
        if (gVar != null) {
            gVar.destroy();
            this.f77197i = null;
        }
        y40.b bVar2 = this.f77198k;
        if (bVar2 != null) {
            bVar2.destroy();
            this.f77198k = null;
        }
        if (k() && (bVar = this.Q) != null) {
            bVar.onPanoFailed(-1, "video play destroy");
        }
        r40.c cVar = this.f77204v;
        if (cVar != null) {
            cVar.b();
            this.f77204v = null;
        }
        r40.d dVar = this.f77205w;
        if (dVar != null) {
            dVar.b();
            this.f77205w = null;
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
        N(esBuffer);
    }

    @Override // hc0.d
    public void g() {
        this.f77195f = true;
    }

    @Override // hc0.d
    public void h(boolean hardware) {
        this.f77199o = hardware;
    }

    @Override // hc0.d
    public void i(boolean useNs) {
        this.f77200p = useNs;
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
        this.f77202r = isLegacyModel;
    }

    @Override // hc0.d
    public void m(ic0.a callback) {
        this.L = callback;
    }

    @Override // hc0.d
    public void n(boolean isRunning) {
        a50.b bVar = this.f77203s;
        if (bVar != null) {
            bVar.e(isRunning);
        }
    }

    @Override // hc0.d
    public void o(ic0.c listener) {
        this.I = listener;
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
        if (!this.f77206x.isEmpty() && (bArrRemove = this.f77206x.remove(Long.valueOf(yuvBuffer.presentationTimeUs))) != null) {
            this.f77208z.clear();
            Iterator<DetectUnit> it = this.f77207y.c(bArrRemove).iterator();
            while (it.hasNext()) {
                this.f77208z.add(this.f77207y.d(it.next(), yuvBuffer.width, yuvBuffer.height));
            }
        }
        yuvBuffer.detectRectList.clear();
        yuvBuffer.detectRectList.addAll(this.f77208z);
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
        return G(panoramaNum, angle, fov, k11, d11, capturePanoramic, !this.f77199o);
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
        this.f77201q = useHs;
    }

    @Override // hc0.d
    public long y() {
        return this.f77196g;
    }

    public b(boolean isLiveStream) {
        this.f77190a = "TPVideoInputEngine";
        this.f77200p = true;
        this.f77201q = true;
        this.f77202r = false;
        this.f77191b = isLiveStream;
        this.f77194e = false;
        this.f77195f = false;
        this.f77196g = -1L;
        this.B = false;
        this.f77192c = new DecoderProperty();
        this.f77193d = new g();
        this.H = new HashSet();
        this.f77206x = new HashMap();
        this.f77208z = new ArrayList();
        this.f77207y = new x40.d();
    }

    @Override // hc0.d
    public void z(boolean useAec) {
    }
}
