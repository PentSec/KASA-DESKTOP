package ji;

import android.media.MediaCodec;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.lang.Thread;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MediaPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p extends Thread {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f80063x = "p";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected TPStreamingContext f80064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected MediaCodec f80065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MediaCodec.BufferInfo f80066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ByteBuffer[] f80067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ByteBuffer[] f80068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected AtomicBoolean f80069f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f80070g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f80071i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f80072k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f80073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f80074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f80075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private zd0.a f80076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LinkedBlockingQueue<MediaData> f80077s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private q f80078v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f80079w;

    public p(TPStreamingContext tPStreamingContext, q qVar, zd0.a aVar) {
        this.f80064a = tPStreamingContext;
        this.f80078v = qVar;
        this.f80076r = aVar;
        if (this instanceof s) {
            this.f80075q = aVar.a0();
            boolean zG = aVar.G();
            this.f80074p = zG;
            if (!zG) {
                this.f80075q = true;
            }
        }
        this.f80073o = 0;
        this.f80079w = false;
        this.f80072k = false;
    }

    private void a() {
        long jConvert;
        boolean z11 = false;
        try {
            if (this.f80069f.get()) {
                return;
            }
            this.f80077s = new LinkedBlockingQueue<>();
            this.f80069f.getAndSet(true);
            this.f80070g = false;
            this.f80071i = false;
            while (true) {
                MediaData mediaDataTake = null;
                while (this.f80069f.get()) {
                    while (!this.f80070g) {
                        mediaDataTake = this.f80077s.take();
                        if (mediaDataTake != null && mediaDataTake.getRawData() != null && (mediaDataTake.getStreamType() != StreamType.VIDEO || mediaDataTake.isIFrame())) {
                            this.f80070g = d(mediaDataTake);
                        }
                    }
                    if (this.f80079w) {
                        MediaData mediaDataTake2 = this.f80077s.take();
                        if (mediaDataTake != null && mediaDataTake.getRawData() != null) {
                            j(mediaDataTake2);
                        }
                    } else {
                        int iDequeueInputBuffer = this.f80065b.dequeueInputBuffer(8000L);
                        if (iDequeueInputBuffer >= 0) {
                            if (mediaDataTake == null) {
                                mediaDataTake = this.f80077s.take();
                                if (mediaDataTake != null && mediaDataTake.getRawData() != null) {
                                    if (this.f80072k) {
                                        while (!this.f80071i && !mediaDataTake.isIFrame() && (mediaDataTake = this.f80077s.take()) != null && mediaDataTake.getRawData() != null) {
                                        }
                                        this.f80072k = false;
                                    }
                                    i(mediaDataTake);
                                }
                            }
                            ByteBuffer byteBuffer = this.f80067d[iDequeueInputBuffer];
                            if (mediaDataTake != null && mediaDataTake.getRawData() != null) {
                                byteBuffer.clear();
                                byteBuffer.put(mediaDataTake.getRawData());
                                if (mediaDataTake.getRawData() != null) {
                                    if (mediaDataTake.getPtsUs() == 0) {
                                        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                        jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
                                    } else {
                                        TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
                                        jConvert = timeUnit2.convert(mediaDataTake.getPtsUs(), timeUnit2);
                                    }
                                    this.f80065b.queueInputBuffer(iDequeueInputBuffer, 0, mediaDataTake.getRawData().length, jConvert, 0);
                                    mediaDataTake = null;
                                }
                            }
                        }
                        boolean z12 = false;
                        while (!z12) {
                            int iDequeueOutputBuffer = this.f80065b.dequeueOutputBuffer(this.f80066c, 8000L);
                            if (iDequeueOutputBuffer == -3) {
                                com.tplink.hellotp.util.r.a(f80063x, "INFO_OUTPUT_BUFFERS_CHANGED");
                                f();
                            } else if (iDequeueOutputBuffer != -2) {
                                if (iDequeueOutputBuffer == -1) {
                                    com.tplink.hellotp.util.r.a(f80063x, "no output from decoder available: " + this.f80064a.getFrameType());
                                } else if (iDequeueOutputBuffer >= 0) {
                                    e(iDequeueOutputBuffer);
                                    this.f80071i = true;
                                } else {
                                    com.tplink.hellotp.util.r.b(f80063x, "unexpected result from decoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                                }
                                z12 = true;
                            } else {
                                com.tplink.hellotp.util.r.a(f80063x, "INFO_OUTPUT_FORMAT_CHANGED format : " + this.f80065b.getOutputFormat());
                                g();
                            }
                        }
                    }
                }
                return;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (Utils.O(Boolean.valueOf(this.f80074p), false)) {
                int i11 = this.f80073o + 1;
                this.f80073o = i11;
                if ((this instanceof s) && i11 >= 3 && !this.f80075q) {
                    this.f80075q = true;
                    this.f80076r.P0(true);
                    z11 = true;
                }
                q qVar = this.f80078v;
                if (qVar != null) {
                    qVar.f9(z11);
                }
            }
            n(true);
            b(true);
            a();
        }
    }

    private void b(boolean z11) {
        LinkedBlockingQueue<MediaData> linkedBlockingQueue = this.f80077s;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
            this.f80077s = null;
        }
        l();
        if (z11) {
            return;
        }
        m();
    }

    private void h() {
        a();
        b(false);
    }

    private void l() {
        MediaCodec mediaCodec = this.f80065b;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f80065b.release();
                this.f80065b = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    boolean c() {
        return this.f80071i;
    }

    protected abstract boolean d(MediaData mediaData);

    protected abstract void e(int i11);

    protected abstract void f();

    protected abstract void g();

    protected abstract void i(MediaData mediaData);

    protected abstract void j(MediaData mediaData);

    public void k(MediaData mediaData) {
        LinkedBlockingQueue<MediaData> linkedBlockingQueue;
        LinkedBlockingQueue<MediaData> linkedBlockingQueue2 = this.f80077s;
        if ((linkedBlockingQueue2 == null || linkedBlockingQueue2.size() <= 20 || mediaData == null || mediaData.isIFrame()) && this.f80069f.get() && mediaData != null && (linkedBlockingQueue = this.f80077s) != null) {
            try {
                linkedBlockingQueue.put(mediaData);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    protected abstract void m();

    public void n(boolean z11) {
        LinkedBlockingQueue<MediaData> linkedBlockingQueue = this.f80077s;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.offer(new MediaData());
        }
        this.f80069f.getAndSet(false);
        this.f80070g = false;
        this.f80071i = false;
        if (z11) {
            return;
        }
        interrupt();
    }

    public void o() {
        com.tplink.hellotp.util.r.a(f80063x, "startPlay:" + getState());
        if (getState() != Thread.State.NEW || this.f80069f.get()) {
            return;
        }
        start();
    }

    public void p() {
        this.f80072k = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        h();
    }
}
