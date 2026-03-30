package org.libpag;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.libpag.SynchronizeHandler;

/* JADX INFO: loaded from: classes8.dex */
public class GPUDecoder {
    private static final int DECODER_THREAD_MAX_COUNT = 10;
    private static final int END_OF_STREAM = -3;
    private static final int ERROR = -2;
    private static final int INIT_DECODER_TIMEOUT_MS = 2000;
    private static final int SUCCESS = 0;
    private static final int TIMEOUT_US = 1000;
    private static final int TRY_AGAIN_LATER = -1;
    private static final AtomicInteger decoderThreadCount = new AtomicInteger();
    private MediaCodec decoder;
    private Surface outputSurface = null;
    private boolean disableFlush = true;
    private MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private int lastOutputBufferIndex = -1;
    private boolean released = false;

    private static GPUDecoder Create(Surface surface) {
        if (forceSoftwareDecoder()) {
            return null;
        }
        GPUDecoder gPUDecoder = new GPUDecoder();
        gPUDecoder.outputSurface = surface;
        return gPUDecoder;
    }

    private int dequeueInputBuffer() {
        try {
            return this.decoder.dequeueInputBuffer(1000L);
        } catch (Error | Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.decoder.dequeueOutputBuffer(this.bufferInfo, 1000L);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private static boolean forceSoftwareDecoder() {
        return false;
    }

    private ByteBuffer getInputBuffer(int i11) {
        try {
            return this.decoder.getInputBuffer(i11);
        } catch (Error | Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private boolean initDecoder(final MediaFormat mediaFormat) {
        AtomicInteger atomicInteger = decoderThreadCount;
        if (atomicInteger.get() >= 10) {
            return false;
        }
        atomicInteger.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_init_decoder");
        handlerThread.start();
        final MediaCodec[] mediaCodecArr = {null};
        boolean zRunSync = new SynchronizeHandler(handlerThread.getLooper()).runSync(new SynchronizeHandler.TimeoutRunnable() { // from class: org.libpag.GPUDecoder.1
            private MediaCodec decoder;
            private long startTime;

            @Override // org.libpag.SynchronizeHandler.TimeoutRunnable
            public void afterRun(boolean z11) {
                if (z11 && this.decoder != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - this.startTime;
                    try {
                        this.decoder.stop();
                    } catch (Exception unused) {
                    }
                    try {
                        this.decoder.release();
                    } catch (Exception unused2) {
                    }
                    this.decoder = null;
                    new RuntimeException("init decoder timeout. cost: " + jUptimeMillis + "ms").printStackTrace();
                }
                if (!z11) {
                    mediaCodecArr[0] = this.decoder;
                }
                GPUDecoder.decoderThreadCount.getAndDecrement();
            }

            @Override // java.lang.Runnable
            public void run() {
                this.startTime = SystemClock.uptimeMillis();
                try {
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
                    this.decoder = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.configure(mediaFormat, GPUDecoder.this.outputSurface, (MediaCrypto) null, 0);
                    this.decoder.start();
                } catch (Exception unused) {
                    MediaCodec mediaCodec = this.decoder;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                        this.decoder = null;
                    }
                }
            }
        }, 2000L);
        handlerThread.quitSafely();
        if (!zRunSync) {
            return false;
        }
        MediaCodec mediaCodec = mediaCodecArr[0];
        this.decoder = mediaCodec;
        return mediaCodec != null;
    }

    private boolean onConfigure(MediaFormat mediaFormat) {
        if (this.outputSurface == null) {
            return false;
        }
        return initDecoder(mediaFormat);
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.bufferInfo.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.lastOutputBufferIndex = iDequeueOutputBuffer;
                }
                return this.lastOutputBufferIndex != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.lastOutputBufferIndex = iDequeueOutputBuffer;
            return -3;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -2;
        }
    }

    private int onEndOfStream() {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer >= 0) {
            return queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (this.disableFlush) {
            return;
        }
        try {
            this.decoder.flush();
            this.bufferInfo = new MediaCodec.BufferInfo();
            this.lastOutputBufferIndex = -1;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void onRelease() {
        if (this.released) {
            return;
        }
        this.released = true;
        releaseOutputBuffer();
        releaseDecoder();
    }

    private boolean onRenderFrame() {
        int i11 = this.lastOutputBufferIndex;
        if (i11 == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i11, true);
        this.lastOutputBufferIndex = -1;
        return iReleaseOutputBuffer == 0;
    }

    private int onSendBytes(ByteBuffer byteBuffer, long j11) {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer < 0) {
            return -1;
        }
        ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j11, 0);
    }

    private long presentationTime() {
        return this.bufferInfo.presentationTimeUs;
    }

    private int queueInputBuffer(int i11, int i12, int i13, long j11, int i14) {
        try {
            this.decoder.queueInputBuffer(i11, i12, i13, j11, i14);
            this.disableFlush = false;
            return 0;
        } catch (Error | Exception e11) {
            e11.printStackTrace();
            return -2;
        }
    }

    private void releaseAsync(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        decoderThreadCount.getAndIncrement();
        final HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_release_decoder");
        handlerThread.start();
        new Handler(handlerThread.getLooper()).post(new Runnable() { // from class: org.libpag.GPUDecoder.3
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
                GPUDecoder.decoderThreadCount.getAndDecrement();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.libpag.GPUDecoder.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        handlerThread.quitSafely();
                    }
                });
            }
        });
    }

    private void releaseDecoder() {
        if (this.decoder == null) {
            return;
        }
        releaseAsync(new Runnable() { // from class: org.libpag.GPUDecoder.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    GPUDecoder.this.decoder.stop();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                try {
                    GPUDecoder.this.decoder.release();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                GPUDecoder.this.decoder = null;
            }
        });
    }

    private void releaseOutputBuffer() {
        int i11 = this.lastOutputBufferIndex;
        if (i11 != -1) {
            releaseOutputBuffer(i11, false);
            this.lastOutputBufferIndex = -1;
        }
    }

    private int releaseOutputBuffer(int i11, boolean z11) {
        try {
            this.decoder.releaseOutputBuffer(i11, z11);
            return 0;
        } catch (Error | Exception e11) {
            e11.printStackTrace();
            return -2;
        }
    }
}
