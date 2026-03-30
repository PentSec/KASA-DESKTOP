package ii;

import a80.e;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import androidx.work.WorkRequest;
import com.tplink.hellotp.util.r;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import ii.a;
import ii.i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MP4DataOutput.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements i.a, a.InterfaceC0531a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f78315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f78316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f78317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f78319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f78320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f78321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f78322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f78323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f78324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MediaCodec.BufferInfo f78325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f78326m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MediaFormat f78327n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediaFormat f78328o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f78329p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediaDataFormat f78330q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Boolean f78333t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinkedBlockingQueue<MediaData> f78336w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g<h> f78337x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<MediaData> f78338y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ExecutorService f78339z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f78314a = e.class.getSimpleName();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f78331r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicBoolean f78332s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicBoolean f78334u = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f78335v = new Object();

    public e() {
        z();
    }

    private void A() {
        this.f78331r.set(true);
        this.f78332s.set(false);
        this.f78334u.set(false);
        this.f78337x.a();
        this.f78338y.clear();
        this.f78316c = 0L;
        this.f78324k = false;
        this.f78323j = 0L;
        this.f78318e = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread C(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("videoMux");
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(long j11) {
        j jVar = this.f78315b;
        if (jVar != null) {
            jVar.a(new k(this.f78316c));
        }
        s(j11);
    }

    private void E(boolean z11) {
        do {
            h hVar = (h) this.f78337x.e();
            if (hVar == null || hVar.getRawData() == null) {
                z11 = false;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f78325l;
                bufferInfo.size = hVar.f78355c;
                bufferInfo.flags = hVar.f78353a;
                bufferInfo.offset = hVar.f78354b;
                bufferInfo.presentationTimeUs = hVar.getPtsUs();
                if (this.f78326m == null || hVar.getRawData().length > this.f78326m.capacity()) {
                    this.f78326m = ByteBuffer.allocateDirect(hVar.getRawData().length);
                }
                this.f78326m.clear();
                this.f78326m.put(hVar.getRawData());
                if (b.j(hVar)) {
                    M(this.f78325l, this.f78326m, hVar.getPtsUs());
                } else {
                    L(this.f78325l, this.f78326m, hVar.getPtsUs());
                }
            }
        } while (z11);
    }

    private void H() {
        I(-1L);
    }

    private void J() {
        if (this.f78324k) {
            return;
        }
        Boolean bool = this.f78333t;
        if (bool == null || !bool.booleanValue()) {
            MediaFormat mediaFormat = this.f78327n;
            if (mediaFormat == null || this.f78328o == null) {
                return;
            }
            this.f78319f.b(mediaFormat);
            this.f78319f.a(this.f78328o);
            this.f78319f.d();
            this.f78324k = true;
            return;
        }
        MediaFormat mediaFormat2 = this.f78327n;
        if (mediaFormat2 != null) {
            this.f78319f.b(mediaFormat2);
            MediaFormat mediaFormat3 = this.f78328o;
            if (mediaFormat3 != null) {
                this.f78319f.a(mediaFormat3);
            }
            this.f78319f.d();
            this.f78324k = true;
        }
    }

    private void L(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long j11) {
        if (this.f78319f == null) {
            return;
        }
        if (!this.f78324k) {
            J();
        }
        long j12 = this.f78323j;
        if (j12 <= 0) {
            return;
        }
        long j13 = j11 - j12;
        bufferInfo.presentationTimeUs = j13;
        if (j13 < 0) {
            return;
        }
        this.f78319f.f(byteBuffer, bufferInfo);
    }

    private void M(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long j11) {
        if (this.f78319f == null) {
            return;
        }
        if (!this.f78324k) {
            J();
        }
        if (this.f78323j <= 0) {
            this.f78323j = j11;
        }
        long j12 = j11 - this.f78323j;
        bufferInfo.presentationTimeUs = j12;
        if (j12 < 0) {
            return;
        }
        long j13 = j12 / 1000;
        this.f78316c = j13;
        long j14 = this.f78318e;
        if (j14 > 0) {
            this.f78316c = j13 - j14;
        }
        if (this.f78316c < 0) {
            this.f78316c = 0L;
        }
        j jVar = this.f78315b;
        if (jVar != null) {
            jVar.a(new k(this.f78316c));
        }
        this.f78319f.h(byteBuffer, bufferInfo);
    }

    private void f(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long j11) {
        if ((bufferInfo.flags & 2) != 0) {
            return;
        }
        h hVar = new h();
        int i11 = bufferInfo.size;
        hVar.f78355c = i11;
        hVar.f78353a = bufferInfo.flags;
        hVar.f78354b = 0;
        byte[] bArr = new byte[i11];
        byteBuffer.get(bArr);
        hVar.setRawData(bArr);
        hVar.setPtsUs(j11);
        hVar.setMediaDataFormat(MediaDataFormat.AUDIO_AAC);
        this.f78337x.c(hVar);
    }

    private void g(MediaCodec.BufferInfo bufferInfo, byte[] bArr, long j11) {
        if ((bufferInfo.flags & 2) != 0) {
            return;
        }
        h hVar = new h();
        hVar.f78355c = bufferInfo.size;
        hVar.f78353a = bufferInfo.flags;
        hVar.f78354b = 0;
        hVar.setRawData(bArr);
        hVar.setPtsUs(j11);
        hVar.setMediaDataFormat(MediaDataFormat.AUDIO_AAC);
        this.f78337x.c(hVar);
    }

    private void h(byte[] bArr, String str, long j11) {
        h hVar = new h();
        int i11 = 0;
        hVar.f78354b = 0;
        hVar.f78355c = bArr.length;
        byte b11 = bArr[4];
        if ((b11 & 31) == 5) {
            i11 = 1;
        } else if ((b11 & 31) == 7 || (b11 & 31) == 8) {
            i11 = 2;
        }
        hVar.f78353a = i11;
        hVar.setRawData(bArr);
        hVar.setPtsUs(j11);
        hVar.setMediaDataFormat(MediaDataFormat.VIDEO_H264);
        this.f78337x.c(hVar);
    }

    private void i(MediaData mediaData) {
        MediaDataFormat mediaDataFormat = this.f78330q;
        if (mediaDataFormat == null || mediaDataFormat == mediaData.getMediaDataFormat()) {
            return;
        }
        MediaDataFormat mediaDataFormat2 = MediaDataFormat.AUDIO_AAC;
        if (mediaDataFormat2 == this.f78330q || mediaDataFormat2 == mediaData.getMediaDataFormat()) {
            v();
            H();
        }
    }

    private void j(MediaData mediaData) {
        int iY;
        if (this.f78329p == null || !b.g(mediaData) || (iY = y(mediaData.getRawData())) <= 0) {
            return;
        }
        byte[] bArr = this.f78329p;
        if (u(bArr, bArr.length, mediaData.getRawData(), iY)) {
            r.a(this.f78314a, "externalChange");
            v();
            H();
        }
    }

    private void k(MediaData mediaData) {
        Boolean bool = this.f78333t;
        if (bool == null || bool.booleanValue() == mediaData.isMute()) {
            return;
        }
        v();
        H();
    }

    private void l(int i11, String str, e.a aVar) {
        if (i11 == -3200005) {
            if (this.f78316c <= 2000) {
                a80.e.d(aVar);
                return;
            }
            Uri uriO = a80.e.o(aVar);
            j jVar = this.f78315b;
            if (jVar != null) {
                jVar.c(new k(uriO, str, i11, this.f78316c));
                return;
            }
            return;
        }
        if (this.f78316c <= 2000) {
            a80.e.d(aVar);
            j jVar2 = this.f78315b;
            if (jVar2 != null) {
                jVar2.c(new k(-3200001));
                return;
            }
            return;
        }
        if (i11 == -3200003 || i11 == -3200004) {
            Uri uriO2 = a80.e.o(aVar);
            j jVar3 = this.f78315b;
            if (jVar3 != null) {
                jVar3.c(new k(uriO2, str, i11));
                return;
            }
            return;
        }
        if (i11 == 0) {
            Uri uriO3 = a80.e.o(aVar);
            j jVar4 = this.f78315b;
            if (jVar4 != null) {
                jVar4.e(new k(uriO3, str));
                return;
            }
            return;
        }
        a80.e.d(aVar);
        j jVar5 = this.f78315b;
        if (jVar5 != null) {
            jVar5.c(new k(-1));
        }
    }

    private void m(MediaData mediaData) {
        if (b.g(mediaData) && !this.f78322i.i()) {
            this.f78322i.a(mediaData);
        }
        if (this.f78322i.i() && this.f78327n == null) {
            this.f78327n = this.f78322i.e();
            this.f78329p = this.f78322i.f();
        }
    }

    private int n(long j11) {
        MediaData mediaDataTake;
        long jX = x();
        boolean z11 = false;
        while (this.f78331r.get() && !this.f78332s.get()) {
            try {
                mediaDataTake = this.f78336w.take();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                mediaDataTake = null;
            }
            if (mediaDataTake != null && mediaDataTake.getRawData() != null) {
                if (!z11 && b.g(mediaDataTake)) {
                    z11 = true;
                }
                if (z11) {
                    if (this.f78318e < 0 && j11 > 0) {
                        Boolean bool = this.f78333t;
                        long size = ((long) (this.f78336w.size() / ((bool == null || !bool.booleanValue()) ? 2 : 1))) * 66;
                        this.f78318e = size;
                        if (size > 1500) {
                            this.f78318e = 1500L;
                        }
                    }
                    t(mediaDataTake);
                    jX -= (long) mediaDataTake.getRawData().length;
                    E(false);
                    if (jX < 0) {
                        this.f78331r.set(false);
                        return -3200003;
                    }
                    long j12 = this.f78317d;
                    if (j12 > 0 && this.f78316c >= j12) {
                        this.f78331r.set(false);
                        return -3200004;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0;
    }

    private void o() {
        a aVar = this.f78321h;
        if (aVar != null) {
            aVar.i();
            this.f78321h = null;
        }
        this.f78328o = null;
        this.f78330q = null;
        this.f78333t = null;
        b bVar = this.f78322i;
        if (bVar != null) {
            bVar.d();
        }
        this.f78327n = null;
        this.f78329p = null;
    }

    private int q(int i11) {
        if (this.f78332s.get()) {
            Iterator<MediaData> it = this.f78338y.iterator();
            while (it.hasNext()) {
                t(it.next());
                E(false);
            }
            E(true);
            i11 = -3200005;
        }
        if (i11 == 0) {
            E(true);
        }
        return i11;
    }

    private void r(byte[] bArr, long j11, MediaDataFormat mediaDataFormat) {
        if (this.f78321h == null) {
            a aVar = new a(this);
            this.f78321h = aVar;
            aVar.h(8000, 32000, 1, true);
            this.f78330q = mediaDataFormat;
        }
        if (this.f78321h.e()) {
            this.f78321h.a(bArr, j11);
        }
    }

    private void s(long j11) {
        if (x() < 0) {
            j jVar = this.f78315b;
            if (jVar != null) {
                jVar.c(new k(-3200002));
            }
            K();
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        e.a aVarE = a80.e.e(strValueOf + ".mp4");
        int i11 = -1;
        if (aVarE == null) {
            j jVar2 = this.f78315b;
            if (jVar2 != null) {
                jVar2.c(new k(-1));
            }
            K();
            return;
        }
        if (aVarE.f157c || !a80.e.m()) {
            this.f78319f = new f(aVarE.f158d);
        } else {
            this.f78319f = new f(aVarE.f156b);
        }
        if (this.f78319f.c()) {
            j jVar3 = this.f78315b;
            if (jVar3 != null) {
                jVar3.c(new k(-1));
            }
            K();
            return;
        }
        this.f78334u.set(true);
        int iQ = q(n(j11));
        f fVar = this.f78319f;
        if (fVar != null) {
            fVar.e();
            this.f78324k = false;
            i11 = iQ;
        }
        o();
        this.f78334u.set(false);
        synchronized (this.f78335v) {
            this.f78335v.notifyAll();
        }
        l(i11, strValueOf, aVarE);
    }

    private void t(MediaData mediaData) {
        byte[] rawData = mediaData.getRawData();
        long ptsUs = mediaData.getPtsUs();
        this.f78333t = Boolean.valueOf(mediaData.isMute());
        if (b.j(mediaData)) {
            if (b.g(mediaData)) {
                m(mediaData);
            }
            this.f78320g.a(rawData, MediaMimeType.VIDEO_AVC, ptsUs);
            return;
        }
        if (!b.h(mediaData)) {
            r(MediaDataFormat.AUDIO_G711U == mediaData.getMediaDataFormat() ? fi.a.b(rawData, rawData.length) : fi.a.a(rawData, rawData.length), ptsUs, mediaData.getMediaDataFormat());
            return;
        }
        if (this.f78328o == null) {
            this.f78328o = fi.b.c(mediaData);
            this.f78330q = mediaData.getMediaDataFormat();
            return;
        }
        if (rawData.length <= 7 || rawData[0] != -1 || rawData[1] != -15) {
            g(this.f78325l, rawData, ptsUs);
            return;
        }
        int length = rawData.length - 7;
        byte[] bArr = new byte[length];
        System.arraycopy(rawData, 7, bArr, 0, length);
        MediaCodec.BufferInfo bufferInfo = this.f78325l;
        bufferInfo.flags = 0;
        bufferInfo.offset = 0;
        bufferInfo.presentationTimeUs = ptsUs;
        bufferInfo.size = length;
        g(bufferInfo, bArr, ptsUs);
    }

    private boolean u(byte[] bArr, int i11, byte[] bArr2, int i12) {
        if (bArr == null && bArr2 == null) {
            return false;
        }
        if (bArr == null || bArr2 == null || i11 != i12) {
            return true;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            if (bArr[i13] != bArr2[i13]) {
                return true;
            }
        }
        return false;
    }

    private void v() {
        this.f78332s.set(true);
        this.f78336w.offer(new MediaData());
        if (this.f78334u.get()) {
            synchronized (this.f78335v) {
                try {
                    this.f78335v.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
        this.f78332s.set(false);
    }

    private long w() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (IllegalArgumentException e11) {
            r.b(this.f78314a, r.d(e11));
            return 0L;
        }
    }

    private long x() {
        return w() - 419430400;
    }

    private int y(byte[] bArr) {
        boolean z11 = false;
        for (int i11 = 0; i11 < bArr.length - 5; i11++) {
            if (z11 && bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1) {
                return i11;
            }
            if (bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1 && (bArr[i11 + 4] & 31) == 7) {
                z11 = true;
            }
        }
        return 0;
    }

    private void z() {
        this.f78324k = false;
        this.f78323j = 0L;
        this.f78317d = -1L;
        this.f78318e = -1L;
        this.f78325l = new MediaCodec.BufferInfo();
        this.f78326m = ByteBuffer.allocateDirect(524288);
        this.f78336w = new LinkedBlockingQueue<>();
        this.f78337x = new g<>(15);
        this.f78338y = new ArrayList();
        this.f78320g = new i(this);
        this.f78322i = new b();
        this.f78339z = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: ii.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return e.C(runnable);
            }
        });
    }

    public boolean B() {
        return this.f78331r.get() || this.f78332s.get();
    }

    public void F(MediaData mediaData) {
        if (mediaData == null || mediaData.getRawData() == null) {
            return;
        }
        if (b.j(mediaData)) {
            m(mediaData);
        }
        boolean z11 = this.f78331r.get();
        if (!z11 && b.j(mediaData) && b.g(mediaData)) {
            this.f78336w.clear();
        }
        if (z11) {
            k(mediaData);
            if (b.j(mediaData) && b.g(mediaData)) {
                j(mediaData);
            } else if (!b.j(mediaData)) {
                i(mediaData);
            }
        }
        if (this.f78332s.get()) {
            this.f78338y.addAll(this.f78336w);
            this.f78336w.clear();
            this.f78336w.offer(new MediaData());
        }
        this.f78336w.offer(mediaData);
    }

    public void G(j jVar) {
        this.f78315b = jVar;
    }

    public void I(final long j11) {
        A();
        this.f78339z.submit(new Runnable() { // from class: ii.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f78312a.D(j11);
            }
        });
    }

    public void K() {
        this.f78331r.set(false);
        this.f78336w.offer(new MediaData());
    }

    @Override // ii.a.InterfaceC0531a
    public void a(MediaFormat mediaFormat) {
        r.b(this.f78314a, "format:" + mediaFormat);
        if (this.f78328o == null) {
            this.f78328o = mediaFormat;
        }
    }

    @Override // ii.i.a
    public void b(byte[] bArr, String str, long j11) {
        h(bArr, str, j11);
    }

    @Override // ii.a.InterfaceC0531a
    public void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j11) {
        f(bufferInfo, byteBuffer, j11);
    }

    public void p() {
        if (this.f78331r.get()) {
            K();
        }
        if (this.f78326m != null) {
            this.f78326m = null;
        }
        this.f78336w.clear();
        this.f78336w.offer(new MediaData());
        this.f78337x.a();
    }
}
