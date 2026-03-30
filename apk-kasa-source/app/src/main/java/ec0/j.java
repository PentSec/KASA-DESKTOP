package ec0;

import android.os.Handler;
import android.os.Looper;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpdemux.tsdemux.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: VideoDataFetcher.java */
/* JADX INFO: loaded from: classes6.dex */
public class j implements b.InterfaceC0414b, lc0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f75110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ec0.a f75111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private nc0.b f75112c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.tplink.libtpdemux.tsdemux.b f75115f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f75120p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75113d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f75114e = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l f75121q = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f75116g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f75117i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<Long, b> f75118k = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<Long> f75119o = new ArrayList();

    /* JADX INFO: compiled from: VideoDataFetcher.java */
    class a implements l {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(final Exception e11) {
            if (j.this.f75111b != null) {
                j.this.f75111b.c(e11);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j() {
            if (j.this.f75111b != null) {
                j.this.f75111b.onStart();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(final long ptsMs) {
            if (j.this.f75111b != null) {
                j.this.f75111b.b(ptsMs);
            }
        }

        @Override // ec0.l
        public long a() {
            return j.this.f75117i / 1000;
        }

        @Override // ec0.l
        public void b(byte[] video, boolean isIframe, final long ptsMs) {
            j.this.f75117i = ptsMs;
            j.this.F(new Runnable() { // from class: ec0.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75107a.k(ptsMs);
                }
            });
            j.this.t(video, isIframe, ptsMs);
            j.this.w(ptsMs);
        }

        @Override // ec0.l
        public void c(final Exception e11) {
            j.this.f75113d = true;
            j.this.f75114e = true;
            j.this.F(new Runnable() { // from class: ec0.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75105a.i(e11);
                }
            });
        }

        @Override // ec0.l
        public void d() {
            j.this.f75117i = 0L;
            j.this.x();
        }

        @Override // ec0.l
        public void e() {
            j.this.F(new Runnable() { // from class: ec0.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75109a.j();
                }
            });
            if (!j.this.f75113d) {
                j.this.G();
            }
            j.this.f75113d = false;
        }
    }

    /* JADX INFO: compiled from: VideoDataFetcher.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f75123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<byte[]> f75125c = new ArrayList();

        public b(long ptsMs, boolean isIFrame) {
            this.f75123a = ptsMs;
            this.f75124b = isIFrame;
        }
    }

    j(m videoInfo) {
        this.f75110a = videoInfo;
        jc0.b bVar = new jc0.b(1, 0);
        this.f75112c = bVar;
        bVar.h();
        this.f75112c.j(this);
        com.tplink.libtpdemux.tsdemux.b bVar2 = new com.tplink.libtpdemux.tsdemux.b();
        this.f75115f = bVar2;
        bVar2.E(this);
        this.f75120p = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final ec0.a callback) {
        if (this.f75111b != null) {
            callback.onCancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(final int errorCode, final String filePath) {
        ec0.a aVar = this.f75111b;
        if (aVar != null) {
            aVar.c(new MediaException(errorCode, filePath));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(final int errorCode) {
        ec0.a aVar = this.f75111b;
        if (aVar != null) {
            aVar.c(new MediaException(errorCode, "encode error:" + errorCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(final String filePath) {
        ec0.a aVar = this.f75111b;
        if (aVar != null) {
            aVar.a(filePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        Handler handler = this.f75120p;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        nc0.b bVar = this.f75112c;
        if (bVar != null) {
            bVar.e();
        }
    }

    private void H(boolean isIframe, long ptsMs) {
        long jLongValue;
        if (!isIframe) {
            Iterator<Map.Entry<Long, b>> it = this.f75118k.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, b> next = it.next();
                if (next.getKey().longValue() >= ptsMs - 67) {
                    it.remove();
                    this.f75119o.remove(next.getKey());
                }
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int size = this.f75119o.size();
        while (true) {
            size--;
            if (size < 0) {
                jLongValue = 0;
                break;
            }
            jLongValue = this.f75119o.get(size).longValue();
            b bVar = this.f75118k.get(Long.valueOf(jLongValue));
            if (jLongValue < ptsMs && bVar != null && bVar.f75124b) {
                break;
            }
        }
        if (jLongValue > 0) {
            for (Map.Entry<Long, b> entry : this.f75118k.entrySet()) {
                if (entry.getKey().longValue() >= jLongValue) {
                    break;
                }
                linkedHashMap.put(entry.getKey(), entry.getValue());
                arrayList.add(entry.getKey());
            }
        }
        this.f75118k.clear();
        this.f75119o.clear();
        this.f75118k.putAll(linkedHashMap);
        this.f75119o.addAll(arrayList);
    }

    private void I() {
        nc0.b bVar = this.f75112c;
        if (bVar != null) {
            bVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(byte[] video, boolean isIframe, long ptsMs) {
        if (this.f75114e) {
            v70.d.e("VideoStreamFetch", "stitch, isIframe:" + isIframe + " ptsMs " + ptsMs);
            this.f75114e = false;
            H(isIframe, ptsMs);
        }
        b bVar = this.f75118k.get(Long.valueOf(ptsMs));
        if (bVar == null) {
            bVar = new b(ptsMs, isIframe);
            this.f75118k.put(Long.valueOf(ptsMs), bVar);
            this.f75119o.add(Long.valueOf(ptsMs));
        }
        bVar.f75125c.add(video);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(long ptsMs) {
        Iterator<Long> it = this.f75119o.iterator();
        while (it.hasNext()) {
            Long next = it.next();
            if (next != null) {
                if (ptsMs - next.longValue() < 2000) {
                    return;
                }
                it.remove();
                b bVarRemove = this.f75118k.remove(next);
                if (bVarRemove != null) {
                    for (byte[] bArr : bVarRemove.f75125c) {
                        this.f75115f.B(bArr, bArr.length);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        Iterator<Map.Entry<Long, b>> it = this.f75118k.entrySet().iterator();
        while (it.hasNext()) {
            for (byte[] bArr : it.next().getValue().f75125c) {
                this.f75115f.B(bArr, bArr.length);
            }
        }
        this.f75118k.clear();
        this.f75119o.clear();
        nc0.b bVar = this.f75112c;
        if (bVar != null) {
            bVar.b();
        }
    }

    private void y(StreamMediaData esBuffer) {
        if (esBuffer.isVideo()) {
            nc0.b bVar = this.f75112c;
            if (bVar != null) {
                bVar.a(esBuffer);
                return;
            }
            return;
        }
        byte[] bArr = esBuffer.rawData;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        byte[] bArrA = y40.e.a(bArr, bArr.length);
        esBuffer.format = DataFormat.AUDIO_MP2T;
        esBuffer.mimeType = MediaMimeType.AUDIO_RAW;
        esBuffer.rawData = bArrA;
        nc0.b bVar2 = this.f75112c;
        if (bVar2 != null) {
            bVar2.a(esBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        ec0.a aVar = this.f75111b;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    void E(final ec0.a callback) {
        this.f75111b = callback;
        if (this.f75116g.get()) {
            F(new Runnable() { // from class: ec0.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75095a.A(callback);
                }
            });
        } else {
            cc0.b.b().e(this.f75110a, this.f75121q);
        }
    }

    void J(int newClientId) {
        this.f75110a.h(newClientId);
    }

    @Override // lc0.a
    public void b(String timestamp, final String filePath) {
        if (this.f75116g.get()) {
            o40.a.h(filePath);
        } else {
            F(new Runnable() { // from class: ec0.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75103a.D(filePath);
                }
            });
        }
    }

    @Override // lc0.a
    public void e(final int errorCode, String timestamp, final String filePath) {
        if (this.f75116g.get()) {
            if (filePath != null) {
                o40.a.h(filePath);
            }
        } else if (errorCode == -3200003 || errorCode == -3200004 || errorCode == -3200005) {
            F(new Runnable() { // from class: ec0.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75098a.B(errorCode, filePath);
                }
            });
        } else {
            F(new Runnable() { // from class: ec0.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75101a.C(errorCode);
                }
            });
        }
    }

    @Override // com.tplink.libtpdemux.tsdemux.b.InterfaceC0414b
    public void n(StreamMediaData esBuffer, int programID) {
        y(esBuffer);
    }

    void u() {
        this.f75116g.set(true);
        I();
        cc0.b.b().a(this.f75110a);
        F(new Runnable() { // from class: ec0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f75097a.z();
            }
        });
    }

    void v() {
        this.f75118k.clear();
        this.f75119o.clear();
        nc0.b bVar = this.f75112c;
        if (bVar != null) {
            bVar.destroy();
            this.f75112c = null;
        }
        this.f75115f.C();
        Handler handler = this.f75120p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f75120p = null;
    }

    @Override // lc0.a
    public void recordProgress(long recordTime) {
    }
}
