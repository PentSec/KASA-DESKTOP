package mc0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import androidx.work.WorkRequest;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.ESBufferQueue;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import x40.g;
import z40.a;

/* JADX INFO: compiled from: MP4DataOutput.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements g.a, a.InterfaceC0820a {
    private LinkedBlockingQueue<StreamMediaData> A;
    private ESBufferQueue<StreamMediaData> B;
    private ExecutorService C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lc0.a f82737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f82738d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b80.a f82741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f82742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z40.a f82743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private kc0.a f82744j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f82748n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediaCodec.BufferInfo f82749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ByteBuffer f82750p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediaFormat f82751q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MediaFormat f82752r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f82753s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82735a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f82736b = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f82739e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicBoolean f82755u = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List<StreamMediaData> f82756v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f82757w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List<StreamMediaData> f82758x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicBoolean f82759y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f82760z = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f82745k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f82746l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f82747m = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f82754t = false;

    public e(int trackInfo) {
        this.f82740f = trackInfo;
        t();
    }

    private void D(boolean internal) {
        u(internal);
        this.C.submit(new Runnable() { // from class: mc0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f82734a.x();
            }
        });
    }

    private void E() {
        D(true);
    }

    private void F() {
        if (this.f82748n) {
            return;
        }
        if (this.f82740f == 1) {
            MediaFormat mediaFormat = this.f82751q;
            if (mediaFormat != null) {
                this.f82741g.b(mediaFormat);
                this.f82741g.c();
                this.f82748n = true;
                return;
            }
            return;
        }
        MediaFormat mediaFormat2 = this.f82751q;
        if (mediaFormat2 == null || this.f82752r == null) {
            return;
        }
        this.f82741g.b(mediaFormat2);
        this.f82741g.a(this.f82752r);
        this.f82741g.c();
        this.f82748n = true;
    }

    private void H(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        b80.a aVar = this.f82741g;
        if (aVar == null || !this.f82748n) {
            return;
        }
        if (this.f82745k <= 0) {
            this.f82745k = ptsUs;
        }
        long j11 = ptsUs - this.f82745k;
        bufferInfo.presentationTimeUs = j11;
        long j12 = this.f82747m;
        if (j12 <= 0 || j12 <= j11) {
            if (j11 < 0) {
                return;
            }
            this.f82747m = j11;
            aVar.e(byteBuffer, bufferInfo);
            return;
        }
        v70.d.e("MP4", "markPtsA " + this.f82747m + " presentationTimeUs " + bufferInfo.presentationTimeUs);
    }

    private void I(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        if (this.f82741g == null || !this.f82748n) {
            return;
        }
        if (this.f82745k <= 0) {
            this.f82745k = ptsUs;
        }
        long j11 = ptsUs - this.f82745k;
        bufferInfo.presentationTimeUs = j11;
        long j12 = this.f82746l;
        if (j12 > 0 && j12 > j11) {
            v70.d.e("MP4", "markPtsV " + this.f82746l + " presentationTimeUs " + bufferInfo.presentationTimeUs);
            return;
        }
        if (j11 < 0) {
            return;
        }
        this.f82746l = j11;
        long j13 = j11 / 1000;
        this.f82738d = j13;
        lc0.a aVar = this.f82737c;
        if (aVar != null) {
            aVar.recordProgress(j13);
        }
        this.f82741g.g(byteBuffer, bufferInfo);
    }

    private void f(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        if ((bufferInfo.flags & 2) != 0) {
            return;
        }
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.format = DataFormat.AUDIO_MP2T;
        streamMediaData.mimeType = MediaMimeType.AUDIO_AAC;
        streamMediaData.offset = 0;
        int i11 = bufferInfo.size;
        streamMediaData.size = i11;
        streamMediaData.flags = bufferInfo.flags;
        byte[] bArr = new byte[i11];
        streamMediaData.rawData = bArr;
        byteBuffer.get(bArr);
        streamMediaData.ptsUs = ptsUs;
        this.B.offer(streamMediaData);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g(byte[] r8, java.lang.String r9, long r10) {
        /*
            r7 = this;
            com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData r0 = new com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData
            r0.<init>()
            com.tplink.libtpappcommonmedia.bean.stream.DataFormat r1 = com.tplink.libtpappcommonmedia.bean.stream.DataFormat.VIDEO_MP2T
            r0.format = r1
            r0.mimeType = r9
            r1 = 0
            r0.offset = r1
            int r2 = r8.length
            r0.size = r2
            java.lang.String r2 = "video/avc"
            boolean r9 = r2.equals(r9)
            r2 = -1
            r3 = 2
            r4 = 4
            r5 = 1
            if (r9 == 0) goto L3e
            r9 = r8[r4]
            r4 = r9 & 31
            r6 = 5
            if (r4 != r6) goto L25
            goto L47
        L25:
            r4 = r9 & 31
            r5 = 7
            if (r4 == r5) goto L6e
            r4 = r9 & 31
            r5 = 8
            if (r4 != r5) goto L31
            goto L6e
        L31:
            r3 = r9 & 31
            r4 = 6
            if (r3 == r4) goto L3c
            r9 = r9 & 31
            r3 = 9
            if (r9 != r3) goto L6f
        L3c:
            r1 = r2
            goto L6f
        L3e:
            r9 = r8[r4]
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 19
            if (r4 != r6) goto L49
        L47:
            r1 = r5
            goto L6f
        L49:
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 32
            if (r4 == r6) goto L6e
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 33
            if (r4 == r6) goto L6e
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 34
            if (r4 != r6) goto L5f
            goto L6e
        L5f:
            r3 = r9 & 126(0x7e, float:1.77E-43)
            int r3 = r3 >> r5
            r4 = 39
            if (r3 == r4) goto L3c
            r9 = r9 & 126(0x7e, float:1.77E-43)
            int r9 = r9 >> r5
            r3 = 40
            if (r9 != r3) goto L6f
            goto L3c
        L6e:
            r1 = r3
        L6f:
            if (r1 < 0) goto L7c
            r0.flags = r1
            r0.rawData = r8
            r0.ptsUs = r10
            com.tplink.libtpappcommonmedia.bean.stream.ESBufferQueue<com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData> r8 = r7.B
            r8.offer(r0)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mc0.e.g(byte[], java.lang.String, long):void");
    }

    private void h(StreamMediaData esBuffer) {
        if (this.f82753s == null || !esBuffer.isKeyFrame) {
            return;
        }
        int iS = MediaMimeType.VIDEO_HEVC.equals(esBuffer.mimeType) ? s(esBuffer.rawData) : r(esBuffer.rawData);
        Log.d(this.f82735a, "externalDataIndex " + iS);
        if (iS > 0) {
            byte[] bArr = this.f82753s;
            if (n(bArr, bArr.length, esBuffer.rawData, iS)) {
                Log.d(this.f82735a, "externalChange");
                o();
                E();
            }
        }
    }

    private void i(StreamMediaData esBuffer) {
        if (esBuffer.isKeyFrame) {
            if (!this.f82744j.l()) {
                this.f82744j.a(esBuffer.mimeType, esBuffer.rawData);
            }
            if (this.f82744j.l() && this.f82751q == null) {
                this.f82751q = this.f82744j.i();
                this.f82753s = this.f82744j.g();
                Log.e(this.f82735a, "vFormat " + this.f82751q);
            }
        }
    }

    private int j() {
        StreamMediaData streamMediaDataTake;
        long jQ = q();
        boolean z11 = false;
        while (this.f82739e.get() && !this.f82755u.get() && !this.f82757w.get()) {
            try {
                streamMediaDataTake = this.A.take();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                streamMediaDataTake = null;
            }
            if (streamMediaDataTake != null && streamMediaDataTake.rawData != null) {
                if (!z11 && streamMediaDataTake.isKeyFrame) {
                    z11 = true;
                }
                if (z11) {
                    m(streamMediaDataTake);
                    jQ -= (long) streamMediaDataTake.rawData.length;
                    y(this.f82740f == 1);
                    if (jQ < 0) {
                        this.f82739e.set(false);
                        return -3200003;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0;
    }

    private void m(StreamMediaData esBuffer) {
        byte[] bArr = esBuffer.rawData;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        long j11 = esBuffer.ptsUs;
        if (esBuffer.isVideo()) {
            if (esBuffer.isKeyFrame) {
                i(esBuffer);
            }
            F();
            this.f82742h.a(bArr, esBuffer.mimeType, j11);
            return;
        }
        if (this.f82743i == null) {
            z40.a aVar = new z40.a(this);
            this.f82743i = aVar;
            if (this.f82754t) {
                aVar.i(8000, 32000, 1, true);
            } else {
                aVar.h(8000, 32000, 1);
            }
        }
        if (!this.f82743i.e()) {
            this.f82740f = 1;
            return;
        }
        try {
            this.f82743i.a(bArr, j11);
        } catch (Exception e11) {
            e11.printStackTrace();
            Log.e(this.f82735a, "e " + e11.toString());
        }
    }

    private boolean n(byte[] external1, int length1, byte[] external2, int length2) {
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

    private void o() {
        this.f82755u.set(true);
        this.A.offer(new StreamMediaData());
        if (this.f82759y.get()) {
            synchronized (this.f82760z) {
                try {
                    this.f82760z.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
        this.f82755u.set(false);
    }

    private long p() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (IllegalArgumentException e11) {
            v70.d.e(this.f82735a, Log.getStackTraceString(e11));
            return 0L;
        }
    }

    private long q() {
        return p() - 419430400;
    }

    private int r(byte[] raw) {
        boolean z11 = false;
        for (int i11 = 0; i11 < raw.length - 5; i11++) {
            if (z11 && raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1) {
                return i11;
            }
            if (raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1 && (raw[i11 + 4] & 31) == 8) {
                z11 = true;
            }
        }
        return 0;
    }

    private int s(byte[] raw) {
        boolean z11 = false;
        for (int i11 = 0; i11 < raw.length - 5; i11++) {
            if (z11 && raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1) {
                return i11;
            }
            if (raw[i11] == 0 && raw[i11 + 1] == 0 && raw[i11 + 2] == 0 && raw[i11 + 3] == 1 && ((raw[i11 + 4] & 126) >> 1) == 34) {
                z11 = true;
            }
        }
        return 0;
    }

    private void t() {
        this.f82749o = new MediaCodec.BufferInfo();
        this.f82750p = ByteBuffer.allocateDirect(524288);
        this.A = new LinkedBlockingQueue<>();
        this.B = new ESBufferQueue<>(15);
        this.f82742h = new g(this);
        this.f82744j = new kc0.a();
        this.C = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: mc0.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return e.w(runnable);
            }
        });
    }

    private void u(boolean internal) {
        this.f82739e.set(true);
        this.f82759y.set(false);
        this.f82757w.set(false);
        this.f82758x.clear();
        if (!internal) {
            this.f82755u.set(false);
            this.f82756v.clear();
        }
        this.B.clear();
        this.f82738d = 0L;
        this.f82748n = false;
        this.f82745k = 0L;
        this.f82746l = -1L;
        this.f82747m = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread w(Runnable r11) {
        Thread thread = new Thread(r11);
        thread.setName("videoMux");
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        lc0.a aVar = this.f82737c;
        if (aVar != null) {
            aVar.recordProgress(this.f82738d);
        }
        if (q() < 0) {
            lc0.a aVar2 = this.f82737c;
            if (aVar2 != null) {
                aVar2.e(-3200002, null, null);
            }
            G();
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strE = o40.a.e();
        if (this.f82754t) {
            strE = o40.a.f();
        }
        String str = strE + File.separator + strValueOf + ".mp4";
        this.f82741g = new b80.a(str);
        this.f82759y.set(true);
        int iJ = j();
        if (this.f82755u.get()) {
            Iterator<StreamMediaData> it = this.f82756v.iterator();
            while (it.hasNext()) {
                m(it.next());
                y(this.f82740f == 1);
            }
            y(true);
            iJ = -3200005;
        } else if (this.f82757w.get()) {
            if (!this.A.isEmpty()) {
                this.f82758x.addAll(this.A);
                this.A.clear();
                this.A.offer(new StreamMediaData());
            }
            Iterator<StreamMediaData> it2 = this.f82758x.iterator();
            while (it2.hasNext()) {
                m(it2.next());
                y(this.f82740f == 1);
            }
        }
        if (iJ == 0) {
            y(true);
        }
        b80.a aVar3 = this.f82741g;
        if (aVar3 != null) {
            aVar3.d();
            this.f82748n = false;
        } else {
            iJ = -1;
        }
        z40.a aVar4 = this.f82743i;
        if (aVar4 != null) {
            aVar4.j();
            this.f82743i = null;
        }
        this.f82752r = null;
        kc0.a aVar5 = this.f82744j;
        if (aVar5 != null) {
            aVar5.f();
        }
        this.f82751q = null;
        this.f82752r = null;
        this.f82753s = null;
        this.f82759y.set(false);
        synchronized (this.f82760z) {
            this.f82760z.notifyAll();
        }
        if (iJ == -3200005) {
            if (this.f82738d <= 2000) {
                o40.a.h(str);
                return;
            }
            lc0.a aVar6 = this.f82737c;
            if (aVar6 != null) {
                aVar6.e(iJ, strValueOf, str);
                return;
            }
            return;
        }
        if (iJ == -3200003) {
            lc0.a aVar7 = this.f82737c;
            if (aVar7 != null) {
                aVar7.e(iJ, strValueOf, str);
                return;
            }
            return;
        }
        if (iJ == 0) {
            lc0.a aVar8 = this.f82737c;
            if (aVar8 != null) {
                aVar8.b(strValueOf, str);
                return;
            }
            return;
        }
        o40.a.h(str);
        lc0.a aVar9 = this.f82737c;
        if (aVar9 != null) {
            aVar9.e(-1, null, null);
        }
    }

    private void y(boolean flush) {
        byte[] bArr;
        do {
            StreamMediaData streamMediaData = (StreamMediaData) this.B.take();
            if (streamMediaData == null || (bArr = streamMediaData.rawData) == null) {
                flush = false;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f82749o;
                bufferInfo.size = streamMediaData.size;
                bufferInfo.flags = streamMediaData.flags;
                bufferInfo.offset = streamMediaData.offset;
                bufferInfo.presentationTimeUs = streamMediaData.ptsUs;
                ByteBuffer byteBuffer = this.f82750p;
                if (byteBuffer == null || bArr.length > byteBuffer.capacity()) {
                    this.f82750p = ByteBuffer.allocateDirect(streamMediaData.rawData.length);
                }
                this.f82750p.clear();
                this.f82750p.put(streamMediaData.rawData);
                if (streamMediaData.isVideo()) {
                    I(this.f82749o, this.f82750p, streamMediaData.ptsUs);
                } else {
                    H(this.f82749o, this.f82750p, streamMediaData.ptsUs);
                }
            }
        } while (flush);
    }

    public void A(lc0.a callback) {
        this.f82737c = callback;
    }

    public void B(boolean tmp) {
        this.f82754t = tmp;
    }

    public void C() {
        D(false);
    }

    public void G() {
        this.f82739e.set(false);
        this.A.offer(new StreamMediaData());
    }

    @Override // z40.a.InterfaceC0820a
    public void a(MediaFormat format) {
        Log.e(this.f82735a, "aFormat " + format);
        if (this.f82752r == null) {
            this.f82752r = format;
        }
        F();
    }

    @Override // x40.g.a
    public void b(byte[] data, String mime, long ptsUs) {
        F();
        g(data, mime, ptsUs);
    }

    @Override // z40.a.InterfaceC0820a
    public void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long ptsUs) {
        F();
        f(bufferInfo, byteBuffer, ptsUs);
    }

    public void k() {
        if (this.f82750p != null) {
            this.f82750p = null;
        }
        this.A.clear();
        this.A.offer(new StreamMediaData());
        this.B.clear();
    }

    public void l() {
        this.f82757w.set(true);
        this.A.offer(new StreamMediaData());
        if (this.f82759y.get()) {
            synchronized (this.f82760z) {
                try {
                    this.f82760z.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
        v70.d.e(this.f82735a, "drain");
        this.f82757w.set(false);
    }

    public boolean v() {
        return this.f82740f == 1;
    }

    public void z(StreamMediaData esBuffer) {
        if (esBuffer == null || esBuffer.rawData == null) {
            return;
        }
        if (esBuffer.isVideo()) {
            i(esBuffer);
        }
        if (!this.f82739e.get() && esBuffer.isVideo() && esBuffer.isKeyFrame) {
            this.A.clear();
        }
        if (this.f82739e.get() && esBuffer.isVideo() && esBuffer.isKeyFrame) {
            h(esBuffer);
        }
        if (this.f82755u.get()) {
            this.f82756v.addAll(this.A);
            this.A.clear();
            this.A.offer(new StreamMediaData());
        } else if (this.f82757w.get()) {
            this.f82758x.addAll(this.A);
            this.A.clear();
            this.A.offer(new StreamMediaData());
        }
        this.A.offer(esBuffer);
    }
}
