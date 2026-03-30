package com.tplink.hellotp.features.media.player;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import c50.a;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import eb.e;
import gi.a;
import gi.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ji.r;
import u7.o;

/* JADX INFO: loaded from: classes3.dex */
public class AudioRecorder implements AudioRecord.OnRecordPositionUpdateListener {
    private static final String G = "AudioRecorder";
    private LinkedBlockingQueue<AudioFrame> A;
    private c50.a<AudioFrame> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f18547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private fi.c f18548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final eb.d f18549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f18550d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f18554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f18555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f18556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HandlerThread f18557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f18558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private gi.b f18559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private gi.a f18560n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f18566t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f18568v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ExecutorService f18570x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private LinkedBlockingQueue<AudioFrame> f18572z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18551e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18552f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConnectionState f18553g = ConnectionState.DISCONNECTED;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f18561o = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f18567u = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18569w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AtomicBoolean f18571y = new AtomicBoolean(false);
    private int C = 0;
    private int D = 0;
    private boolean E = false;
    private Runnable F = new b();

    public enum ConnectionState {
        CONNECTED,
        CONNECTING,
        DISCONNECTED,
        OCCUPIED
    }

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f18573a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("pool-AecDoubleTalkClient.speakerService-" + this.f18573a.incrementAndGet());
            return thread;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    AudioRecorder.this.E = true;
                    while (AudioRecorder.this.f18571y.get()) {
                        AudioFrame audioFrame = (AudioFrame) AudioRecorder.this.f18572z.take();
                        if (audioFrame.getRaw() != null) {
                            AudioRecorder.this.K(audioFrame);
                        }
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            } finally {
                AudioRecorder.this.E = false;
            }
        }
    }

    public interface c {
        void a();

        void b();

        void c();
    }

    private class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tplink.hellotp.util.r.a(AudioRecorder.G, "send heartbeat");
            MediaStreamResponse mediaStreamResponseB = AudioRecorder.this.f18549c.b();
            if (mediaStreamResponseB == null || mediaStreamResponseB.getResponseStatus() == IOTResponseStatus.SUCCESS) {
                AudioRecorder.this.f18556j.postDelayed(this, 5000L);
                return;
            }
            AudioRecorder.this.f18554h.b();
            AudioRecorder.this.f18553g = ConnectionState.OCCUPIED;
        }

        /* synthetic */ d(AudioRecorder audioRecorder, a aVar) {
            this();
        }
    }

    public AudioRecorder(Context context, TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f18547a = context.getResources();
        this.f18548b = new fi.c(context);
        this.f18550d = iOTContext.getDeviceContext();
        this.f18549c = e.d().e(tPStreamingContext, iOTContext);
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f18550d, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            this.f18562p = MediaDataFormat.AUDIO_AAC != ho.a.f77480a.a(cameraDeviceState);
        }
        boolean z11 = this.f18562p;
        this.f18563q = z11 ? 8000 : 16000;
        this.f18564r = 16;
        this.f18548b.a(z11 ? o.speaker_start_8k : o.speaker_start_16k);
        this.f18548b.a(this.f18562p ? o.speaker_stop_8k : o.speaker_stop_16k);
        this.f18572z = new LinkedBlockingQueue<>();
        this.A = new LinkedBlockingQueue<>();
        if (this.f18550d.getDeviceNewFeature() == null || this.f18550d.getDeviceNewFeature().getSupportFullDuplexAudio() == null) {
            this.f18565s = false;
        } else {
            this.f18565s = this.f18550d.getDeviceNewFeature().getSupportFullDuplexAudio().booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        synchronized (this.f18549c) {
            this.f18553g = ConnectionState.DISCONNECTED;
            this.f18549c.a(new byte[0]);
            this.f18549c.close();
            gi.b bVar = this.f18559m;
            if (bVar != null) {
                bVar.e();
            }
            M();
            V();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(long j11) {
        r rVar = this.f18555i;
        if (rVar != null) {
            rVar.b(j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(AudioFrame audioFrame) {
        L(audioFrame.getRaw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        synchronized (this.f18549c) {
            this.f18561o = false;
            this.f18553g = ConnectionState.CONNECTING;
            MediaStreamResponse mediaStreamResponseConnect = this.f18549c.connect();
            if (mediaStreamResponseConnect == null || mediaStreamResponseConnect.getResponseStatus() == IOTResponseStatus.SUCCESS) {
                R();
                w();
                this.f18553g = ConnectionState.CONNECTED;
                this.f18549c.notifyAll();
                this.f18554h.c();
                return;
            }
            if (mediaStreamResponseConnect.getResponseCode() == null || !(mediaStreamResponseConnect.getResponseCode().intValue() == -40913 || mediaStreamResponseConnect.getResponseCode().intValue() == -40914)) {
                this.f18554h.a();
                this.f18553g = ConnectionState.DISCONNECTED;
            } else {
                this.f18554h.b();
                this.f18553g = ConnectionState.OCCUPIED;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(byte[] bArr) {
        MediaStreamResponse mediaStreamResponseA;
        if (!this.f18552f || (mediaStreamResponseA = this.f18549c.a(bArr)) == null || mediaStreamResponseA.getResponseStatus() == IOTResponseStatus.SUCCESS) {
            return;
        }
        s();
        c cVar = this.f18554h;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f18552f) {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            int iRemaining = byteBuffer.remaining() + 7;
            byte[] bArr = new byte[iRemaining];
            q(bArr, 2, 8, 1, iRemaining);
            byteBuffer.get(bArr, 7, byteBuffer.remaining());
            byteBuffer.position(bufferInfo.offset);
            MediaStreamResponse mediaStreamResponseA = this.f18549c.a(bArr);
            if (mediaStreamResponseA == null || mediaStreamResponseA.getResponseStatus() == IOTResponseStatus.SUCCESS) {
                return;
            }
            s();
            c cVar = this.f18554h;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        V();
        u();
        S();
    }

    private void I(int i11) {
        if (this.f18565s) {
            return;
        }
        this.f18548b.b(i11);
        byte[] bArr = new byte[1200];
        try {
            InputStream inputStreamOpenRawResource = this.f18547a.openRawResource(i11);
            inputStreamOpenRawResource.skip(44L);
            while (inputStreamOpenRawResource.read(bArr, 0, 1200) == 1200) {
                Thread.sleep(30L);
                L(bArr);
            }
            inputStreamOpenRawResource.close();
        } catch (IOException | InterruptedException e11) {
            com.tplink.hellotp.util.r.b(G, Log.getStackTraceString(e11));
        }
    }

    private void J(AudioFrame audioFrame) throws InterruptedException {
        c50.a<AudioFrame> aVar;
        if (this.f18571y.get() && (aVar = this.B) != null) {
            aVar.k(audioFrame);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(AudioFrame audioFrame) throws InterruptedException {
        if (this.f18565s) {
            J(audioFrame);
        } else {
            L(audioFrame.getRaw());
        }
    }

    private void L(byte[] bArr) {
        if (this.f18562p) {
            gi.a aVar = this.f18560n;
            if (aVar != null) {
                aVar.c(bArr);
                return;
            }
            return;
        }
        gi.b bVar = this.f18559m;
        if (bVar != null) {
            bVar.c(bArr);
        }
    }

    private void M() {
        fi.c cVar = this.f18548b;
        if (cVar != null) {
            cVar.c();
        }
    }

    private void Q() {
        if (this.f18562p) {
            gi.a aVar = this.f18560n;
            if (aVar != null) {
                aVar.d();
                return;
            }
            return;
        }
        gi.b bVar = this.f18559m;
        if (bVar != null) {
            bVar.f();
        }
    }

    private void R() {
        HandlerThread handlerThread = new HandlerThread("AudioRecorder Heartbeat");
        this.f18557k = handlerThread;
        handlerThread.start();
        this.f18556j = new Handler(this.f18557k.getLooper());
        d dVar = new d(this, null);
        this.f18558l = dVar;
        this.f18556j.postDelayed(dVar, 5000L);
    }

    @SuppressLint({"MissingPermission"})
    private void S() {
        int i11;
        ExecutorService executorService;
        int minBufferSize = AudioRecord.getMinBufferSize(this.f18563q, 16, 2);
        int iD = fi.b.d();
        int i12 = (((minBufferSize / iD) / 2) + 1) * iD * 2;
        synchronized (this.f18549c) {
            if (this.f18553g == ConnectionState.DISCONNECTED) {
                try {
                    this.f18549c.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (InterruptedException e11) {
                    com.tplink.hellotp.util.r.b(G, Log.getStackTraceString(e11));
                }
            }
        }
        if (this.f18553g == ConnectionState.DISCONNECTED) {
            return;
        }
        AudioRecord audioRecord = new AudioRecord(1, this.f18563q, 16, 2, i12);
        if (audioRecord.getState() != 1) {
            s();
            c cVar = this.f18554h;
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        int i13 = iD * 2;
        Q();
        I(this.f18562p ? o.speaker_start_8k : o.speaker_start_16k);
        if (!this.f18565s) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                com.tplink.hellotp.util.r.a(G, "stop waiting for start chime");
            }
        }
        if (this.f18571y.get() && (executorService = this.f18570x) != null && !executorService.isShutdown()) {
            this.f18570x.execute(this.F);
        }
        long j11 = 0;
        this.f18567u = 0L;
        this.f18568v = 0L;
        this.f18569w = false;
        audioRecord.setRecordPositionUpdateListener(this);
        int i14 = this.f18563q;
        int i15 = i14 / 100;
        long j12 = 1000;
        this.f18566t = (((long) i15) * 1000) / ((long) i14);
        audioRecord.setPositionNotificationPeriod(i15);
        audioRecord.startRecording();
        byte[] bArr = new byte[i13];
        while (!this.f18551e) {
            if (audioRecord.getState() != 0 && this.f18568v > j11 && (i11 = audioRecord.read(bArr, 0, i13)) > 0 && !this.f18551e) {
                AudioFrame audioFrame = new AudioFrame(this.f18568v, ByteBuffer.wrap((byte[]) bArr.clone(), 0, i11));
                audioFrame.setSampleFrequency(this.f18563q);
                audioFrame.setSampleBit(this.f18564r);
                long j13 = ((((((long) i11) * 8) * j12) / 16) / 1) / ((long) this.f18563q);
                r rVar = this.f18555i;
                if (rVar != null) {
                    rVar.a(this.f18568v);
                }
                this.f18572z.offer(audioFrame);
                this.f18568v += j13;
                j11 = 0;
                j12 = 1000;
            }
        }
        audioRecord.stop();
        audioRecord.release();
        I(this.f18562p ? o.speaker_stop_8k : o.speaker_stop_16k);
        if (!this.f18565s) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
        }
        synchronized (this.f18549c) {
            if (!this.f18561o) {
                this.f18552f = false;
                this.f18549c.a(new byte[0]);
                R();
            }
        }
        U();
    }

    private void U() {
        if (this.f18562p) {
            gi.a aVar = this.f18560n;
            if (aVar != null) {
                aVar.e();
                return;
            }
            return;
        }
        gi.b bVar = this.f18559m;
        if (bVar != null) {
            bVar.h();
        }
    }

    private void V() {
        com.tplink.hellotp.util.r.a(G, "stop heartbeat");
        Handler handler = this.f18556j;
        if (handler != null) {
            handler.removeCallbacks(this.f18558l);
        }
        HandlerThread handlerThread = this.f18557k;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    private void q(byte[] bArr, int i11, int i12, int i13, int i14) {
        bArr[0] = -1;
        bArr[1] = -15;
        bArr[2] = (byte) (((i11 - 1) << 6) | (i12 << 2) | (i13 >> 2));
        bArr[3] = (byte) (((i13 & 3) << 6) | (i14 >> 11));
        bArr[4] = (byte) ((i14 & 2047) >> 3);
        bArr[5] = (byte) (((i14 & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private float r() {
        try {
            int i11 = this.C;
            int i12 = ((i11 / 2) - this.D) / (i11 / 5);
            int i13 = 1;
            if (i12 == 1 || i12 == -1) {
                i12 = 0;
            }
            for (int i14 = 0; i14 < ((int) Math.log10(i12)); i14++) {
                i13 *= 10;
            }
            int i15 = i12 / i13;
            if (i15 > 0) {
                return (float) (1.0d / Math.pow(2.0d, i15));
            }
            if (i15 < 0) {
                return -i15;
            }
            return 1.0f;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 1.0f;
        }
    }

    private void u() {
        this.f18572z.clear();
        this.A.clear();
        c50.a<AudioFrame> aVar = new c50.a<>();
        this.B = aVar;
        aVar.s(this.f18563q);
        this.B.v(new a.b() { // from class: ji.l
            @Override // c50.a.b
            public final void a(long j11) {
                this.f80058a.B(j11);
            }
        });
        if (this.f18565s) {
            this.B.w(true);
            this.B.u(this.A);
            this.B.c(1);
        }
        this.B.c(2);
        this.B.m(true, 0, 15);
        this.B.n(1);
        this.B.c(5);
        this.B.x(true);
        this.B.c(3);
        this.B.c(6);
        this.B.i(0, true, true);
        this.B.c(7);
        this.B.p(new a.InterfaceC0045a() { // from class: ji.m
            @Override // c50.a.InterfaceC0045a
            public final void a(AudioProcessFrame audioProcessFrame) {
                this.f80059a.C((AudioFrame) audioProcessFrame);
            }
        });
        this.f18570x = Executors.newFixedThreadPool(1, new a());
    }

    private void w() {
        if (this.f18562p) {
            this.f18560n = new gi.a(new a.b() { // from class: ji.j
                @Override // gi.a.b
                public final void a(byte[] bArr) {
                    this.f80056a.E(bArr);
                }
            });
        } else {
            this.f18559m = new gi.b(new b.InterfaceC0504b() { // from class: ji.k
                @Override // gi.b.InterfaceC0504b
                public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
                    this.f80057a.F(byteBuffer, bufferInfo);
                }
            });
        }
    }

    public void H(long j11, byte[] bArr) {
        if (this.f18565s && this.f18552f && !this.f18551e) {
            this.A.offer(new AudioFrame(j11, bArr));
        }
    }

    public void N(c cVar) {
        this.f18554h = cVar;
    }

    public void O(r rVar) {
        this.f18555i = rVar;
    }

    public void P(int i11, int i12) {
        this.D = i11;
        this.C = i12;
        c50.a<AudioFrame> aVar = this.B;
        if (aVar != null) {
            aVar.o(r());
        }
    }

    public void T() {
        com.tplink.hellotp.util.r.a(G, "startRecording");
        if (this.f18571y.get()) {
            return;
        }
        this.f18571y.set(true);
        new Thread(new Runnable() { // from class: ji.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f80055a.G();
            }
        }).start();
        this.f18551e = false;
        this.f18552f = true;
    }

    public void W() {
        if (y()) {
            com.tplink.hellotp.util.r.a(G, "stopRecording");
            this.f18551e = true;
            this.f18571y.set(false);
            this.f18572z.offer(new AudioFrame());
            c50.a<AudioFrame> aVar = this.B;
            if (aVar != null) {
                aVar.z();
                this.B.p(null);
            }
        }
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onPeriodicNotification(AudioRecord audioRecord) {
        if (this.f18567u == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f18566t;
            this.f18567u = jCurrentTimeMillis;
            this.f18568v = jCurrentTimeMillis;
        }
    }

    public void s() {
        com.tplink.hellotp.util.r.a(G, StreamFinish.StreamFinishReason.FINISH);
        this.f18561o = true;
        W();
        new Thread(new Runnable() { // from class: ji.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f80054a.A();
            }
        }).start();
    }

    public ConnectionState t() {
        return this.f18553g;
    }

    public void v() {
        new Thread(new Runnable() { // from class: ji.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f80053a.D();
            }
        }).start();
    }

    public boolean x() {
        return this.f18561o;
    }

    public boolean y() {
        return (this.f18552f && !this.f18551e) || this.E;
    }

    public boolean z() {
        return this.f18565s;
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onMarkerReached(AudioRecord audioRecord) {
    }
}
