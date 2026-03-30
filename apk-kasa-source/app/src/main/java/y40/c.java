package y40;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BaseAudioDecoder.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaCodec f93075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaCodec.BufferInfo f93076c = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f93077d = 0;

    private boolean c() {
        if (this.f93075b != null) {
            v70.d.c("BaseDecoder", "mediaCodec exist, prepared");
            return true;
        }
        MediaFormat mediaFormatB = b();
        v70.d.c("BaseDecoder", "Create media format: " + mediaFormatB);
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mediaFormatB.getString("mime"));
            this.f93075b = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormatB, (Surface) null, (MediaCrypto) null, 0);
            this.f93075b.start();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void d() {
        MediaCodec mediaCodec = this.f93075b;
        if (mediaCodec != null) {
            try {
                mediaCodec.release();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private void f() {
        MediaCodec mediaCodec = this.f93075b;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // y40.b
    public byte[] a(byte[] data, long pts) {
        if (data == null) {
            return null;
        }
        if (this.f93077d == 0) {
            this.f93077d = pts;
        }
        int iDequeueInputBuffer = this.f93075b.dequeueInputBuffer(50L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f93075b.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer != null) {
                inputBuffer.clear();
                inputBuffer.put(data);
            }
            this.f93075b.queueInputBuffer(iDequeueInputBuffer, 0, data.length, pts - this.f93077d, 0);
        }
        int iDequeueOutputBuffer = this.f93075b.dequeueOutputBuffer(this.f93076c, 100L);
        if (iDequeueOutputBuffer <= 0) {
            return null;
        }
        ByteBuffer outputBuffer = this.f93075b.getOutputBuffer(iDequeueOutputBuffer);
        outputBuffer.position(this.f93076c.offset);
        MediaCodec.BufferInfo bufferInfo = this.f93076c;
        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
        int i11 = this.f93076c.size;
        byte[] bArr = new byte[i11];
        outputBuffer.get(bArr, 0, i11);
        this.f93075b.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return bArr;
    }

    protected abstract MediaFormat b();

    @Override // y40.b
    public void destroy() {
        f();
        d();
        this.f93074a = false;
        this.f93077d = 0L;
    }

    public boolean e() {
        if (!this.f93074a) {
            this.f93074a = c();
        }
        return this.f93074a;
    }
}
