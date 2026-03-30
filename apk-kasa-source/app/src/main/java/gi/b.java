package gi;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.tplink.hellotp.util.r;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: TPPMCToAACEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f76642k = "b";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f76643l = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f76644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaFormat f76645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile boolean f76646c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer[] f76648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer[] f76649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinkedBlockingQueue<byte[]> f76650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0504b f76651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Thread f76652i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f76647d = System.nanoTime();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f76653j = new a();

    /* JADX INFO: compiled from: TPPMCToAACEncoder.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b();
        }
    }

    /* JADX INFO: renamed from: gi.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPPMCToAACEncoder.java */
    public interface InterfaceC0504b {
        void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);
    }

    public b(InterfaceC0504b interfaceC0504b) {
        this.f76651h = interfaceC0504b;
        g();
        this.f76648e = this.f76644a.getInputBuffers();
        this.f76649f = this.f76644a.getOutputBuffers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int iDequeueInputBuffer;
        while (this.f76646c && !Thread.currentThread().isInterrupted()) {
            try {
                synchronized (f76643l) {
                    if (this.f76644a == null) {
                        return;
                    }
                    if (!this.f76650g.isEmpty() && (iDequeueInputBuffer = this.f76644a.dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS)) >= 0) {
                        byte[] bArrTake = this.f76650g.take();
                        ByteBuffer byteBuffer = this.f76648e[iDequeueInputBuffer];
                        byteBuffer.clear();
                        byteBuffer.put(bArrTake);
                        r.a(f76642k, "queue data to encoder");
                        long jNanoTime = System.nanoTime();
                        this.f76647d = jNanoTime;
                        this.f76644a.queueInputBuffer(iDequeueInputBuffer, 0, bArrTake.length, jNanoTime / 1000, 0);
                    }
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    int iDequeueOutputBuffer = this.f76644a.dequeueOutputBuffer(bufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
                    if (iDequeueOutputBuffer == -1) {
                        r.a(f76642k + "_encoder", "no output available, try again later");
                    } else if (iDequeueOutputBuffer == -3) {
                        this.f76649f = this.f76644a.getOutputBuffers();
                    } else if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = this.f76644a.getOutputFormat();
                        r.a(f76642k, "received output format: " + outputFormat);
                    } else if (iDequeueOutputBuffer < 0) {
                        r.g(f76642k + "_encoder", "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                    } else {
                        ByteBuffer byteBuffer2 = this.f76649f[iDequeueOutputBuffer];
                        if (byteBuffer2 != null) {
                            if ((bufferInfo.flags & 2) != 0) {
                                r.a(f76642k + "_encoder", "ignoring BUFFER_FLAG_CODEC_CONFIG");
                            } else {
                                r.a(f76642k + "_encoder", "data available");
                                this.f76651h.a(byteBuffer2, bufferInfo);
                                this.f76644a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                r.b(f76642k, Log.getStackTraceString(e11));
                return;
            }
        }
    }

    private void d() {
        i();
        g();
        this.f76648e = this.f76644a.getInputBuffers();
        this.f76649f = this.f76644a.getOutputBuffers();
    }

    private void g() {
        synchronized (f76643l) {
            try {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MediaMimeType.AUDIO_AAC, 16000, 1);
                this.f76645b = mediaFormatCreateAudioFormat;
                mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
                this.f76645b.setInteger(FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, 64000);
                this.f76645b.setInteger("aac-sbr-mode", 2);
                this.f76645b.setInteger("flac-compression-level", 0);
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MediaMimeType.AUDIO_AAC);
                this.f76644a = mediaCodecCreateEncoderByType;
                mediaCodecCreateEncoderByType.configure(this.f76645b, (Surface) null, (MediaCrypto) null, 1);
                this.f76644a.start();
            } catch (IOException e11) {
                r.b(f76642k, Log.getStackTraceString(e11));
            }
        }
    }

    private void i() {
        MediaCodec mediaCodec;
        synchronized (f76643l) {
            try {
                mediaCodec = this.f76644a;
            } catch (Exception e11) {
                r.c(f76642k, "Failed to release encoder resource", e11);
            }
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.f76644a.release();
                this.f76644a = null;
            }
        }
    }

    public void c(byte[] bArr) {
        LinkedBlockingQueue<byte[]> linkedBlockingQueue;
        LinkedBlockingQueue<byte[]> linkedBlockingQueue2 = this.f76650g;
        if ((linkedBlockingQueue2 == null || linkedBlockingQueue2.size() <= 20) && this.f76646c && bArr != null && (linkedBlockingQueue = this.f76650g) != null) {
            try {
                linkedBlockingQueue.put(bArr);
            } catch (InterruptedException e11) {
                r.c(f76642k, "Failed to put data", e11);
            }
        }
    }

    public void e() {
        i();
    }

    public void f() {
        this.f76646c = true;
        this.f76650g = new LinkedBlockingQueue<>();
        Thread thread = new Thread(this.f76653j);
        this.f76652i = thread;
        thread.start();
    }

    public void h() {
        this.f76646c = false;
        this.f76652i.interrupt();
        d();
    }
}
